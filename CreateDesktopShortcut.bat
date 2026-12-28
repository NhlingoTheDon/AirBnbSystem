@echo off
title Create Desktop Shortcut
echo ========================================
echo    CREATE DESKTOP SHORTCUT
echo ========================================
echo.

REM Get current directory
set "CURRENT_DIR=%CD%"

echo Creating desktop shortcut for Airbnb System...
echo.

REM Create desktop shortcut using PowerShell
powershell -Command "$WshShell = New-Object -comObject WScript.Shell; $Shortcut = $WshShell.CreateShortcut('%USERPROFILE%\Desktop\Airbnb System.lnk'); $Shortcut.TargetPath = '%CURRENT_DIR%\AirbnbSystem_Desktop.vbs'; $Shortcut.WorkingDirectory = '%CURRENT_DIR%'; $Shortcut.Description = 'Airbnb System - Property Management Application'; $Shortcut.IconLocation = 'shell32.dll,1'; $Shortcut.Save()"

if %errorlevel% neq 0 (
    echo ❌ Failed to create desktop shortcut
    echo.
    echo You can manually create a shortcut by:
    echo 1. Right-click on desktop
    echo 2. New → Shortcut
    echo 3. Browse to: %CURRENT_DIR%\AirbnbSystem_Desktop.vbs
    echo 4. Name it: Airbnb System
    echo.
    pause
    exit /b 1
)

echo ✅ Desktop shortcut created successfully!
echo.
echo You can now double-click "Airbnb System" on your desktop to run the application.
echo.

REM Also create a batch file shortcut
powershell -Command "$WshShell = New-Object -comObject WScript.Shell; $Shortcut = $WshShell.CreateShortcut('%USERPROFILE%\Desktop\Airbnb System (Batch).lnk'); $Shortcut.TargetPath = '%CURRENT_DIR%\AirbnbSystem_Desktop.bat'; $Shortcut.WorkingDirectory = '%CURRENT_DIR%'; $Shortcut.Description = 'Airbnb System - Batch Version'; $Shortcut.IconLocation = 'shell32.dll,1'; $Shortcut.Save()"

echo ✅ Created two desktop shortcuts:
echo - "Airbnb System" (VBScript version - recommended)
echo - "Airbnb System (Batch)" (Batch file version)
echo.

echo ========================================
echo    SETUP COMPLETE!
echo ========================================
echo.
echo Your Airbnb System is now ready to run from the desktop!
echo.
pause
