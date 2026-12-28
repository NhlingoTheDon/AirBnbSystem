@echo off
echo Testing Airbnb System Booking Functionality...
echo.
echo Welcome Page Features:
echo - Airbnb logo (house emoji 🏠) and "airbnb" title with proper styling
echo - "Choose your role to continue" subtitle
echo - User button (teal) and Admin button (white with red text)
echo - Professional styling with shadows and hover effects
echo - Clean, modern design with Airbnb branding
echo - Window controls: Minimize (-) and Close (x) buttons in top-right
echo.
echo Instructions for testing:
echo 1. The application should start with the Welcome screen
echo 2. Test window controls:
echo    - Click the minimize button (-) in top-right to minimize the window
echo    - Click the close button (x) in top-right to close the application
echo 3. Click "User" to go to login
echo 4. Login with any credentials (or create account)
echo 5. You should see the User Dashboard with:
echo    - Navigation buttons on the left (Home, Bookings, Reviews, Chat, Host)
echo    - Personalized welcome message (e.g., "Welcome keke!")
echo    - Username displayed in the navigation area
echo    - Property listings table (top) - with scroll bars
echo    - Booking form (middle) 
echo 5. To test navigation:
echo    - Click "Home" to see your bookings dashboard with property images and dates
echo    - Click "Host" to see property management form
echo    - Click "Bookings" to see booking form
echo    - Click "Reviews" to see reviews with tabs (Latest, 30 Days, All Reviews)
echo    - Click "Chat" to see the chat interface for messaging
echo 6. To test chat:
echo    - Click "Chat" to see the chat interface
echo    - Type messages in the input field and press Enter or click Send
echo    - Messages are stored in txt Files/chat.txt
echo    - Use "Clear Chat" to remove all messages
echo    - Use "Refresh" to reload messages from file
echo    - Messages show username, timestamp, and content
echo 7. To test home page:
echo    - Click "Home" to see your bookings dashboard
echo    - View all your bookings with property images and check-in dates
echo    - See booking status: Upcoming (green), Check-in Today (yellow), Completed (gray)
echo    - Check booking statistics at the bottom
echo 8. To test reviews:
echo    - Click "Reviews" to see the reviews page
echo    - Use tabs: "Latest" (10 most recent), "30 Days" (recent reviews), "All Reviews"
echo    - View review statistics at the bottom
echo 9. To test booking:
echo    - Select a property from the booking table
echo    - Click "Select Place" 
echo    - Enter dates (YYYY-MM-DD format)
echo    - Set number of guests
echo    - Click "Book"
echo 10. Click "Receipt" to see receipt for the last booking made (no history table needed)
echo 11. After making a booking, click "Home" to see it appear in your bookings dashboard
echo    - You should see property images for your bookings
echo    - If no image is available, you'll see a placeholder with property type
echo 12. To test personalized welcome:
echo    - Check that the welcome message shows "Welcome [your username]!"
echo    - For example, if you login as "keke", it should show "Welcome keke!"
echo    - The username should also be displayed below the welcome message
echo    - Chat messages will also use this username
echo 13. To test sign out:
echo    - Click "Sign Out" button at the bottom of the navigation
echo    - Confirm the sign out dialog
echo    - You should be returned to the welcome page
echo.
echo Starting application...
java -cp "lib/*;build/classes" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem
pause
