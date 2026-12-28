@echo off
title Airbnb System - Java 25 Compatibility Fix
echo ========================================
echo    AIRBNB SYSTEM - JAVA 25 FIX
echo ========================================
echo.
echo PROBLEM IDENTIFIED:
echo Your system has Java 25 installed, which is incompatible with the JavaFX
echo libraries in this project. Java 25 is very new and has breaking changes
echo that prevent JavaFX from initializing properly.
echo.
echo SOLUTIONS (Choose one):
echo.
echo OPTION 1 - RECOMMENDED: Install Java 17 or Java 21
echo ===================================================
echo 1. Download Java 17 or Java 21 from: https://adoptium.net/
echo 2. Install it alongside Java 25
echo 3. Update your PATH to point to the compatible Java version
echo 4. Run the original AirbnbSystem.bat
echo.
echo OPTION 2 - QUICK FIX: Use the existing JAR file
echo ================================================
echo The project includes a pre-built JAR file that might work better.
echo.
set /p choice="Do you want to try launching the JAR file? (y/n): "
if /i "%choice%"=="y" (
    echo.
    echo Attempting to launch JAR file...
    if exist "AirbnbSystem.jar" (
        java -jar AirbnbSystem.jar
    ) else (
        echo ERROR: AirbnbSystem.jar not found!
        echo Please ensure the JAR file exists in the project directory.
    )
) else (
    echo.
    echo Please install Java 17 or Java 21 for the best compatibility.
    echo Download from: https://adoptium.net/
)
echo.
echo For more information about JavaFX compatibility:
echo https://openjfx.io/openjfx-docs/
echo.
pause
