# Quick Test Guide - Library Management System

## 🚀 Fastest Way to Test (Using IntelliJ IDEA)

### Step 1: Open in IntelliJ
1. Open IntelliJ IDEA
2. Click **Open** and select the `library_management_system` folder
3. Wait for IntelliJ to load the project (this may take 1-2 minutes)

### Step 2: Run the Program
1. In the Project panel (left side), navigate to:
   ```
   src → main → java → com → library → LibraryApplication.java
   ```
2. Right-click on `LibraryApplication.java`
3. Click **"Run 'LibraryApplication.main()'"**

### Step 3: Login
When prompted, enter:
- **Username:** `admin`
- **Password:** `admin123`

### Step 4: Quick Test
After login, try these quick actions:

**Add a Test Book:**
1. Press `1` → `1` (Book Management → Add New Book)
2. Enter quick test data:
   - ISBN: `123456789`
   - Title: `Test Book`
   - Author: `Test Author`
   - Publisher: `Test Pub`
   - Year: `2024`
   - Category: `Test`
   - Copies: `3`
   - Price: `25.50`

**View the Book:**
1. Go back to Book Management (`1`)
2. Select `2` (View All Books)
3. You should see your test book listed!

## ✅ Success Indicators

Your program is working if you see:
1. ✅ Login screen appears
2. ✅ Can login with admin/admin123
3. ✅ Main menu displays with 10 options
4. ✅ Can add a book without errors
5. ✅ Can view the added book

## ❌ Troubleshooting

### Problem: Project won't open or has red errors
**Fix:**
1. File → Project Structure
2. Set SDK to Java 17 or higher
3. Click OK
4. Right-click `pom.xml` → Maven → Reload Project

### Problem: Can't run the application
**Fix:**
1. Go to: Build → Rebuild Project
2. Wait for build to complete
3. Try running again

### Problem: Database error
**Fix:**
- Close IntelliJ completely
- Delete `library_db.mv.db` file from project folder (if it exists)
- Restart IntelliJ and run again

## 📝 Expected Console Output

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

Username: admin
Password: admin123

✓ Welcome, Admin User!

Press Enter to continue...

========================================
              MAIN MENU
========================================

Logged in as: Admin User [ADMIN]
----------------------------------------
1.  Book Management
2.  Member Management
3.  Issue Book
4.  Return Book
5.  Renew Book
6.  View Transactions
7.  Fine Management
8.  Reports & Statistics
9.  Search
10. Overdue Books
0.  Logout & Exit
----------------------------------------

Enter your choice: _
```

## 🎯 5-Minute Full Test

Follow this sequence to test all major features in 5 minutes:

```
Login: admin/admin123

1. Add Book
   1 → 1 → Enter: 123/Test Book/Author/Pub/2024/Fiction/5/29.99

2. View Books
   1 → 2 → Should see the book

3. Add Member
   2 → 1 → Enter: M001/John Doe/john@test.com/555-0100/123 St/1

4. View Members
   2 → 2 → Should see the member

5. Issue Book
   3 → Book ID: 1 → Member ID: 1 → Should succeed

6. View Transactions
   6 → 1 → Member ID: 1 → Should see the transaction

7. View Reports
   8 → Should show statistics

8. Search
   9 → 1 → Search: Test → Should find the book

9. Exit
   0 → Exit program
```

## ✨ That's It!

If you completed the 5-minute test successfully, your program is working correctly! 🎉

For detailed testing, see `TESTING_GUIDE.md`.

