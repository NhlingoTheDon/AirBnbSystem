@echo off
title Create Fat JAR
echo ========================================
echo    CREATING FAT JAR FILE
echo ========================================
echo.

REM Change to script directory
cd /d "%~dp0"

echo [1/7] Checking Java installation...
java -version
if %errorlevel% neq 0 (
    echo ERROR: Java not found!
    pause
    exit /b 1
)
echo ✅ Java found

echo.
echo [2/7] Creating build directories...
if not exist "build\classes" mkdir "build\classes"
if not exist "build\resources" mkdir "build\resources"
if not exist "build\lib" mkdir "build\lib"
if not exist "txt Files" mkdir "txt Files"
if not exist "images" mkdir "images"
echo ✅ Directories created

echo.
echo [3/7] Copying resources...
REM Copy FXML files
xcopy "src\airbnbsystem\*.fxml" "build\resources\" /Y /Q
REM Copy CSS files
xcopy "src\airbnbsystem\*.css" "build\resources\" /Y /Q
REM Copy images
if exist "src\airbnbsystem\images" xcopy "src\airbnbsystem\images\*" "build\resources\images\" /Y /Q /S
echo ✅ Resources copied

echo.
echo [4/7] Copying JavaFX libraries...
xcopy "lib\*.jar" "build\lib\" /Y /Q
echo ✅ JavaFX libraries copied

echo.
echo [5/7] Compiling application...
javac -cp "lib/*" -d build/classes src/airbnbsystem/*.java
if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)
echo ✅ Compilation successful

echo.
echo [6/7] Creating Fat JAR file...
REM Create manifest file
echo Main-Class: airbnbsystem.AirbnbSystem > manifest.mf
echo Class-Path: . >> manifest.mf

REM Create Fat JAR with all dependencies
jar cfm AirbnbSystem-Fat.jar manifest.mf -C build/classes . -C build/resources . -C build/lib .

if %errorlevel% neq 0 (
    echo ERROR: JAR creation failed!
    pause
    exit /b 1
)

echo ✅ Fat JAR file created: AirbnbSystem-Fat.jar

echo.
echo [7/7] Creating launchers...

REM Create simple launcher for Fat JAR
echo @echo off > RunFatJAR.bat
echo title Airbnb System >> RunFatJAR.bat
echo java -jar AirbnbSystem-Fat.jar >> RunFatJAR.bat
echo pause >> RunFatJAR.bat

REM Create VBS launcher for Fat JAR
echo Set objShell = CreateObject("WScript.Shell") > RunFatJAR.vbs
echo objShell.CurrentDirectory = CreateObject("Scripting.FileSystemObject").GetParentFolderName(WScript.ScriptFullName) >> RunFatJAR.vbs
echo objShell.Run "java -jar AirbnbSystem-Fat.jar", 1, False >> RunFatJAR.vbs

echo ✅ Launchers created:
echo - RunFatJAR.bat (batch launcher)
echo - RunFatJAR.vbs (VBScript launcher)

echo.
echo ========================================
echo    FAT JAR CREATION COMPLETE!
echo ========================================
echo.
echo You can now run the application by:
echo 1. Double-clicking 'RunFatJAR.bat' (RECOMMENDED)
echo 2. Double-clicking 'RunFatJAR.vbs' (VBScript version)
echo 3. Double-clicking 'AirbnbSystem-Fat.jar' (if Java is associated)
echo 4. Running: java -jar AirbnbSystem-Fat.jar
echo.
echo The Fat JAR includes all dependencies and is ready for distribution!
pause
