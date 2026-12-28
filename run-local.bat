@echo off
title Airbnb System - Local Run
setlocal
cd /d "%~dp0"

if not exist "lib\javafx.controls.jar" (
    echo ERROR: JavaFX libraries not found in lib folder.
    pause
    exit /b 1
)

set "JFX=C:\Program Files\Java\javafx-sdk-25"
if not exist "%JFX%\lib\javafx.controls.jar" (
    echo ERROR: JavaFX SDK 25 not found at %JFX%
    echo Install it from https://openjfx.io/ or set JFX to your SDK path.
    pause
    exit /b 1
)

if not exist "build\classes\airbnbsystem\AirbnbSystem.class" (
    echo Compiling application...
    if not exist "build\classes" mkdir "build\classes"
    javac -cp "lib\*" -d build\classes src\airbnbsystem\*.java
    if errorlevel 1 (
        echo ERROR: Compilation failed.
        pause
        exit /b 1
    )
    copy /y src\airbnbsystem\*.fxml build\classes\airbnbsystem\ >nul
    copy /y src\airbnbsystem\*.css build\classes\airbnbsystem\ >nul
    echo Compilation successful.
)

set "PATH=%JFX%\bin;%PATH%"
echo Launching Airbnb System...
java -cp "lib\*;build\classes" --module-path "%JFX%\lib" --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem

if errorlevel 1 (
    echo.
    echo Application exited with an error. See messages above.
    pause
)