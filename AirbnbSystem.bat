@echo off
title Airbnb System - Launcher
echo ========================================
echo    AIRBNB SYSTEM LAUNCHER
echo ========================================
echo.
echo Starting Airbnb System...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11 or higher from https://adoptium.net/
    pause
    exit /b 1
)

REM Check if required files exist
if not exist "lib\javafx.controls.jar" (
    echo ERROR: JavaFX libraries not found in lib folder
    echo Please ensure all JavaFX JAR files are in the lib directory
    pause
    exit /b 1
)

if not exist "build\classes\airbnbsystem\AirbnbSystem.class" (
    echo Compiling application...
    javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java
    if %errorlevel% neq 0 (
        echo ERROR: Compilation failed
        pause
        exit /b 1
    )
    echo Compilation successful!
)

echo Launching Airbnb System...
echo.

REM Check Java version and provide appropriate launch method
echo Checking Java version compatibility...
java -version 2>&1 | findstr "version" > temp_version.txt
set /p java_version=<temp_version.txt
del temp_version.txt

echo %java_version% | findstr "25" >nul
if %errorlevel% equ 0 (
    echo WARNING: Java 25 detected - this version has compatibility issues with JavaFX
    echo.
    echo SOLUTIONS:
    echo 1. Install Java 17 or Java 21 (recommended for JavaFX compatibility)
    echo 2. Download from: https://adoptium.net/
    echo 3. Or try the alternative launch method below
    echo.
    echo Attempting alternative launch method...
    java -cp "lib/*;build/classes" --module-path lib --add-modules javafx.controls,javafx.fxml --add-opens java.base/java.lang=ALL-UNNAMED --add-opens java.base/java.util=ALL-UNNAMED --add-opens java.base/java.lang.reflect=ALL-UNNAMED --add-opens java.base/java.text=ALL-UNNAMED --add-opens java.desktop/java.awt.font=ALL-UNNAMED --enable-native-access=javafx.graphics -Djava.awt.headless=false -Dprism.order=es2,sw airbnbsystem.AirbnbSystem
) else (
    echo Java version appears compatible, launching normally...
    java -cp "lib/*;build/classes" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem
)

REM If the application exits, show a message
if %errorlevel% neq 0 (
    echo.
    echo ========================================
    echo APPLICATION FAILED TO LAUNCH
    echo ========================================
    echo.
    echo The most likely cause is Java version compatibility.
    echo.
    echo SOLUTIONS:
    echo 1. Install Java 17 or Java 21 (recommended)
    echo    Download from: https://adoptium.net/
    echo.
    echo 2. Run the compatibility fix tool:
    echo    AirbnbSystem_Java25_Fix.bat
    echo.
    echo 3. Check if you have multiple Java versions installed
    echo    and ensure your PATH points to a compatible version.
    echo.
    echo Current Java version detected: %java_version%
    echo.
    pause
) else (
    echo.
    echo Application closed successfully
)
