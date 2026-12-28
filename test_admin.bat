@echo off
echo ========================================
echo    ADMIN DASHBOARD TEST SCRIPT
echo ========================================
echo.
echo This script will compile and run the admin dashboard.
echo.
echo Instructions:
echo 1. Make sure you have JavaFX libraries in the lib folder
echo 2. The admin dashboard should load with:
echo    - Navigation buttons (Users, Listings, Transactions)
echo    - Users form showing user management
echo    - Listings form for property management
echo    - Transactions form for transaction history
echo.
echo 3. To test admin login:
echo    - Use any username/password (database connection may be required)
echo    - Or modify the login logic for testing
echo.
echo 4. Admin Dashboard Features:
echo    - Users: View, delete, and undo delete users
echo    - Listings: Add, update, delete, and search listings
echo    - Transactions: View transaction history
echo    - Sign Out: Return to welcome page
echo.
echo 5. Navigation Panel (Left Side):
echo    - Users button
echo    - Listings button  
echo    - Transactions button
echo    - Sign Out button (NEW - at the bottom)
echo.
echo Starting application...
java -cp "lib/*;build/classes" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem
pause
