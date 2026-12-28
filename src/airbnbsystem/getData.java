/*
 * Global Data Utility - Application State Management
 * 
 * This class provides global access to application-wide data and state information.
 * It serves as a simple data holder for information that needs to be shared
 * across different parts of the application, such as user session data.
 * 
 * Features:
 * - Global username storage for session management
 * - File path storage for application resources
 * - Static access for easy data sharing across controllers
 * - Simple state management for user authentication
 * 
 * Usage:
 * - Stores logged-in user information
 * - Maintains file paths for data storage
 * - Provides centralized access to application state
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

/**
 * Global data utility class for application state management
 * 
 * This class provides static fields for storing and accessing
 * application-wide data that needs to be shared across different
 * controllers and components of the Airbnb system.
 */
public class getData {
    // Global user session data
    public static String username;  // Stores the username of the currently logged-in user
    
    // Global application paths
    public static String path;      // Stores file paths for application resources and data files
    
}
