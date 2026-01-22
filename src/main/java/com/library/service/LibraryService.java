package com.library.service;

import com.library.dao.BookDAO;
import com.library.dao.MemberDAO;
import com.library.dao.TransactionDAO;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class LibraryService {
    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;
    private final TransactionDAO transactionDAO;

    private static final double FINE_PER_DAY = 2.0;
    private static final int DEFAULT_LOAN_PERIOD_DAYS = 14;

    public LibraryService() {
        this.bookDAO = new BookDAO();
        this.memberDAO = new MemberDAO();
        this.transactionDAO = new TransactionDAO();
    }

    // Book Management
    public int addBook(Book book) throws SQLException {
        return bookDAO.addBook(book);
    }

    public Book getBook(int id) throws SQLException {
        return bookDAO.getBookById(id);
    }

    public List<Book> getAllBooks() throws SQLException {
        return bookDAO.getAllBooks();
    }

    public List<Book> searchBooks(String keyword) throws SQLException {
        return bookDAO.searchBooks(keyword);
    }

    public boolean updateBook(Book book) throws SQLException {
        return bookDAO.updateBook(book);
    }

    public boolean deleteBook(int id) throws SQLException {
        return bookDAO.deleteBook(id);
    }

    // Member Management
    public int addMember(Member member) throws SQLException {
        return memberDAO.addMember(member);
    }

    public Member getMember(int id) throws SQLException {
        return memberDAO.getMemberById(id);
    }

    public Member getMemberByMemberId(String memberId) throws SQLException {
        return memberDAO.getMemberByMemberId(memberId);
    }

    public List<Member> getAllMembers() throws SQLException {
        return memberDAO.getAllMembers();
    }

    public List<Member> searchMembers(String keyword) throws SQLException {
        return memberDAO.searchMembers(keyword);
    }

    public boolean updateMember(Member member) throws SQLException {
        return memberDAO.updateMember(member);
    }

    public boolean deleteMember(int id) throws SQLException {
        return memberDAO.deleteMember(id);
    }

    // Transaction Management - Issue Book
    public Transaction issueBook(int bookId, int memberId) throws SQLException {
        // Check if book is available
        Book book = bookDAO.getBookById(bookId);
        if (book == null) {
            throw new SQLException("Book not found");
        }
        if (book.getAvailableCopies() <= 0) {
            throw new SQLException("No copies available for this book");
        }

        // Check if member is active
        Member member = memberDAO.getMemberById(memberId);
        if (member == null) {
            throw new SQLException("Member not found");
        }
        if (!member.isActive()) {
            throw new SQLException("Member account is not active");
        }

        // Check member's fine balance
        if (member.getFineBalance() > 50.0) {
            throw new SQLException("Member has outstanding fines exceeding $50. Please clear fines first.");
        }

        // Create transaction
        LocalDate dueDate = LocalDate.now().plusDays(DEFAULT_LOAN_PERIOD_DAYS);
        Transaction transaction = new Transaction(bookId, memberId, dueDate);
        int transactionId = transactionDAO.addTransaction(transaction);

        if (transactionId > 0) {
            // Update book availability
            bookDAO.updateAvailability(bookId, -1);
            transaction.setId(transactionId);
            return transaction;
        }

        throw new SQLException("Failed to create transaction");
    }

    // Return Book
    public Transaction returnBook(int transactionId) throws SQLException {
        Transaction transaction = transactionDAO.getTransactionById(transactionId);
        if (transaction == null) {
            throw new SQLException("Transaction not found");
        }

        if (transaction.getStatus() != Transaction.TransactionStatus.ISSUED) {
            throw new SQLException("Book is not currently issued");
        }

        // Set return date
        LocalDate returnDate = LocalDate.now();
        transaction.setReturnDate(returnDate);

        // Calculate fine if overdue
        if (returnDate.isAfter(transaction.getDueDate())) {
            long daysOverdue = ChronoUnit.DAYS.between(transaction.getDueDate(), returnDate);
            double fine = daysOverdue * FINE_PER_DAY;
            transaction.setFineAmount(fine);
            transaction.setStatus(Transaction.TransactionStatus.OVERDUE);

            // Update member's fine balance
            memberDAO.updateFineBalance(transaction.getMemberId(), fine);
        } else {
            transaction.setStatus(Transaction.TransactionStatus.RETURNED);
        }

        // Update transaction
        transactionDAO.updateTransaction(transaction);

        // Update book availability
        bookDAO.updateAvailability(transaction.getBookId(), 1);

        return transaction;
    }

    // Get transaction history
    public List<Transaction> getMemberTransactions(int memberId) throws SQLException {
        return transactionDAO.getTransactionsByMember(memberId);
    }

    public List<Transaction> getBookTransactions(int bookId) throws SQLException {
        return transactionDAO.getTransactionsByBook(bookId);
    }

    public List<Transaction> getOverdueTransactions() throws SQLException {
        return transactionDAO.getOverdueTransactions();
    }

    public List<Transaction> getActiveTransactionsByMember(int memberId) throws SQLException {
        return transactionDAO.getActiveTransactionsByMember(memberId);
    }

    // Fine Management
    public boolean payFine(int memberId, double amount) throws SQLException {
        Member member = memberDAO.getMemberById(memberId);
        if (member == null) {
            throw new SQLException("Member not found");
        }

        if (amount <= 0 || amount > member.getFineBalance()) {
            throw new SQLException("Invalid payment amount");
        }

        return memberDAO.updateFineBalance(memberId, -amount);
    }

    public List<Member> getMembersWithFines() throws SQLException {
        return memberDAO.getMembersWithFines();
    }

    // Statistics
    public int getTotalBooks() throws SQLException {
        return bookDAO.getAllBooks().size();
    }

    public int getTotalMembers() throws SQLException {
        return memberDAO.getAllMembers().size();
    }

    public int getActiveTransactions() throws SQLException {
        List<Transaction> allTransactions = transactionDAO.getAllTransactions();
        return (int) allTransactions.stream()
                .filter(t -> t.getStatus() == Transaction.TransactionStatus.ISSUED)
                .count();
    }

    public int getOverdueCount() throws SQLException {
        return transactionDAO.getOverdueTransactions().size();
    }

    // Renew Book
    public boolean renewBook(int transactionId) throws SQLException {
        Transaction transaction = transactionDAO.getTransactionById(transactionId);
        if (transaction == null) {
            throw new SQLException("Transaction not found");
        }

        if (transaction.getStatus() != Transaction.TransactionStatus.ISSUED) {
            throw new SQLException("Only issued books can be renewed");
        }

        // Check if already overdue
        if (LocalDate.now().isAfter(transaction.getDueDate())) {
            throw new SQLException("Cannot renew overdue books. Please return and reissue.");
        }

        // Extend due date by loan period
        LocalDate newDueDate = transaction.getDueDate().plusDays(DEFAULT_LOAN_PERIOD_DAYS);
        transaction.setDueDate(newDueDate);
        transaction.setNotes("Book renewed on " + LocalDate.now());

        return transactionDAO.updateTransaction(transaction);
    }
}

