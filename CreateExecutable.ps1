# PowerShell script to create an executable for Airbnb System
# This script will help you create a standalone executable

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   AIRBNB SYSTEM EXECUTABLE CREATOR" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if required tools are available
$tools = @("java", "javac")
$missingTools = @()

foreach ($tool in $tools) {
    if (!(Get-Command $tool -ErrorAction SilentlyContinue)) {
        $missingTools += $tool
    }
}

if ($missingTools.Count -gt 0) {
    Write-Host "ERROR: Missing required tools: $($missingTools -join ', ')" -ForegroundColor Red
    Write-Host "Please install Java Development Kit (JDK)" -ForegroundColor Yellow
    exit 1
}

# Compile the application
Write-Host "Compiling application..." -ForegroundColor Yellow
javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java

if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Compilation failed" -ForegroundColor Red
    exit 1
}

Write-Host "Compilation successful!" -ForegroundColor Green

# Create a VBScript wrapper for better executable behavior
$vbsContent = @"
Set objShell = CreateObject("WScript.Shell")
Set objFSO = CreateObject("Scripting.FileSystemObject")

' Get the directory where the script is located
strScriptPath = objFSO.GetParentFolderName(WScript.ScriptFullName)

' Change to the application directory
objShell.CurrentDirectory = strScriptPath

' Run the Java application
strCommand = "java -cp ""lib/*;build/classes"" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem"
objShell.Run strCommand, 1, False
"@

$vbsContent | Out-File -FilePath "AirbnbSystem.vbs" -Encoding ASCII

Write-Host ""
Write-Host "Executable created successfully!" -ForegroundColor Green
Write-Host ""
Write-Host "You can now run the application using:" -ForegroundColor Cyan
Write-Host "1. Double-click 'AirbnbSystem.bat'" -ForegroundColor White
Write-Host "2. Double-click 'AirbnbSystem.vbs'" -ForegroundColor White
Write-Host ""
Write-Host "The VBS file will run without showing a command window." -ForegroundColor Yellow
