@echo off
REM Airbnb System - Ultimate Launcher
REM This file provides the best executable experience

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

REM Check Java installation
echo [1/4] Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Java not found! Please install Java 11+ from https://adoptium.net/
    echo.
    pause
    exit /b 1
)
echo ✅ Java is installed

REM Check JavaFX libraries
echo [2/4] Checking JavaFX libraries...
if not exist "lib\javafx.controls.jar" (
    echo ❌ JavaFX libraries missing! Please ensure all JAR files are in lib folder
    echo.
    pause
    exit /b 1
)
echo ✅ JavaFX libraries found

REM Compile if needed
echo [3/4] Checking application compilation...
if not exist "build\classes\airbnbsystem\AirbnbSystem.class" (
    echo 🔨 Compiling application...
    javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java
    if %errorlevel% neq 0 (
        echo ❌ Compilation failed! Check source code for errors
        echo.
        pause
        exit /b 1
    )
    echo ✅ Compilation successful
) else (
    echo ✅ Application already compiled
)

REM Create data directories if they don't exist
if not exist "txt Files" mkdir "txt Files"
if not exist "images" mkdir "images"

REM Launch application
echo [4/4] Launching Airbnb System...
echo.
echo 🚀 Starting application...
echo.

java -cp "lib/*;build/classes" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem

REM Handle exit
echo.
if %errorlevel% neq 0 (
    echo ❌ Application exited with error code %errorlevel%
) else (
    echo ✅ Application closed successfully
)
echo.
echo Thank you for using Airbnb System!
pause
