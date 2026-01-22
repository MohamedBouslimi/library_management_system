# Testing Guide for Library Management System

This guide will help you test if the Library Management System is running correctly.

## Prerequisites

Before testing, ensure you have:
- **Java 17** or higher installed
- **IntelliJ IDEA** (recommended) OR **Maven** installed
- All dependencies downloaded (H2 Database, Gson)

## Method 1: Testing with IntelliJ IDEA (Recommended)

### Step 1: Open the Project
1. Open IntelliJ IDEA
2. Open the project folder: `library_management_system`
3. Wait for IntelliJ to index the project and download Maven dependencies

### Step 2: Verify Project Structure
1. Go to `File` → `Project Structure` (Ctrl+Alt+Shift+S)
2. Ensure:
   - **Project SDK**: Java 17 or higher
   - **Project language level**: 17 or higher
   - **Modules**: The `src/main/java` folder is marked as "Sources Root"

### Step 3: Reload Maven Dependencies
1. Right-click on `pom.xml`
2. Select `Maven` → `Reload project`
3. Wait for dependencies to download (H2 Database and Gson)

### Step 4: Run the Application
1. Navigate to: `src/main/java/com/library/LibraryApplication.java`
2. Right-click on the file
3. Select `Run 'LibraryApplication.main()'`
4. The program should start in the console at the bottom of IntelliJ

### Step 5: Expected Output
You should see:
```
Initializing Library Management System...
Database connection established successfully.
Database tables initialized successfully.
Default admin account created (username: admin, password: admin123)

========================================
      LIBRARY MANAGEMENT SYSTEM
========================================

Welcome to the Library Management System!

========================================
                LOGIN
========================================
```

## Method 2: Testing with Maven (Command Line)

### Step 1: Verify Maven Installation
Open PowerShell and run:
```powershell
mvn --version
```
You should see Maven version information. If not, install Maven first.

### Step 2: Navigate to Project Directory
```powershell
cd C:\Users\Mohamed\IdeaProjects\library_management_system
```

### Step 3: Clean and Compile
```powershell
mvn clean compile
```

### Step 4: Run the Application
Option A - Using the provided script:
```powershell
.\run.ps1
```

Option B - Using Maven directly:
```powershell
mvn exec:java -Dexec.mainClass="com.library.LibraryApplication"
```

## Testing Checklist

Once the application starts, perform these tests to verify it's working correctly:

### ✅ Test 1: Login
**Default Credentials:**
- Username: `admin`
- Password: `admin123`

**Expected Result:** Successfully logged in with welcome message

### ✅ Test 2: Add a Book
1. From Main Menu, select: `1` (Book Management)
2. Select: `1` (Add New Book)
3. Enter sample book details:
   - ISBN: `978-0-123456-78-9`
   - Title: `Introduction to Java Programming`
   - Author: `John Doe`
   - Publisher: `Tech Books Inc`
   - Publication Year: `2023`
   - Category: `Programming`
   - Number of Copies: `5`
   - Price: `49.99`

**Expected Result:** "Book added successfully! Book ID: 1"

### ✅ Test 3: View All Books
1. From Main Menu, select: `1` (Book Management)
2. Select: `2` (View All Books)

**Expected Result:** Display table showing the book you just added

### ✅ Test 4: Add a Member
1. From Main Menu, select: `2` (Member Management)
2. Select: `1` (Add New Member)
3. Enter sample member details:
   - Member ID: `M001`
   - Name: `Jane Smith`
   - Email: `jane.smith@email.com`
   - Phone: `555-1234`
   - Address: `123 Main St`
   - Membership Type: `1` (STUDENT)

**Expected Result:** "Member added successfully! Member ID: 1"

### ✅ Test 5: View All Members
1. From Main Menu, select: `2` (Member Management)
2. Select: `2` (View All Members)

**Expected Result:** Display table showing the member you just added

### ✅ Test 6: Issue a Book
1. From Main Menu, select: `3` (Issue Book)
2. Enter Book ID: `1`
3. Enter Member ID: `1`

**Expected Result:** 
```
Book issued successfully!
Transaction ID: 1
Issue Date: [current date]
Due Date: [current date + 14 days]
```

