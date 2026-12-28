@echo off
REM Airbnb System - Desktop Launcher
REM This file can be placed anywhere and will work independently

title Airbnb System
color 0A

echo.
echo  █████╗ ██╗██████╗ ███╗   ██╗██████╗ 
echo ██╔══██╗██║██╔══██╗████╗  ██║██╔══██╗
echo ███████║██║██████╔╝██╔██╗ ██║██║  ██║
echo ██╔══██║██║██╔══██╗██║╚██╗██║██║  ██║
echo ██║  ██║██║██║  ██║██║ ╚████║██████╔╝
echo ╚═╝  ╚═╝╚═╝╚═╝  ╚═╝╚═╝  ╚═══╝╚═════╝ 
echo.
echo           Welcome to Airbnb System
echo.

REM Get the directory where this batch file is located
set "SCRIPT_DIR=%~dp0"
cd /d "%SCRIPT_DIR%"

echo Current directory: %CD%
echo.

REM Check if we're in the AirbnbSystem directory
if not exist "src\airbnbsystem\AirbnbSystem.java" (
    echo ERROR: Cannot find Airbnb System files!
    echo.
    echo This launcher must be placed in the AirbnbSystem directory.
    echo Please move this file to the same folder as your source code.
    echo.
    echo Expected structure:
    echo AirbnbSystem/
    echo ├── src/airbnbsystem/
    echo ├── lib/
    echo ├── build/
    echo └── AirbnbSystem_Desktop.bat
    echo.
    pause
    exit /b 1
)

REM Check Java installation
echo [1/4] Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Java not found!
    echo.
    echo Please install Java 11 or higher from:
    echo https://adoptium.net/
    echo.
    echo After installation, restart your computer and try again.
    echo.
    pause
    exit /b 1
)
echo ✅ Java is installed

REM Check JavaFX libraries
echo [2/4] Checking JavaFX libraries...
if not exist "lib\javafx.controls.jar" (
    echo ❌ JavaFX libraries missing!
    echo.
    echo Please ensure all JavaFX JAR files are in the lib folder:
    echo - javafx.controls.jar
    echo - javafx.fxml.jar
    echo - javafx.graphics.jar
    echo - javafx.base.jar
    echo.
    echo Download JavaFX from: https://openjfx.io/
    echo.
    pause
    exit /b 1
)
echo ✅ JavaFX libraries found

REM Create necessary directories
echo [3/4] Setting up directories...
if not exist "build\classes" mkdir "build\classes"
if not exist "txt Files" mkdir "txt Files"
if not exist "images" mkdir "images"
echo ✅ Directories ready

REM Compile the application
echo [4/4] Compiling application...
javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java
if %errorlevel% neq 0 (
    echo ❌ Compilation failed!
    echo.
    echo Please check the error messages above.
    echo Common issues:
    echo - Missing JavaFX libraries
    echo - Java version incompatibility
    echo - Source code errors
    echo.
    pause
    exit /b 1
)
echo ✅ Compilation successful

REM Launch the application
echo.
echo 🚀 Starting Airbnb System...
echo.
echo If the application doesn't start, check the console for errors.
echo.

java -cp "lib/*;build/classes" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem

REM Handle application exit
echo.
if %errorlevel% neq 0 (
    echo ❌ Application exited with error code %errorlevel%
    echo.
    echo Common solutions:
    echo - Check that JavaFX is properly installed
    echo - Ensure all JAR files are in the lib folder
    echo - Try running from command prompt for more details
) else (
    echo ✅ Application closed successfully
)

echo.
echo Thank you for using Airbnb System!
echo.
pause
