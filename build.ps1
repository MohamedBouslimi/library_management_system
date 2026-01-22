# Build and Package the Library Management System

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Library Management System - Building..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if Maven is available
$mvnCmd = Get-Command mvn -ErrorAction SilentlyContinue
if ($null -eq $mvnCmd) {
    Write-Host "ERROR: Maven not found!" -ForegroundColor Red
    Write-Host "Please install Maven or use IntelliJ IDEA to build the project." -ForegroundColor Yellow
    exit 1
}

Write-Host "Cleaning previous builds..." -ForegroundColor Yellow
mvn clean

if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Clean failed!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Compiling project..." -ForegroundColor Yellow
mvn compile

if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Compilation failed!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Packaging project..." -ForegroundColor Yellow
mvn package

if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Packaging failed!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "Build Successful!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "To run the application:" -ForegroundColor Cyan
Write-Host "  .\run.ps1" -ForegroundColor White
Write-Host ""
Write-Host "Or use Maven:" -ForegroundColor Cyan
Write-Host "  mvn exec:java -Dexec.mainClass='com.library.LibraryApplication'" -ForegroundColor White
Write-Host ""