### ✅ Test 7: View Transactions
1. From Main Menu, select: `6` (View Transactions)
2. Select: `1` (View by Member)
3. Enter Member ID: `1`

**Expected Result:** Display the transaction showing the issued book

### ✅ Test 8: Search Books
1. From Main Menu, select: `9` (Search)
2. Select: `1` (Search Books)
3. Enter keyword: `Java`

**Expected Result:** Display the book(s) matching the search keyword

### ✅ Test 9: View Reports & Statistics
1. From Main Menu, select: `8` (Reports & Statistics)

**Expected Result:** Display summary showing:
- Total Books: 1
- Total Members: 1
- Active Transactions: 1
- Overdue Books: 0
- Total Outstanding Fines: $0.00

### ✅ Test 10: Return a Book
1. From Main Menu, select: `4` (Return Book)
2. Enter Transaction ID: `1`

**Expected Result:** 
```
Book returned successfully!
Return Date: [current date]
Status: RETURNED ON TIME
```

## Common Issues and Solutions

### Issue 1: "Maven not found" error
**Solution:** 
- Install Maven from https://maven.apache.org/download.cgi
- OR use IntelliJ IDEA's built-in Maven

### Issue 2: "Cannot resolve symbol" errors in IntelliJ
**Solution:**
1. File → Invalidate Caches → Invalidate and Restart
2. Right-click `pom.xml` → Maven → Reload project
3. File → Project Structure → Verify SDK is Java 17+

### Issue 3: "Class not found" error
**Solution:**
1. Rebuild the project: Build → Rebuild Project
2. Ensure `src/main/java` is marked as Sources Root

### Issue 4: Database connection error
**Solution:**
- The database is auto-created in the project root
- Check if you have write permissions in the project directory
- Look for `library_db.mv.db` file in project root

### Issue 5: Application doesn't start
**Solution:**
1. Check Java version: `java --version` (must be 17+)
2. Check if port 9092 is available (H2 database default port)
3. Review error messages in console for specific issues

## Database Location

The H2 database is created automatically in:
```
C:\Users\Mohamed\IdeaProjects\library_management_system\library_db.mv.db
```

## Verifying Database (Optional)

To verify the database was created correctly:

1. Check if `library_db.mv.db` file exists in project root
2. File size should be > 0 bytes
3. Database contains these tables:
   - `books`
   - `members`
   - `transactions`
   - `librarians`

## Success Indicators

Your system is working correctly if:

- ✅ Application starts without errors
- ✅ Can login with admin credentials
- ✅ Can add books and members
- ✅ Can issue and return books
- ✅ Can search for books/members
- ✅ Transactions are tracked properly
- ✅ Reports show accurate statistics
- ✅ Database persists data (restart app and data is still there)

## Additional Testing Scenarios

### Test Edge Cases:
1. **Issue book when no copies available** - Should show error
2. **Return book with overdue fine** - Should calculate fine ($2/day)
3. **Search with no results** - Should show "No results found"
4. **Add duplicate ISBN** - Should show error
5. **Delete member with active transactions** - Should show error or warning

### Test Data Persistence:
1. Add some books and members
2. Exit the application completely
3. Restart the application
4. Login and verify data is still there

## Performance Testing

For a well-functioning system:
- Login: < 1 second
- Add book/member: < 1 second
- Search: < 2 seconds
- View reports: < 2 seconds
- Database operations: < 500ms each

## Getting Help

If you encounter issues:
1. Check the console output for error messages
2. Review this testing guide
3. Check the `README.md` for setup instructions
4. Verify all prerequisites are met

## Test Report Template

After testing, use this template to document results:

```
TEST EXECUTION REPORT
Date: _______________
Tester: _____________

✅ ❌  Test 1: Login
✅ ❌  Test 2: Add Book
✅ ❌  Test 3: View Books
✅ ❌  Test 4: Add Member
✅ ❌  Test 5: View Members
✅ ❌  Test 6: Issue Book
✅ ❌  Test 7: View Transactions
✅ ❌  Test 8: Search
✅ ❌  Test 9: Reports
✅ ❌  Test 10: Return Book

Issues Found:
1. _______________
2. _______________

Overall Status: PASS / FAIL
```

---

**Happy Testing! 🎉**

