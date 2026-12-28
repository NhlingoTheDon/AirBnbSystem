@echo off
title Airbnb System - Setup
echo ========================================
echo    AIRBNB SYSTEM SETUP
echo ========================================
echo.
echo This script will set up your Airbnb System for easy execution.
echo.

REM Create necessary directories
if not exist "build\classes" mkdir "build\classes"
if not exist "txt Files" mkdir "txt Files"

echo Setting up directories...
echo ✓ Created build/classes directory
echo ✓ Created txt Files directory
echo.

REM Compile the application
echo Compiling application...
javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java

if %errorlevel% neq 0 (
    echo ERROR: Compilation failed
    echo Please check that Java is installed and JavaFX libraries are in the lib folder
    pause
    exit /b 1
)

echo ✓ Application compiled successfully
echo.

REM Create desktop shortcut (optional)
set /p createShortcut="Create desktop shortcut? (y/n): "
if /i "%createShortcut%"=="y" (
    echo Creating desktop shortcut...
    powershell -Command "$WshShell = New-Object -comObject WScript.Shell; $Shortcut = $WshShell.CreateShortcut('%USERPROFILE%\Desktop\Airbnb System.lnk'); $Shortcut.TargetPath = '%CD%\AirbnbSystem.bat'; $Shortcut.WorkingDirectory = '%CD%'; $Shortcut.Save()"
    echo ✓ Desktop shortcut created
)

echo.
echo ========================================
echo    SETUP COMPLETE!
echo ========================================
echo.
echo You can now run the application by:
echo 1. Double-clicking 'AirbnbSystem.bat'
echo 2. Double-clicking 'AirbnbSystem.vbs' (no command window)
echo.
echo The application is ready to use!
pause
