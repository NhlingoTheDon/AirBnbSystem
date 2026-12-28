@echo off
title Create JavaFX JAR
echo ========================================
echo    CREATING JAVAFX JAR FILE
echo ========================================
echo.

REM Change to script directory
cd /d "%~dp0"

echo [1/6] Checking Java installation...
java -version
if %errorlevel% neq 0 (
    echo ERROR: Java not found!
    pause
    exit /b 1
)
echo ✅ Java found

echo.
echo [2/6] Creating build directories...
if not exist "build\classes" mkdir "build\classes"
if not exist "build\resources" mkdir "build\resources"
if not exist "txt Files" mkdir "txt Files"
if not exist "images" mkdir "images"
echo ✅ Directories created

echo.
echo [3/6] Copying resources...
REM Copy FXML files
xcopy "src\airbnbsystem\*.fxml" "build\resources\" /Y /Q
REM Copy CSS files
xcopy "src\airbnbsystem\*.css" "build\resources\" /Y /Q
REM Copy images
if exist "src\airbnbsystem\images" xcopy "src\airbnbsystem\images\*" "build\resources\images\" /Y /Q /S
echo ✅ Resources copied

echo.
echo [4/6] Compiling application...
javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java
if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)
echo ✅ Compilation successful

echo.
echo [5/6] Creating JAR file...
REM Create manifest file
echo Main-Class: airbnbsystem.AirbnbSystem > manifest.mf
echo Class-Path: lib/javafx.controls.jar lib/javafx.fxml.jar lib/javafx.graphics.jar lib/javafx.base.jar >> manifest.mf

REM Create JAR with resources
jar cfm AirbnbSystem.jar manifest.mf -C build/classes . -C build/resources .

if %errorlevel% neq 0 (
    echo ERROR: JAR creation failed!
    pause
    exit /b 1
)

echo ✅ JAR file created: AirbnbSystem.jar

echo.
echo [6/6] Creating launchers...

REM Create JavaFX launcher
echo @echo off > RunJavaFXJAR.bat
echo title Airbnb System >> RunJavaFXJAR.bat
echo java --module-path lib --add-modules javafx.controls,javafx.fxml -jar AirbnbSystem.jar >> RunJavaFXJAR.bat
echo pause >> RunJavaFXJAR.bat

REM Create simple launcher
echo @echo off > RunJAR.bat
echo title Airbnb System >> RunJAR.bat
echo java -jar AirbnbSystem.jar >> RunJAR.bat
echo pause >> RunJAR.bat

REM Create VBS launcher for JAR
echo Set objShell = CreateObject("WScript.Shell") > RunJAR.vbs
echo objShell.CurrentDirectory = CreateObject("Scripting.FileSystemObject").GetParentFolderName(WScript.ScriptFullName) >> RunJAR.vbs
echo objShell.Run "java --module-path lib --add-modules javafx.controls,javafx.fxml -jar AirbnbSystem.jar", 1, False >> RunJAR.vbs

echo ✅ Launchers created:
echo - RunJavaFXJAR.bat (with JavaFX modules)
echo - RunJAR.bat (simple launcher)
echo - RunJAR.vbs (VBScript launcher)

echo.
echo ========================================
echo    JAR CREATION COMPLETE!
echo ========================================
echo.
echo You can now run the application by:
echo 1. Double-clicking 'RunJavaFXJAR.bat' (RECOMMENDED)
echo 2. Double-clicking 'RunJAR.vbs' (VBScript version)
echo 3. Double-clicking 'RunJAR.bat' (simple version)
echo 4. Running: java -jar AirbnbSystem.jar
echo.
echo The JAR file is ready for distribution!
pause
