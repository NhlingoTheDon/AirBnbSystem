/*
 * Admin Sign-In Controller - Administrator Authentication Management
 * 
 * This controller handles administrator authentication functionality including:
 * - Admin login with database credential verification
 * - Window management operations (minimize, close)
 * - Navigation to admin dashboard upon successful login
 * - Database-based admin credential validation
 * 
 * Features:
 * - Database-driven admin authentication
 * - Secure credential verification using prepared statements
 * - Session management for admin users
 * - Error handling for authentication failures
 * - Window management functionality
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * Controller for Admin Sign-In Interface
 * 
 * This controller manages the administrator authentication interface,
 * providing secure login functionality with database verification.
 * It handles form validation, credential checking, and navigation
 * to the admin dashboard upon successful authentication.
 * 
 * The controller uses database-based authentication for enhanced security
 * and proper admin session management.
 */
public class AdminSignInController {
    

    // FXML UI Components - Admin Sign-In Form
    @FXML
    private Button signIn_close;        // Button to close the admin sign-in window

    @FXML
    private AnchorPane signIn_form;     // Container for the admin sign-in form

    @FXML
    private Button signIn_loginBtn;     // Button to submit admin login credentials

    @FXML
    private Button signIn_minimize;     // Button to minimize the admin sign-in window

    @FXML
    private PasswordField signIn_password; // Password input field for admin login

    @FXML
    private TextField signIn_username;  // Username input field for admin login

    // Database connection and query objects
    private Connection connect;         // Database connection object
    private PreparedStatement prepare;  // Prepared statement for secure SQL queries
    private Statement statement;        // Statement object for SQL queries
    private ResultSet result;           // Result set for storing query results

   

    /**
     * Closes the admin sign-in window and exits the application
     * Called when the close button is clicked on the admin sign-in form
     */
    public void siginIn_close(){
        System.exit(0);
    }

    /**
     * Minimizes the admin sign-in window
     * Called when the minimize button is clicked on the admin sign-in form
     */
    public void signIn_minimize(){
        Stage stage = (Stage) signIn_form.getScene().getWindow();
        stage.setIconified(true);
    }

    /**
     * Handles admin login process with database verification
     * 
     * This method processes admin login by:
     * 1. Validating that username and password fields are not empty
     * 2. Establishing database connection
     * 3. Using prepared statement to securely verify credentials
     * 4. Setting up admin session data
     * 5. Navigating to admin dashboard on successful login
     * 6. Displaying appropriate error messages for failed attempts
     * 
     * The method uses database-based authentication for enhanced security.
     */
    public void signIn(){

        // SQL query to verify admin credentials using prepared statement for security
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        connect = database.connectDb();

        try{
            // Create prepared statement to prevent SQL injection
            prepare = connect.prepareStatement(sql);
            prepare.setString(1, signIn_username.getText());
            prepare.setString(2, signIn_password.getText());
            result = prepare.executeQuery();

            Alert alert;

            // Validate that both username and password fields are filled
            if(signIn_username.getText().isEmpty() || signIn_password.getText().isEmpty()){
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in all blank fields");
                alert.showAndWait();
            } else {
                // Check if admin credentials are valid
                if(result.next()){
                    // Set up admin session data
                    getData.username = signIn_username.getText();

                    // Show success message
                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Login Successful!");
                    alert.showAndWait();

                    // Hide the current admin sign-in window
                    signIn_loginBtn.getScene().getWindow().hide();

                    // Load and display the admin dashboard
                    Parent root = FXMLLoader.load(getClass().getResource("AdminDashboard.fxml"));

                    Stage stage = new Stage();
                    Scene scene = new Scene(root);

                    stage.setScene(scene);
                    stage.show();

                } else {
                    // Display error message for failed login
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Login Failed! Wrong Username/Password.");
                    alert.showAndWait();
                }
            }

        } catch (Exception e) {
            // Handle any database or application errors
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("An error occurred: " + e.getMessage());
            alert.showAndWait();
        }
        }
    
    
    

}