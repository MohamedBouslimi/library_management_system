## Building with IntelliJ IDEA

Since Maven command-line tool is not installed, you can build and run the project directly in IntelliJ IDEA:

### Step 1: Open the Project
1. Open IntelliJ IDEA
2. File → Open
3. Navigate to: `C:\Users\Mohamed\IdeaProjects\library_management_system`
4. Click OK

### Step 2: Wait for Indexing
- IntelliJ will automatically detect the Maven project
- Wait for the IDE to download dependencies (bottom right corner shows progress)
- This may take a few minutes on first build

### Step 3: Build the Project
- Build → Build Project (or press Ctrl+F9)
- Wait for the build to complete

### Step 4: Run the Application
1. Navigate to: `src/main/java/com/library/LibraryApplication.java`
2. Right-click on the file
3. Select "Run 'LibraryApplication.main()'"
4. The application will start in the Run window

### Default Login:
- Username: **admin**
- Password: **admin123**

## Alternative: Install Maven

If you want to use command-line Maven:

### Using Chocolatey (Recommended for Windows):
```powershell
# Install Chocolatey first (if not installed)
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))

# Install Maven
choco install maven
```

### Manual Installation:
1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract to a folder (e.g., C:\Program Files\Maven)
3. Add to PATH:
   - System Properties → Environment Variables
   - Edit PATH variable
   - Add: `C:\Program Files\Maven\bin`
4. Restart PowerShell
5. Verify: `mvn -version`

## Project Structure

The complete library management system includes:

### Models (com.library.model)
- Book.java - Book entity with ISBN, title, author, availability
- Member.java - Library member with membership types and fine tracking
- Transaction.java - Book issue/return transactions
- Librarian.java - Staff authentication and management

### Data Access (com.library.dao)
- BookDAO.java - Book database operations
- MemberDAO.java - Member database operations
- TransactionDAO.java - Transaction database operations
- LibrarianDAO.java - Librarian authentication and management

### Business Logic (com.library.service)
- LibraryService.java - Core business logic for all operations

### Database (com.library.database)
- DatabaseConnection.java - H2 database connection and initialization

### User Interface (com.library.ui)
- ConsoleUI.java - Console utility functions
- LibraryManagementUI.java - Main menu and user interaction

### Main Application
- LibraryApplication.java - Entry point

## Features Implemented

✅ **Complete Book Management**
   - Add, update, delete books
   - Search by title, author, ISBN, category
   - Track availability and copies

✅ **Complete Member Management**
   - Register members with different types
   - Update member information
   - Track fine balances
   - Search members

✅ **Transaction Management**
   - Issue books (14-day loan period)
   - Return books with automatic fine calculation
   - Renew books before due date
   - Transaction history

✅ **Fine Management**
   - Automatic calculation ($2/day for overdue)
   - Payment processing
   - Fine reports

✅ **Reports & Statistics**
   - Total books, members, active loans
   - Overdue books tracking
   - Fine summaries

✅ **Authentication**
   - Librarian login system
   - Default admin account

✅ **Search Functionality**
   - Multi-field search for books and members

✅ **Database Persistence**
   - H2 embedded database
   - Automatic schema creation
   - Data persistence across sessions

## Next Steps After Running

1. **Test Basic Workflow:**
   - Login with admin credentials
   - Add a few books
   - Register some members
   - Issue a book
   - Return a book

2. **Explore Features:**
   - Try search functionality
   - View reports and statistics
   - Test fine calculations
   - Try renewing books

3. **Customize:**
   - Modify fine rates in LibraryService.java
   - Change loan periods
   - Add new features

## Troubleshooting

### IntelliJ Cannot Find Classes
1. File → Invalidate Caches and Restart
2. Right-click on pom.xml → Maven → Reload Project

### Database Errors
- Delete `library_db.mv.db` file in project root
- Restart application (database will be recreated)

### Compilation Errors
- Ensure Java SDK 17 or higher is configured
- File → Project Structure → Project → SDK

## Support

Check README.md for detailed documentation and feature descriptions.

