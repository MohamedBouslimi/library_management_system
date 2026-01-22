# Library Management System

A comprehensive Java-based Library Management System with database persistence, featuring complete book management, member management, and transaction tracking.

## Features

### 1. Book Management
- Add, update, delete, and search books
- Track book availability and copies
- Categorize books by genre
- ISBN-based unique identification
- Price tracking

### 2. Member Management
- Add, update, delete, and search members
- Multiple membership types (Student, Teacher, General, Premium)
- Member status tracking (active/inactive)
- Fine balance tracking
- Contact information management

### 3. Transaction Management
- Issue books to members
- Return books with automatic fine calculation
- Renew book loans
- Track transaction history
- Overdue book monitoring
- 14-day default loan period
- $2.00 per day late fee

### 4. Fine Management
- Automatic fine calculation for overdue books
- Fine payment processing
- Outstanding fine reports
- Fine balance tracking per member

### 5. Reports & Statistics
- Total books in library
- Total registered members
- Active transactions count
- Overdue books count
- Total outstanding fines

### 6. Search Functionality
- Search books by title, author, ISBN, or category
- Search members by name, email, member ID, or phone
- Fast and flexible search capabilities

### 7. Security
- Librarian authentication system
- Role-based access control
- Secure login with password protection
- Default admin account included

## Technology Stack

- **Language**: Java 17
- **Database**: H2 Database (embedded)
- **Build Tool**: Maven
- **Libraries**: 
  - H2 Database 2.2.224
  - Google Gson 2.10.1

## Project Structure

```
library_management_system/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── library/
│                   ├── model/          # Data models
│                   │   ├── Book.java
│                   │   ├── Member.java
│                   │   ├── Transaction.java
│                   │   └── Librarian.java
│                   ├── dao/            # Data Access Objects
│                   │   ├── BookDAO.java
│                   │   ├── MemberDAO.java
│                   │   ├── TransactionDAO.java
│                   │   └── LibrarianDAO.java
│                   ├── service/        # Business Logic
│                   │   └── LibraryService.java
│                   ├── database/       # Database Connection
│                   │   └── DatabaseConnection.java
│                   ├── ui/             # User Interface
│                   │   ├── ConsoleUI.java
│                   │   └── LibraryManagementUI.java
│                   └── LibraryApplication.java  # Main entry point
└── pom.xml
```

## Installation & Setup

1. **Prerequisites**
   - Java 17 or higher
   - Maven 3.6 or higher

2. **Clone or Download the Project**
   ```bash
   cd library_management_system
   ```

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn exec:java -Dexec.mainClass="com.library.LibraryApplication"
   ```
   
   Or compile and run:
   ```bash
   mvn clean compile
   java -cp target/classes;%HOME%\.m2\repository\com\h2database\h2\2.2.224\h2-2.2.224.jar;%HOME%\.m2\repository\com\google\code\gson\gson\2.10.1\gson-2.10.1.jar com.library.LibraryApplication
   ```

## Default Login Credentials

**Username**: `admin`  
**Password**: `admin123`

⚠️ **Important**: Change the default password after first login in a production environment.

## Usage Guide

### Main Menu Options

1. **Book Management**
   - Add new books with ISBN, title, author, publisher, category, copies, and price
   - View all books in the library
   - Update book information
   - Delete books from the system
   - View detailed book information

2. **Member Management**
   - Register new members with personal details
   - View all registered members
   - Update member information
   - Delete member records
   - View member details and active loans

3. **Issue Book**
   - Select book and member by ID
   - System automatically calculates due date (14 days)
   - Validates book availability and member status
   - Checks for outstanding fines (max $50 to borrow)

4. **Return Book**
   - Enter transaction ID
   - System calculates fines for overdue returns
   - Automatically updates member fine balance
   - Updates book availability

5. **Renew Book**
   - Extend loan period by 14 days
   - Cannot renew overdue books
   - Simple transaction ID-based renewal

6. **View Transactions**
   - View by member
   - View by book
   - View active loans for a member

7. **Fine Management**
   - View all members with outstanding fines
   - Process fine payments
   - Track payment history

8. **Reports & Statistics**
   - Library overview
   - Active loans
   - Overdue books count
   - Total fines outstanding

9. **Search**
   - Quick search for books
   - Quick search for members
   - Keyword-based searching

10. **Overdue Books**
    - View all overdue books
    - Member and book details
    - Fine amounts

## Database Schema

### Books Table
- id (Primary Key)
- isbn (Unique)
- title
- author
- publisher
- publication_year
- category
- total_copies
- available_copies
- price
- date_added

### Members Table
- id (Primary Key)
- member_id (Unique)
- name
- email (Unique)
- phone
- address
- membership_date
- membership_type
- is_active
- fine_balance

### Transactions Table
- id (Primary Key)
- book_id (Foreign Key)
- member_id (Foreign Key)
- issue_date
- due_date
- return_date
- status
- fine_amount
- notes

### Librarians Table
- id (Primary Key)
- employee_id (Unique)
- name
- email (Unique)
- phone
- username (Unique)
- password
- hire_date
- is_active
- role

## Business Rules

1. **Book Lending**
   - Default loan period: 14 days
   - Fine rate: $2.00 per day for overdue books
   - Members with fines over $50 cannot borrow books
   - Inactive members cannot borrow books

2. **Membership Types**
   - STUDENT: For students
   - TEACHER: For teaching staff
   - GENERAL: For general public
   - PREMIUM: For premium members

3. **Transaction Status**
   - ISSUED: Book currently borrowed
   - RETURNED: Book returned on time
   - OVERDUE: Book returned late
   - LOST: Book marked as lost

## Features Highlights

✅ **Complete CRUD Operations** for Books, Members, and Transactions  
✅ **Automatic Fine Calculation** based on overdue days  
✅ **Transaction History Tracking** for audit purposes  
✅ **Search Functionality** across multiple fields  
✅ **Data Validation** to ensure data integrity  
✅ **User-Friendly Console Interface** with clear menus  
✅ **Database Persistence** using H2 embedded database  
✅ **Authentication System** for librarians  
✅ **Statistics & Reports** for library management  

## Future Enhancements

- Web-based UI using Spring Boot
- Advanced reporting with charts and graphs
- Email notifications for due dates
- Book reservation system
- Multi-library support
- Barcode scanning integration
- Mobile app support
- Export data to PDF/Excel
- Advanced search filters
- Book recommendation system

## Troubleshooting

### Database Connection Issues
- The H2 database file is created automatically in the project directory
- Default location: `./library_db.mv.db`
- Delete database file to reset all data

### Maven Build Issues
- Ensure Java 17 is installed: `java -version`
- Ensure Maven is installed: `mvn -version`
- Clean and rebuild: `mvn clean install`

### Runtime Issues
- Check that all dependencies are downloaded
- Verify JAVA_HOME environment variable is set
- Ensure sufficient disk space for database

## Contributing

Feel free to fork this project and submit pull requests for any improvements.

## License

This project is open-source and available for educational purposes.

## Contact & Support

For issues, questions, or suggestions, please create an issue in the project repository.

---

**Built with ❤️ for Library Management**

