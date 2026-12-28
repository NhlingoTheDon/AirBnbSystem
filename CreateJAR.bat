@echo off
title Create Airbnb System JAR
echo ========================================
echo    CREATING AIRBNB SYSTEM JAR
echo ========================================
echo.

REM Compile the application first
echo Compiling application...
javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java
if %errorlevel% neq 0 (
    echo ERROR: Compilation failed
    pause
    exit /b 1
)

echo ✓ Compilation successful

REM Create manifest file
echo Creating manifest...
echo Main-Class: airbnbsystem.AirbnbSystem > manifest.mf
echo Class-Path: lib/javafx.controls.jar lib/javafx.fxml.jar lib/javafx.graphics.jar lib/javafx.base.jar >> manifest.mf

REM Create JAR file
echo Creating JAR file...
jar cfm AirbnbSystem.jar manifest.mf -C build/classes .
if %errorlevel% neq 0 (
    echo ERROR: JAR creation failed
    pause
    exit /b 1
)

echo ✓ JAR file created: AirbnbSystem.jar

REM Create a launcher for the JAR
echo Creating JAR launcher...
echo @echo off > RunJAR.bat
echo title Airbnb System >> RunJAR.bat
echo java -jar AirbnbSystem.jar >> RunJAR.bat
echo pause >> RunJAR.bat

echo ✓ JAR launcher created: RunJAR.bat

echo.
echo ========================================
echo    JAR CREATION COMPLETE!
echo ========================================
echo.
echo You can now run the application using:
echo 1. Double-click 'RunJAR.bat'
echo 2. Or run: java -jar AirbnbSystem.jar
echo.
pause
