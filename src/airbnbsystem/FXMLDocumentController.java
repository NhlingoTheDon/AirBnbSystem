/*
 * User Authentication Controller - Login and Signup Management
 * 
 * This controller handles user authentication functionality including:
 * - User registration (signup) with validation
 * - User login with credential verification
 * - Form switching between login and signup
 * - Email validation using regex patterns
 * - File-based user data storage
 * - Navigation to user dashboard upon successful login
 * 
 * Features:
 * - Email format validation
 * - Password strength requirements (minimum 8 characters)
 * - Username uniqueness checking
 * - Secure file-based user storage
 * - Form validation and error handling
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * Controller for User Authentication (Login/Signup)
 * 
 * This controller manages the user authentication interface, providing both
 * login and signup functionality. It handles form validation, user data storage,
 * and navigation to the appropriate dashboard upon successful authentication.
 * 
 * The controller uses file-based storage for user data and implements proper
 * validation for email formats, password strength, and username uniqueness.
 */
public class FXMLDocumentController implements Initializable {
    
    // FXML UI Components - Sign In Form
    @FXML
    private Hyperlink signIn_createAccount;  // Link to switch to signup form

    @FXML
    private AnchorPane signIn_form;          // Container for sign in form

    @FXML
    private Button signIn_loginBtn;          // Button to submit login credentials

    @FXML
    private Button signIn_minimize;          // Button to minimize window

    @FXML
    private PasswordField signIn_password;   // Password input field for login

    @FXML
    private TextField signIn_username;       // Username input field for login

    // FXML UI Components - Sign Up Form
    @FXML
    private Hyperlink signUp_alreadyHaveAccount; // Link to switch to login form

    @FXML
    private Button signUp_btn;               // Button to submit registration

    @FXML
    private Button signUp_close;             // Button to close window

    @FXML
    private TextField signUp_email;          // Email input field for registration

    @FXML
    private AnchorPane signUp_form;          // Container for sign up form

    @FXML
    private Button signUp_minimize;          // Button to minimize window

    @FXML
    private PasswordField signUp_password;   // Password input field for registration

    @FXML
    private TextField signUp_username;       // Username input field for registration

    @FXML
    private ImageView signUpImageView;       // Image view for signup form (if needed)

    // Static variables for user session management
    public static String loggedInUsername;   // Stores the username of the logged-in user

    // Constants for file operations
    private static final String USERS_FILE = "txt Files/users.txt"; // Path to user data file

    /**
     * Validates email format using regex pattern
     * 
     * This method checks if the entered email address follows a valid email format.
     * It uses a regex pattern to validate the email structure and displays an error
     * message if the email format is invalid.
     * 
     * Email format requirements:
     * - Must start with alphanumeric character
     * - Can contain letters, numbers, dots, and underscores
     * - Must contain @ symbol
     * - Domain must have at least one dot and valid extension
     * 
     * @return true if email format is valid, false otherwise
     */
    public boolean validEmail() {
        // Regex pattern for email validation
        Pattern pattern = Pattern.compile("[a-zA-Z0-9][a-zA-Z0-9._]*@[a-zA-Z0-9]+([.][a-zA-Z]+)+");
        Matcher match = pattern.matcher(signUp_email.getText());
        Alert alert;

        // Check if the email matches the pattern and the entire string is valid
        if (match.find() && match.group().equals(signUp_email.getText())) {
            return true; // Email format is valid
        } else {
            // Display error message for invalid email format
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid email");
            alert.showAndWait();
            return false; // Email format is invalid
        }
    }

    /**
     * Handles user registration (signup) process
     * 
     * This method processes user registration by:
     * 1. Validating all required fields are filled
     * 2. Checking password strength (minimum 8 characters)
     * 3. Validating email format
     * 4. Checking username uniqueness
     * 5. Generating unique user ID
     * 6. Saving user data to file
     * 7. Clearing form fields on success
     * 
     * The method uses file-based storage with CSV format for user data persistence.
     */
    public void signUp() {
        try {
            Alert alert;
            
            // Validate that all required fields are filled
            if (signUp_username.getText().isEmpty() || signUp_email.getText().isEmpty() || signUp_password.getText().isEmpty()) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in all blank fields");
                alert.showAndWait();
                return;
            } 
            // Validate password strength (minimum 8 characters)
            else if (signUp_password.getText().length() < 8) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Password must be at least 8 characters");
                alert.showAndWait();
                return;
            } 
            // Validate email format
            else if (!validEmail()) {
                return; // validEmail() method already shows error message
            }

