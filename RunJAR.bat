@echo off
title Airbnb System
echo Starting Airbnb System...
java --module-path lib --add-modules javafx.controls,javafx.fxml -jar AirbnbSystem.jar
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Failed to start the application!
    echo Make sure Java is installed and the JAR file exists.
    pause
)
