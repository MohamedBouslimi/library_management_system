# Library Management System - Quick Start Guide
For questions or issues, check the README.md file for detailed documentation.

## Support

   - Add authentication security (bcrypt)
   - Implement backup system
   - Add proper logging framework
   - Change database to MySQL/PostgreSQL
3. **Production Deployment:**

   - Create web interface with Spring Boot
   - Implement email notifications
   - Add book reservation feature
2. **Extend Functionality:**

   - Add new membership types
   - Change loan period duration
   - Modify fine rates in `LibraryService.java`
1. **Customize the System:**

## Next Steps

3. M003, Carol White, carol@example.com, GENERAL
2. M002, Bob Johnson, bob@example.com, TEACHER
1. M001, Alice Smith, alice@example.com, STUDENT
### Members to Add:

3. ISBN: 978-1-449-37701-0, Title: "Learning Python", Author: "Mark Lutz", Category: "Programming"
2. ISBN: 978-0-596-52068-7, Title: "Design Patterns", Author: "Gang of Four", Category: "Software Engineering"
1. ISBN: 978-0-134685-99-1, Title: "Effective Java", Author: "Joshua Bloch", Category: "Programming"
### Books to Add:

## Sample Test Data

✅ Authentication System
✅ Reports & Statistics
✅ Search Functionality
✅ Overdue Tracking
✅ Transaction History
✅ Fine Calculation
✅ Renew Books
✅ Return Books
✅ Issue Books
✅ Member Management (CRUD)  
✅ Book Management (CRUD)

## Features Checklist

- `library_db.mv.db` - Main database file
The H2 database file is created in the project root:
## Database Location

2. Right-click pom.xml → Maven → Reload Project
1. File → Invalidate Caches and Restart
### IntelliJ errors

```
Remove-Item .\library_db.mv.db -ErrorAction SilentlyContinue
```powershell
Delete the database file and restart:
### Database issues

```
java -version
```powershell
Ensure Java 17 or higher is installed:
### Java version error

Or use IntelliJ's bundled Maven.
Install Maven from: https://maven.apache.org/download.cgi
### Maven not found

## Troubleshooting

- Enter Transaction ID: 1
- Main Menu → 4 (Return Book)
### 5. Return a Book

- Enter Member ID: 1
- Select 1 (View by Member)
- Main Menu → 6 (View Transactions)
### 4. View Transactions

- Enter Member ID: 1
- Enter Book ID: 1
- Main Menu → 3 (Issue Book)
### 3. Issue a Book

  - Type: 3 (GENERAL)
  - Address: 123 Main St
  - Phone: 555-0100
  - Email: alice@example.com
  - Name: Alice Smith
  - Member ID: M001
- Sample data:
- Select 1 (Add New Member)
- Main Menu → 2 (Member Management)
### 2. Add a Member

  - Price: 49.99
  - Copies: 5
  - Category: Programming
  - Year: 2023
  - Publisher: Tech Press
  - Author: John Doe
  - Title: Java Programming
  - ISBN: 978-0-123456-78-9
- Sample data:
- Select 1 (Add New Book)
- Main Menu → 1 (Book Management)
### 1. Add a Book

## Quick Test Workflow

- **Password:** admin123
- **Username:** admin
## Default Login

   ```
   java -cp "target/classes;target/dependency/*" com.library.LibraryApplication
   ```powershell
2. **Run with dependencies:**

   ```
   mvn clean compile
   ```powershell
1. **Compile the project:**

### Option 3: Using Command Line with Java

4. Click "Run 'LibraryApplication.main()'"
3. Right-click on `LibraryApplication.java` 
2. Wait for Maven to download dependencies
1. Open the project in IntelliJ IDEA

### Option 2: Using IntelliJ IDEA

   ```
   mvn exec:java -Dexec.mainClass="com.library.LibraryApplication"
   ```powershell
2. **Run the application:**

   ```
   mvn clean install
   ```powershell
1. **Build the project:**

### Option 1: Using Maven (Recommended)

## Building and Running the Project


