package com.library.ui;

import com.library.dao.LibrarianDAO;
import com.library.model.*;
import com.library.service.LibraryService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class LibraryManagementUI {
    private final LibraryService libraryService;
    private final LibrarianDAO librarianDAO;
    private Librarian currentLibrarian;
    private boolean isRunning;

    public LibraryManagementUI() {
        this.libraryService = new LibraryService();
        this.librarianDAO = new LibrarianDAO();
        this.isRunning = true;
    }

    public void start() {
        ConsoleUI.printHeader("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("Welcome to the Library Management System!");

        // Login
        if (!login()) {
            ConsoleUI.printError("Login failed. Exiting system.");
            return;
        }

        // Main menu
        while (isRunning) {
            showMainMenu();
        }

        ConsoleUI.printInfo("Thank you for using the Library Management System. Goodbye!");
    }

    private boolean login() {
        ConsoleUI.printHeader("LOGIN");
        int attempts = 0;
        while (attempts < 3) {
            String username = ConsoleUI.readString("Username: ");
            String password = ConsoleUI.readString("Password: ");

            try {
                currentLibrarian = librarianDAO.authenticate(username, password);
                if (currentLibrarian != null) {
                    ConsoleUI.printSuccess("Welcome, " + currentLibrarian.getName() + "!");
                    ConsoleUI.pause();
                    return true;
                } else {
                    attempts++;
                    ConsoleUI.printError("Invalid credentials. Attempts remaining: " + (3 - attempts));
                }
            } catch (SQLException e) {
                ConsoleUI.printError("Database error: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    private void showMainMenu() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("MAIN MENU");
        System.out.println("Logged in as: " + currentLibrarian.getName() + " [" + currentLibrarian.getRole() + "]");
        ConsoleUI.printSeparator();
        System.out.println("1.  Book Management");
        System.out.println("2.  Member Management");
        System.out.println("3.  Issue Book");
        System.out.println("4.  Return Book");
        System.out.println("5.  Renew Book");
        System.out.println("6.  View Transactions");
        System.out.println("7.  Fine Management");
        System.out.println("8.  Reports & Statistics");
        System.out.println("9.  Search");
        System.out.println("10. Overdue Books");
        System.out.println("0.  Logout & Exit");
        ConsoleUI.printSeparator();

        int choice = ConsoleUI.readInt("Enter your choice: ");
        handleMainMenuChoice(choice);
    }

    private void handleMainMenuChoice(int choice) {
        switch (choice) {
            case 1 -> bookManagementMenu();
            case 2 -> memberManagementMenu();
            case 3 -> issueBook();
            case 4 -> returnBook();
            case 5 -> renewBook();
            case 6 -> viewTransactions();
            case 7 -> fineManagement();
            case 8 -> showReportsAndStatistics();
            case 9 -> searchMenu();
            case 10 -> viewOverdueBooks();
            case 0 -> {
                isRunning = false;
            }
            default -> {
                ConsoleUI.printError("Invalid choice. Please try again.");
                ConsoleUI.pause();
            }
        }
    }

    // Book Management Methods
    private void bookManagementMenu() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("BOOK MANAGEMENT");
        System.out.println("1. Add New Book");
        System.out.println("2. View All Books");
        System.out.println("3. Update Book");
        System.out.println("4. Delete Book");
        System.out.println("5. View Book Details");
        System.out.println("0. Back to Main Menu");
        ConsoleUI.printSeparator();

        int choice = ConsoleUI.readInt("Enter your choice: ");
        switch (choice) {
            case 1 -> addBook();
            case 2 -> viewAllBooks();
            case 3 -> updateBook();
            case 4 -> deleteBook();
            case 5 -> viewBookDetails();
            case 0 -> {}
            default -> {
                ConsoleUI.printError("Invalid choice.");
                ConsoleUI.pause();
            }
        }
    }

    private void addBook() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("ADD NEW BOOK");

        try {
            String isbn = ConsoleUI.readString("ISBN: ");
            String title = ConsoleUI.readString("Title: ");
            String author = ConsoleUI.readString("Author: ");
            String publisher = ConsoleUI.readString("Publisher: ");
            int year = ConsoleUI.readInt("Publication Year: ");
            String category = ConsoleUI.readString("Category: ");
            int copies = ConsoleUI.readInt("Number of Copies: ");
            double price = ConsoleUI.readDouble("Price: $");

            Book book = new Book(isbn, title, author, publisher, year, category, copies, price);
            int id = libraryService.addBook(book);

            if (id > 0) {
                ConsoleUI.printSuccess("Book added successfully! Book ID: " + id);
            } else {
                ConsoleUI.printError("Failed to add book.");
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void viewAllBooks() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("ALL BOOKS");

        try {
            List<Book> books = libraryService.getAllBooks();
            if (books.isEmpty()) {
                ConsoleUI.printInfo("No books found in the library.");
            } else {
                System.out.printf("%-5s %-15s %-30s %-20s %-10s %-10s%n",
                        "ID", "ISBN", "Title", "Author", "Available", "Total");
                ConsoleUI.printSeparator();
                for (Book book : books) {
                    System.out.printf("%-5d %-15s %-30s %-20s %-10d %-10d%n",
                            book.getId(), book.getIsbn(),
                            truncate(book.getTitle(), 30),
                            truncate(book.getAuthor(), 20),
                            book.getAvailableCopies(), book.getTotalCopies());
                }
                System.out.println("\nTotal books: " + books.size());
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void updateBook() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("UPDATE BOOK");

        try {
            int id = ConsoleUI.readInt("Enter Book ID to update: ");
            Book book = libraryService.getBook(id);

            if (book == null) {
                ConsoleUI.printError("Book not found.");
                ConsoleUI.pause();
                return;
            }

            System.out.println("\nCurrent details:");
            displayBookDetails(book);
            System.out.println("\nEnter new details (press Enter to keep current value):");

            String input = ConsoleUI.readString("Title [" + book.getTitle() + "]: ");
            if (!input.isEmpty()) book.setTitle(input);

            input = ConsoleUI.readString("Author [" + book.getAuthor() + "]: ");
            if (!input.isEmpty()) book.setAuthor(input);

            input = ConsoleUI.readString("Publisher [" + book.getPublisher() + "]: ");
            if (!input.isEmpty()) book.setPublisher(input);

            input = ConsoleUI.readString("Category [" + book.getCategory() + "]: ");
            if (!input.isEmpty()) book.setCategory(input);

            input = ConsoleUI.readString("Total Copies [" + book.getTotalCopies() + "]: ");
            if (!input.isEmpty()) {
                int newTotal = Integer.parseInt(input);
                int diff = newTotal - book.getTotalCopies();
                book.setTotalCopies(newTotal);
                book.setAvailableCopies(book.getAvailableCopies() + diff);
            }

            input = ConsoleUI.readString("Price [" + book.getPrice() + "]: ");
            if (!input.isEmpty()) book.setPrice(Double.parseDouble(input));

            if (libraryService.updateBook(book)) {
                ConsoleUI.printSuccess("Book updated successfully!");
            } else {
                ConsoleUI.printError("Failed to update book.");
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        } catch (NumberFormatException e) {
            ConsoleUI.printError("Invalid input format.");
        }
        ConsoleUI.pause();
    }

    private void deleteBook() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("DELETE BOOK");

        try {
            int id = ConsoleUI.readInt("Enter Book ID to delete: ");
            Book book = libraryService.getBook(id);

            if (book == null) {
                ConsoleUI.printError("Book not found.");
                ConsoleUI.pause();
                return;
            }

            displayBookDetails(book);
            boolean confirm = ConsoleUI.readBoolean("\nAre you sure you want to delete this book?");

            if (confirm) {
                if (libraryService.deleteBook(id)) {
                    ConsoleUI.printSuccess("Book deleted successfully!");
                } else {
                    ConsoleUI.printError("Failed to delete book.");
                }
            } else {
                ConsoleUI.printInfo("Deletion cancelled.");
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void viewBookDetails() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("BOOK DETAILS");

        try {
            int id = ConsoleUI.readInt("Enter Book ID: ");
            Book book = libraryService.getBook(id);

            if (book == null) {
                ConsoleUI.printError("Book not found.");
            } else {
                displayBookDetails(book);
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void displayBookDetails(Book book) {
        System.out.println("\nBook ID: " + book.getId());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Publisher: " + book.getPublisher());
        System.out.println("Publication Year: " + book.getPublicationYear());
        System.out.println("Category: " + book.getCategory());
        System.out.println("Total Copies: " + book.getTotalCopies());
        System.out.println("Available Copies: " + book.getAvailableCopies());
        System.out.println("Price: $" + String.format("%.2f", book.getPrice()));
        System.out.println("Date Added: " + book.getDateAdded());
    }

    // Member Management Methods
    private void memberManagementMenu() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("MEMBER MANAGEMENT");
        System.out.println("1. Add New Member");
        System.out.println("2. View All Members");
        System.out.println("3. Update Member");
        System.out.println("4. Delete Member");
        System.out.println("5. View Member Details");
        System.out.println("0. Back to Main Menu");
        ConsoleUI.printSeparator();

        int choice = ConsoleUI.readInt("Enter your choice: ");
        switch (choice) {
            case 1 -> addMember();
            case 2 -> viewAllMembers();
            case 3 -> updateMember();
            case 4 -> deleteMember();
            case 5 -> viewMemberDetails();
            case 0 -> {}
            default -> {
                ConsoleUI.printError("Invalid choice.");
                ConsoleUI.pause();
            }
        }
    }

    private void addMember() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("ADD NEW MEMBER");

        try {
            // Auto-generate a member card ID instead of asking the user
            String memberId = generateUniqueMemberId();
            String name = ConsoleUI.readString("Name: ");
            String email = ConsoleUI.readString("Email: ");
            String phone = ConsoleUI.readString("Phone: ");
            String address = ConsoleUI.readString("Address: ");

            System.out.println("\nMembership Types:");
            System.out.println("1. STUDENT");
            System.out.println("2. TEACHER");
            System.out.println("3. GENERAL");
            System.out.println("4. PREMIUM");
            int typeChoice = ConsoleUI.readInt("Select membership type: ");

            Member.MembershipType type;
            switch (typeChoice) {
                case 1 -> type = Member.MembershipType.STUDENT;
                case 2 -> type = Member.MembershipType.TEACHER;
                case 3 -> type = Member.MembershipType.GENERAL;
                case 4 -> type = Member.MembershipType.PREMIUM;
                default -> {
                    ConsoleUI.printError("Invalid type. Using GENERAL.");
                    type = Member.MembershipType.GENERAL;
                }
            }

            Member member = new Member(memberId, name, email, phone, address, type);
            int id = libraryService.addMember(member);

            if (id > 0) {
                ConsoleUI.printSuccess("Member added successfully! DB ID: " + id + ", Member Card ID: " + member.getMemberId());
            } else {
                ConsoleUI.printError("Failed to add member.");
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void viewAllMembers() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("ALL MEMBERS");

        try {
            List<Member> members = libraryService.getAllMembers();
            if (members.isEmpty()) {
                ConsoleUI.printInfo("No members found.");
            } else {
                System.out.printf("%-5s %-12s %-25s %-25s %-12s %-8s %-10s%n",
                        "ID", "Member ID", "Name", "Email", "Type", "Active", "Fine");
                ConsoleUI.printSeparator();
                for (Member member : members) {
                    System.out.printf("%-5d %-12s %-25s %-25s %-12s %-8s $%-9.2f%n",
                            member.getId(), member.getMemberId(),
                            truncate(member.getName(), 25),
                            truncate(member.getEmail(), 25),
                            member.getMembershipType(),
                            member.isActive() ? "Yes" : "No",
                            member.getFineBalance());
                }
                System.out.println("\nTotal members: " + members.size());
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void updateMember() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("UPDATE MEMBER");

        try {
            int id = ConsoleUI.readInt("Enter Member ID to update: ");
            Member member = libraryService.getMember(id);

            if (member == null) {
                ConsoleUI.printError("Member not found.");
                ConsoleUI.pause();
                return;
            }

            System.out.println("\nCurrent details:");
            displayMemberDetails(member);
            System.out.println("\nEnter new details (press Enter to keep current value):");

            String input = ConsoleUI.readString("Name [" + member.getName() + "]: ");
            if (!input.isEmpty()) member.setName(input);

            input = ConsoleUI.readString("Email [" + member.getEmail() + "]: ");
            if (!input.isEmpty()) member.setEmail(input);

            input = ConsoleUI.readString("Phone [" + member.getPhone() + "]: ");
            if (!input.isEmpty()) member.setPhone(input);

            input = ConsoleUI.readString("Address [" + member.getAddress() + "]: ");
            if (!input.isEmpty()) member.setAddress(input);

            input = ConsoleUI.readString("Active status (yes/no) [" + (member.isActive() ? "yes" : "no") + "]: ");
            if (!input.isEmpty()) {
                member.setActive(input.equalsIgnoreCase("yes") || input.equalsIgnoreCase("y"));
            }

            if (libraryService.updateMember(member)) {
                ConsoleUI.printSuccess("Member updated successfully!");
            } else {
                ConsoleUI.printError("Failed to update member.");
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void deleteMember() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("DELETE MEMBER");

        try {
            int id = ConsoleUI.readInt("Enter Member ID to delete: ");
            Member member = libraryService.getMember(id);

            if (member == null) {
                ConsoleUI.printError("Member not found.");
                ConsoleUI.pause();
                return;
            }

            displayMemberDetails(member);
            boolean confirm = ConsoleUI.readBoolean("\nAre you sure you want to delete this member?");

            if (confirm) {
                if (libraryService.deleteMember(id)) {
                    ConsoleUI.printSuccess("Member deleted successfully!");
                } else {
                    ConsoleUI.printError("Failed to delete member.");
                }
            } else {
                ConsoleUI.printInfo("Deletion cancelled.");
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void viewMemberDetails() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("MEMBER DETAILS");

        try {
            String input = ConsoleUI.readString("Enter Member ID (database ID or member ID): ");
            Member member = null;

            try {
                int id = Integer.parseInt(input);
                member = libraryService.getMember(id);
            } catch (NumberFormatException e) {
                member = libraryService.getMemberByMemberId(input);
            }

            if (member == null) {
                ConsoleUI.printError("Member not found.");
            } else {
                displayMemberDetails(member);

                // Show active transactions
                List<Transaction> transactions = libraryService.getActiveTransactionsByMember(member.getId());
                if (!transactions.isEmpty()) {
                    System.out.println("\n--- Active Transactions ---");
                    for (Transaction t : transactions) {
                        Book book = libraryService.getBook(t.getBookId());
                        System.out.printf("Book: %s | Due: %s%n",
                                book.getTitle(), t.getDueDate());
                    }
                }
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void displayMemberDetails(Member member) {
        System.out.println("\nMember ID: " + member.getId());
        System.out.println("Member Card ID: " + member.getMemberId());
        System.out.println("Name: " + member.getName());
        System.out.println("Email: " + member.getEmail());
        System.out.println("Phone: " + member.getPhone());
        System.out.println("Address: " + member.getAddress());
        System.out.println("Membership Type: " + member.getMembershipType());
        System.out.println("Membership Date: " + member.getMembershipDate());
        System.out.println("Active: " + (member.isActive() ? "Yes" : "No"));
        System.out.println("Fine Balance: $" + String.format("%.2f", member.getFineBalance()));
    }

    // Transaction Methods
    private void issueBook() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("ISSUE BOOK");

        try {
            int bookId = ConsoleUI.readInt("Enter Book ID: ");
            int memberId = ConsoleUI.readInt("Enter Member ID: ");

            Transaction transaction = libraryService.issueBook(bookId, memberId);
            if (transaction != null) {
                ConsoleUI.printSuccess("Book issued successfully!");
                System.out.println("Transaction ID: " + transaction.getId());
                System.out.println("Issue Date: " + transaction.getIssueDate());
                System.out.println("Due Date: " + transaction.getDueDate());
            }
        } catch (SQLException e) {
            ConsoleUI.printError(e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void returnBook() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("RETURN BOOK");

        try {
            int transactionId = ConsoleUI.readInt("Enter Transaction ID: ");
            Transaction transaction = libraryService.returnBook(transactionId);

            if (transaction != null) {
                ConsoleUI.printSuccess("Book returned successfully!");
                System.out.println("Return Date: " + transaction.getReturnDate());
                if (transaction.getFineAmount() > 0) {
                    System.out.println("Fine Amount: $" + String.format("%.2f", transaction.getFineAmount()));
                    System.out.println("Status: OVERDUE");
                } else {
                    System.out.println("Status: RETURNED ON TIME");
                }
            }
        } catch (SQLException e) {
            ConsoleUI.printError(e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void renewBook() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("RENEW BOOK");

        try {
            int transactionId = ConsoleUI.readInt("Enter Transaction ID: ");
            if (libraryService.renewBook(transactionId)) {
                ConsoleUI.printSuccess("Book renewed successfully!");
            }
        } catch (SQLException e) {
            ConsoleUI.printError(e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void viewTransactions() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("VIEW TRANSACTIONS");
        System.out.println("1. View by Member");
        System.out.println("2. View by Book");
        System.out.println("3. View Active Transactions for Member");
        System.out.println("0. Back");
        ConsoleUI.printSeparator();

        int choice = ConsoleUI.readInt("Enter your choice: ");
        try {
            List<Transaction> transactions = null;
            switch (choice) {
                case 1 -> {
                    int memberId = ConsoleUI.readInt("Enter Member ID: ");
                    transactions = libraryService.getMemberTransactions(memberId);
                }
                case 2 -> {
                    int bookId = ConsoleUI.readInt("Enter Book ID: ");
                    transactions = libraryService.getBookTransactions(bookId);
                }
                case 3 -> {
                    int memberId = ConsoleUI.readInt("Enter Member ID: ");
                    transactions = libraryService.getActiveTransactionsByMember(memberId);
                }
                case 0 -> {
                    return;
                }
            }

            if (transactions != null) {
                displayTransactions(transactions);
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void displayTransactions(List<Transaction> transactions) throws SQLException {
        if (transactions.isEmpty()) {
            ConsoleUI.printInfo("No transactions found.");
            return;
        }

        System.out.printf("%-5s %-20s %-20s %-12s %-12s %-12s %-10s %-8s%n",
                "ID", "Book", "Member", "Issue Date", "Due Date", "Return Date", "Status", "Fine");
        ConsoleUI.printSeparator();

        for (Transaction t : transactions) {
            Book book = libraryService.getBook(t.getBookId());
            Member member = libraryService.getMember(t.getMemberId());
            System.out.printf("%-5d %-20s %-20s %-12s %-12s %-12s %-10s $%-7.2f%n",
                    t.getId(),
                    truncate(book.getTitle(), 20),
                    truncate(member.getName(), 20),
                    t.getIssueDate(),
                    t.getDueDate(),
                    t.getReturnDate() != null ? t.getReturnDate().toString() : "N/A",
                    t.getStatus(),
                    t.getFineAmount());
        }
        System.out.println("\nTotal transactions: " + transactions.size());
    }

    private void fineManagement() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("FINE MANAGEMENT");
        System.out.println("1. View Members with Fines");
        System.out.println("2. Pay Fine");
        System.out.println("0. Back");
        ConsoleUI.printSeparator();

        int choice = ConsoleUI.readInt("Enter your choice: ");
        try {
            switch (choice) {
                case 1 -> {
                    List<Member> members = libraryService.getMembersWithFines();
                    if (members.isEmpty()) {
                        ConsoleUI.printInfo("No members with outstanding fines.");
                    } else {
                        System.out.printf("%-5s %-12s %-25s %-10s%n",
                                "ID", "Member ID", "Name", "Fine");
                        ConsoleUI.printSeparator();
                        for (Member m : members) {
                            System.out.printf("%-5d %-12s %-25s $%-9.2f%n",
                                    m.getId(), m.getMemberId(),
                                    truncate(m.getName(), 25),
                                    m.getFineBalance());
                        }
                    }
                    ConsoleUI.pause();
                }
                case 2 -> {
                    int memberId = ConsoleUI.readInt("Enter Member ID: ");
                    Member member = libraryService.getMember(memberId);
                    if (member == null) {
                        ConsoleUI.printError("Member not found.");
                    } else {
                        System.out.println("Current fine balance: $" + String.format("%.2f", member.getFineBalance()));
                        double amount = ConsoleUI.readDouble("Enter payment amount: $");
                        if (libraryService.payFine(memberId, amount)) {
                            ConsoleUI.printSuccess("Payment processed successfully!");
                            System.out.println("Remaining balance: $" + String.format("%.2f", member.getFineBalance() - amount));
                        }
                    }
                    ConsoleUI.pause();
                }
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
            ConsoleUI.pause();
        }
    }

    private void showReportsAndStatistics() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("REPORTS & STATISTICS");

        try {
            int totalBooks = libraryService.getTotalBooks();
            int totalMembers = libraryService.getTotalMembers();
            int activeTransactions = libraryService.getActiveTransactions();
            int overdueCount = libraryService.getOverdueCount();

            System.out.println("Total Books: " + totalBooks);
            System.out.println("Total Members: " + totalMembers);
            System.out.println("Active Transactions: " + activeTransactions);
            System.out.println("Overdue Books: " + overdueCount);

            List<Member> membersWithFines = libraryService.getMembersWithFines();
            double totalFines = membersWithFines.stream()
                    .mapToDouble(Member::getFineBalance)
                    .sum();
            System.out.println("Total Outstanding Fines: $" + String.format("%.2f", totalFines));

        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private void searchMenu() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("SEARCH");
        System.out.println("1. Search Books");
        System.out.println("2. Search Members");
        System.out.println("0. Back");
        ConsoleUI.printSeparator();

        int choice = ConsoleUI.readInt("Enter your choice: ");
        try {
            switch (choice) {
                case 1 -> {
                    String keyword = ConsoleUI.readString("Enter search keyword: ");
                    List<Book> books = libraryService.searchBooks(keyword);
                    if (books.isEmpty()) {
                        ConsoleUI.printInfo("No books found matching '" + keyword + "'");
                    } else {
                        System.out.printf("%-5s %-15s %-30s %-20s %-10s%n",
                                "ID", "ISBN", "Title", "Author", "Available");
                        ConsoleUI.printSeparator();
                        for (Book book : books) {
                            System.out.printf("%-5d %-15s %-30s %-20s %-10d%n",
                                    book.getId(), book.getIsbn(),
                                    truncate(book.getTitle(), 30),
                                    truncate(book.getAuthor(), 20),
                                    book.getAvailableCopies());
                        }
                        System.out.println("\nFound " + books.size() + " book(s)");
                    }
                    ConsoleUI.pause();
                }
                case 2 -> {
                    String keyword = ConsoleUI.readString("Enter search keyword: ");
                    List<Member> members = libraryService.searchMembers(keyword);
                    if (members.isEmpty()) {
                        ConsoleUI.printInfo("No members found matching '" + keyword + "'");
                    } else {
                        System.out.printf("%-5s %-12s %-25s %-25s%n",
                                "ID", "Member ID", "Name", "Email");
                        ConsoleUI.printSeparator();
                        for (Member member : members) {
                            System.out.printf("%-5d %-12s %-25s %-25s%n",
                                    member.getId(), member.getMemberId(),
                                    truncate(member.getName(), 25),
                                    truncate(member.getEmail(), 25));
                        }
                        System.out.println("\nFound " + members.size() + " member(s)");
                    }
                    ConsoleUI.pause();
                }
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
            ConsoleUI.pause();
        }
    }

    private void viewOverdueBooks() {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeader("OVERDUE BOOKS");

        try {
            List<Transaction> overdueTransactions = libraryService.getOverdueTransactions();
            if (overdueTransactions.isEmpty()) {
                ConsoleUI.printInfo("No overdue books found.");
            } else {
                displayTransactions(overdueTransactions);
            }
        } catch (SQLException e) {
            ConsoleUI.printError("Database error: " + e.getMessage());
        }
        ConsoleUI.pause();
    }

    private String truncate(String str, int length) {
        if (str == null) return "";
        return str.length() <= length ? str : str.substring(0, length - 3) + "...";
    }

    // New helper to generate unique member card IDs
    private String generateUniqueMemberId() throws SQLException {
        String candidate;
        do {
            // Use timestamp + random suffix to reduce collision probability
            long millis = System.currentTimeMillis();
            int rand = (int) (Math.random() * 900) + 100; // 3 digit random
            candidate = "M" + (millis % 1000000) + rand;
        } while (libraryService.getMemberByMemberId(candidate) != null);
        return candidate;
    }
}

