@echo off
title Test JAR File
echo ========================================
echo    TESTING JAR FILE
echo ========================================
echo.

echo [1/3] Checking JAR file exists...
if exist "AirbnbSystem.jar" (
    echo ✅ JAR file found: AirbnbSystem.jar
    for %%A in (AirbnbSystem.jar) do echo    Size: %%~zA bytes
) else (
    echo ❌ JAR file not found!
    pause
    exit /b 1
)

echo.
echo [2/3] Checking Java installation...
java -version
if %errorlevel% neq 0 (
    echo ❌ Java not found!
    pause
    exit /b 1
) else (
    echo ✅ Java is working
)

echo.
echo [3/3] Testing JAR execution...
echo Starting application (will close automatically if successful)...
timeout /t 3 /nobreak >nul
java -jar AirbnbSystem.jar
if %errorlevel% neq 0 (
    echo ❌ JAR execution failed!
    echo Try using RunJAR.bat or RunJAR.vbs instead
) else (
    echo ✅ JAR execution successful!
)

echo.
echo ========================================
echo    TEST COMPLETE
echo ========================================
echo.
echo If the application opened successfully, your JAR is working!
echo You can now double-click AirbnbSystem.jar to run it.
pause