            // Ensure the users file and directory exist
            File file = new File(USERS_FILE);
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs(); // Create directory if it doesn't exist
            }

            // Create file with header if it doesn't exist
            if (!file.exists()) {
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                    bw.write("id,username,email,password"); // CSV header
                    bw.newLine();
                }
            }

            // Check if username already exists using Java 8 streams for efficiency
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                br.readLine(); // skip header line
                boolean usernameExists = br.lines()
                    .map(line -> line.split(","))
                    .anyMatch(parts -> parts.length >= 2 && parts[1].equals(signUp_username.getText()));
                
                if (usernameExists) {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText(signUp_username.getText() + " has already been taken. Please choose another username");
                    alert.showAndWait();
                    return;
                }
            }

            // Find the maximum existing ID and generate a new unique ID
            int maxId = 0;
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                br.readLine(); // skip header line
                maxId = br.lines()
                    .map(line -> line.split(","))
                    .filter(parts -> parts.length >= 1)
                    .mapToInt(parts -> Integer.parseInt(parts[0]))
                    .max()
                    .orElse(0); // Default to 0 if no users exist
            }

            int newId = maxId + 1; // Generate new unique ID

            // Append new user data to the file
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
                bw.write(newId + "," + signUp_username.getText() + "," + signUp_email.getText() + "," + signUp_password.getText());
                bw.newLine();
            }

            // Show success message
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information Message");
            alert.setHeaderText(null);
            alert.setContentText("Account has been created successfully!");
            alert.showAndWait();

            // Clear form fields after successful registration
            signUp_email.setText("");
            signUp_username.setText("");
            signUp_password.setText("");

        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Failed to create account.");
            alert.showAndWait();
        }
    }

    /**
     * Handles user login process
     * 
     * This method processes user login by:
     * 1. Validating that username and password fields are not empty
     * 2. Checking if the users file exists
     * 3. Verifying login credentials against stored user data
     * 4. Setting up user session data
     * 5. Navigating to the user dashboard on successful login
     * 6. Displaying appropriate error messages for failed attempts
     * 
     * The method uses file-based credential verification with Java 8 streams
     * for efficient data processing.
     */
    public void signIn() {
    try {
        Alert alert;
        
        // Validate that both username and password fields are filled
        if (signIn_username.getText().isEmpty() || signIn_password.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all blank fields");
            alert.showAndWait();
            return;
        }

        // Check if the users file exists
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("No users registered yet.");
            alert.showAndWait();
            return;
        }

        // Use Java 8 streams to efficiently check login credentials
        boolean loginSuccessful = false;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header line
            loginSuccessful = br.lines()
                .map(line -> line.split(","))
                .anyMatch(parts -> parts.length >= 4 && 
                         parts[1].equals(signIn_username.getText()) && 
                         parts[3].equals(signIn_password.getText()));
        }

        if (loginSuccessful) {
            // Set up user session data
            loggedInUsername = signIn_username.getText();
            getData.username = signIn_username.getText(); // Set the username for the dashboard
            
            // Show success message
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information Message");
            alert.setHeaderText(null);
            alert.setContentText("Login Successful!");
            alert.showAndWait();

            // Hide the current login window
            Stage currentStage = (Stage) signIn_loginBtn.getScene().getWindow();
            currentStage.hide();

            try {
                // Load and display the user dashboard
                Parent root = FXMLLoader.load(getClass().getResource("userDashboard.fxml"));
                Stage stage = new Stage();
                stage.setTitle("User Dashboard");
                stage.setScene(new Scene(root));
                stage.show();
                stage.setOnCloseRequest(e -> System.exit(0)); // Exit application when dashboard is closed
            } catch (IOException e) {
                e.printStackTrace();
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Failed to load dashboard: " + e.getMessage());
                alert.showAndWait();
                currentStage.show(); // Show login window again if dashboard fails to load
            }
        } else {
            // Display error message for failed login
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Login Failed! Wrong Username/Password.");
            alert.showAndWait();
        }
    } catch (Exception e) {
        e.printStackTrace();
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error Message");
        alert.setHeaderText(null);
        alert.setContentText("An unexpected error occurred: " + e.getMessage());
        alert.showAndWait();
    }
}
    /* Window Management Methods */

    /**
     * Closes the sign-in window and exits the application
     * Called when the close button is clicked on the sign-in form
     */
    public void siginIn_close(){
        System.exit(0);
    }

    /**
     * Closes the sign-up window and exits the application
     * Called when the close button is clicked on the sign-up form
     */
     public void signUp_close(){
        System.exit(0);
    }

    /**
     * Minimizes the sign-in window
     * Called when the minimize button is clicked on the sign-in form
     */
    public void signIn_minimize(){
        Stage stage = (Stage) signIn_form.getScene().getWindow();
        stage.setIconified(true);
    }
    
    /**
     * Minimizes the sign-up window
     * Called when the minimize button is clicked on the sign-up form
     */
     public void signUp_minimize(){
        Stage stage = (Stage) signUp_form.getScene().getWindow();
        stage.setIconified(true);
    }

    /* Form Navigation Methods */

    /**
     * Handles switching between sign-in and sign-up forms
     * 
     * This method uses lambda expressions for efficient event handling.
     * It toggles the visibility of the sign-in and sign-up forms based on
     * which hyperlink was clicked by the user.
     * 
     * @param event The action event triggered by clicking a form switch link
     */
    public void switchForm(ActionEvent event){
        if (event.getSource() == signIn_createAccount){
            // Switch from sign-in to sign-up form
            signIn_form.setVisible(false);
            signUp_form.setVisible(true);
        } else if (event.getSource() == signUp_alreadyHaveAccount){
            // Switch from sign-up to sign-in form
            signUp_form.setVisible(false);
            signIn_form.setVisible(true);
        }
    }

    /**
     * Initialize method called when the FXML is loaded
     * 
     * This method is automatically called by JavaFX when the FXML file is loaded.
     * Currently, no specific initialization is required as the forms are handled
     * by the FXML file itself.
     * 
     * @param url The location used to resolve relative paths for the root object
     * @param rb The resources used to localize the root object
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // No specific initialization required at this time
        // Form visibility and initial state are handled by FXML
    }    
    
}