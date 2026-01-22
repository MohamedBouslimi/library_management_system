# Fix IntelliJ Cache Script
# Run this script to fix the "Cannot resolve symbol" errors

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Fixing IntelliJ Cache Issues" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$projectPath = "C:\Users\Mohamed\IdeaProjects\library_management_system"

# Check if .idea folder exists
$ideaPath = Join-Path $projectPath ".idea"
if (Test-Path $ideaPath) {
    Write-Host "Found .idea folder" -ForegroundColor Green

    # Remove caches subfolder
    $cachesPath = Join-Path $ideaPath "caches"
    if (Test-Path $cachesPath) {
        Write-Host "Removing caches folder..." -ForegroundColor Yellow
        Remove-Item -Recurse -Force $cachesPath
        Write-Host "Caches folder removed!" -ForegroundColor Green
    }
}

# Remove target folder if exists
$targetPath = Join-Path $projectPath "target"
if (Test-Path $targetPath) {
    Write-Host "Removing target folder..." -ForegroundColor Yellow
    Remove-Item -Recurse -Force $targetPath
    Write-Host "Target folder removed!" -ForegroundColor Green
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "IMPORTANT: Follow these steps in IntelliJ" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "1. Close IntelliJ IDEA completely" -ForegroundColor White
Write-Host "2. Reopen IntelliJ IDEA" -ForegroundColor White
Write-Host "3. Wait for indexing to complete" -ForegroundColor White
Write-Host "4. Go to: File -> Project Structure" -ForegroundColor White
Write-Host "5. Under Modules, verify 'src/main/java' is marked as Sources" -ForegroundColor White
Write-Host "6. Click OK" -ForegroundColor White
Write-Host "7. Right-click pom.xml -> Maven -> Reload project" -ForegroundColor White
Write-Host "8. Build -> Rebuild Project" -ForegroundColor White
Write-Host ""
Write-Host "OR simply use:" -ForegroundColor Yellow
Write-Host "File -> Invalidate Caches -> Invalidate and Restart" -ForegroundColor Yellow
Write-Host ""
Write-Host "To run without IntelliJ, use: .\run_app.ps1" -ForegroundColor Cyan
Write-Host ""

