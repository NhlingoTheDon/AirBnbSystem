/*
 * Welcome Controller - Entry Point Controller
 * 
 * This controller manages the welcome screen of the Airbnb System application.
 * It provides navigation options for users to choose between user and admin access,
 * and handles window management operations like minimize and close.
 * 
 * Features:
 * - User/Admin role selection
 * - Window management (minimize, close)
 * - Scene navigation to appropriate login screens
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Controller for the Welcome Screen
 * 
 * This controller handles the initial welcome interface where users can choose
 * between accessing the system as a regular user or as an administrator.
 * It manages the transition to the appropriate login screens and provides
 * basic window management functionality.
 */
public class WelcomeController {

    // FXML UI Components - Buttons for role selection
    @FXML
    private Button userBtn;        // Button to access user login/signup interface

    @FXML
    private Button adminBtn;       // Button to access admin login interface

    // FXML UI Components - Labels for branding and information
    @FXML
    private Label airbnb_logo;     // Label displaying the Airbnb logo (emoji)

    @FXML
    private Label airbnb_title;    // Label displaying the main application title

    @FXML
    private Label welcome_subtitle; // Label displaying welcome message or subtitle

    // FXML UI Components - Window management buttons
    @FXML
    private Button welcome_minimize; // Button to minimize the application window

    @FXML
    private Button welcome_close;    // Button to close the application window

    /**
     * Initialize method called when the FXML is loaded
     * 
     * This method is automatically called by JavaFX when the FXML file is loaded.
     * It performs any necessary initialization for the welcome screen components.
     * Currently, it just logs the initialization since the logo is handled via CSS styling.
     */
    @FXML
    public void initialize() {
        // The logo is now a styled Label with emoji, no additional initialization needed
        System.out.println("Welcome page initialized with Airbnb logo and title");
    }

    /**
     * Handles the minimize button click event
     * 
     * This method minimizes the welcome window when the minimize button is clicked.
     * It safely gets the stage from the event source and sets it to iconified state.
     * 
     * @param event The action event triggered by clicking the minimize button
     */
    @FXML
    private void handleMinimize(ActionEvent event) {
        try {
            // Get the stage from the event source and minimize it
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setIconified(true); // Minimize the window to the taskbar
            System.out.println("Welcome window minimized");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error minimizing window: " + e.getMessage());
        }
    }

    /**
     * Handles the close button click event
     * 
     * This method closes the welcome window when the close button is clicked.
     * It safely gets the stage from the event source and closes it.
     * 
     * @param event The action event triggered by clicking the close button
     */
    @FXML
    private void handleClose(ActionEvent event) {
        try {
            // Get the stage from the event source and close it
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close(); // Close the window completely
            System.out.println("Welcome window closed");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error closing window: " + e.getMessage());
        }
    }

    /**
     * Handles the user button click event
     * 
     * This method is triggered when the user clicks the "User" button on the welcome screen.
     * It loads the user login/signup interface (FXMLDocument.fxml) and transitions to it.
     * The current welcome window is closed after successfully opening the user interface.
     * 
     * @param event The action event triggered by clicking the user button
     */
    @FXML
    private void handleUserButtonAction(ActionEvent event) {
        try {
            // Load the user login/signup FXML file
            Parent userParent = FXMLLoader.load(getClass().getResource("FXMLDocument.fxml"));
            Scene userScene = new Scene(userParent);

            // Get the current stage (welcome window)
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // Create a new stage for the user login/signup interface
            Stage userStage = new Stage();
            userStage.setScene(userScene);
            userStage.show();

            // Close the current welcome window to complete the transition
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error loading user interface: " + e.getMessage());
        }
    }

    /**
     * Handles the admin button click event
     * 
     * This method is triggered when the user clicks the "Admin" button on the welcome screen.
     * It loads the admin login interface (AdminSignIn2.fxml) and transitions to it.
     * The current welcome window is closed after successfully opening the admin interface.
     * 
     * @param event The action event triggered by clicking the admin button
     */
    @FXML
    private void handleAdminButtonAction(ActionEvent event) {
        try {
            // Load the admin login FXML file
            Parent adminParent = FXMLLoader.load(getClass().getResource("AdminSignIn2.fxml"));
            Scene adminScene = new Scene(adminParent);

            // Get the current stage (welcome window)
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // Create a new stage for the admin login interface
            Stage adminStage = new Stage();
            adminStage.setScene(adminScene);
            adminStage.show();

            // Close the current welcome window to complete the transition
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error loading admin interface: " + e.getMessage());
        }
    }
}