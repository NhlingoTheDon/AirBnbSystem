/*
 * Airbnb System - Main Application Class
 * 
 * This is the main entry point for the Airbnb System JavaFX application.
 * It handles the initial window setup, draggable window functionality,
 * and loads the welcome screen as the first interface.
 * 
 * Features:
 * - Draggable window (no title bar)
 * - Welcome screen initialization
 * - Application lifecycle management
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

/**
 * Main Application Class for Airbnb System
 * 
 * This class extends JavaFX Application and serves as the entry point
 * for the entire Airbnb management system. It initializes the primary
 * stage with a custom draggable window and loads the welcome interface.
 * 
 * The application provides a modern, user-friendly interface for managing
 * Airbnb listings, bookings, reviews, and user interactions.
 */
public class AirbnbSystem extends Application {

    // Variables to track mouse position for window dragging functionality
    private double x = 0; // X coordinate of mouse press
    private double y = 0; // Y coordinate of mouse press

    /**
     * Main entry point for the JavaFX application
     * 
     * This method is called when the application starts and performs the following:
     * 1. Loads the Welcome.fxml file to create the initial user interface
     * 2. Sets up the scene with the loaded FXML content
     * 3. Implements custom window dragging functionality (since we don't have a title bar)
     * 4. Displays the application window
     * 
     * @param stage The primary stage for this application
     * @throws Exception If there's an error loading the FXML file or setting up the scene
     */
    @Override
    public void start(Stage stage) throws Exception {
        // Load the welcome screen FXML file
        Parent root = FXMLLoader.load(getClass().getResource("Welcome.fxml"));
        
        // Create a new scene with the loaded FXML content
        Scene scene = new Scene(root);

        // Set up mouse press event handler to capture initial mouse position
        // This is needed for implementing custom window dragging functionality
        root.setOnMousePressed((MouseEvent event) -> {
            x = event.getSceneX(); // Store the X coordinate relative to the scene
            y = event.getSceneY(); // Store the Y coordinate relative to the scene
        });

        // Set up mouse drag event handler to move the window
        // This allows users to drag the window around the screen without a title bar
        root.setOnMouseDragged((MouseEvent event) -> {
            // Calculate new window position based on mouse movement
            stage.setX(event.getScreenX() - x); // Set window X position
            stage.setY(event.getScreenY() - y); // Set window Y position
        });
        
        // Set the scene on the stage and display the window
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Main method - Entry point for the application
     * 
     * This method launches the JavaFX application by calling the launch() method
     * inherited from the Application class. The launch() method will:
     * 1. Initialize the JavaFX runtime
     * 2. Create an instance of this class
     * 3. Call the start() method on the JavaFX Application Thread
     * 
     * @param args Command line arguments passed to the application
     */
    public static void main(String[] args) {
        // Launch the JavaFX application
        launch(args);
    }
    
}
