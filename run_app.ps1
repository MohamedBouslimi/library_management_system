# Run Library Management System
# This script compiles and runs the application with all dependencies

$projectPath = "C:\Users\Mohamed\IdeaProjects\library_management_system"
Set-Location $projectPath

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Library Management System" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Create output directory
$outPath = "$projectPath\out\production\library_management_system"
if (-not (Test-Path $outPath)) {
    New-Item -ItemType Directory -Force -Path $outPath | Out-Null
}

# Build classpath
$classpath = "$projectPath\lib\h2-2.2.224.jar;$projectPath\lib\gson-2.10.1.jar;$outPath"

Write-Host "Step 1: Compiling Java files..." -ForegroundColor Yellow

# Get all Java files
$javaFiles = @(
    "$projectPath\src\main\java\com\library\LibraryApplication.java",
    "$projectPath\src\main\java\com\library\database\DatabaseConnection.java",
    "$projectPath\src\main\java\com\library\model\Book.java",
    "$projectPath\src\main\java\com\library\model\Member.java",
    "$projectPath\src\main\java\com\library\model\Transaction.java",
    "$projectPath\src\main\java\com\library\model\Librarian.java",
    "$projectPath\src\main\java\com\library\dao\BookDAO.java",
    "$projectPath\src\main\java\com\library\dao\MemberDAO.java",
    "$projectPath\src\main\java\com\library\dao\TransactionDAO.java",
    "$projectPath\src\main\java\com\library\dao\LibrarianDAO.java",
    "$projectPath\src\main\java\com\library\service\LibraryService.java",
    "$projectPath\src\main\java\com\library\ui\ConsoleUI.java",
    "$projectPath\src\main\java\com\library\ui\LibraryManagementUI.java"
)

# Compile
javac -d $outPath -cp "$projectPath\lib\h2-2.2.224.jar;$projectPath\lib\gson-2.10.1.jar" $javaFiles 2>&1

if ($LASTEXITCODE -ne 0) {
    Write-Host "Compilation failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host ""
Write-Host "Step 2: Starting application..." -ForegroundColor Yellow
Write-Host ""
Write-Host "Default Login: admin / admin123" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Run the application
java -cp $classpath com.library.LibraryApplication

