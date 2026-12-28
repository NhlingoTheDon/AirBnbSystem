/*
 * Database Connection Utility - MySQL Database Management
 * 
 * This class provides database connectivity functionality for the Airbnb system.
 * It handles the connection to the MySQL database and provides a centralized
 * method for establishing database connections throughout the application.
 * 
 * Features:
 * - MySQL database connection management
 * - Centralized connection configuration
 * - Error handling for connection failures
 * - Support for both admin and transaction data operations
 * 
 * Database Configuration:
 * - Host: localhost
 * - Port: 3306
 * - Database: airbnb
 * - Username: root
 * - Password: (empty)
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Database connection utility class
 * 
 * This class provides static methods for establishing and managing
 * database connections to the MySQL database used by the Airbnb system.
 * It uses the legacy MySQL JDBC driver for compatibility.
 */
public class database {

    /**
     * Establishes a connection to the MySQL database
     * 
     * This method creates and returns a connection to the MySQL database
     * configured for the Airbnb system. It uses the legacy MySQL JDBC driver
     * and connects to the 'airbnb' database on localhost.
     * 
     * Connection Details:
     * - Driver: com.mysql.jdbc.Driver (legacy driver for compatibility)
     * - URL: jdbc:mysql://localhost:3306/airbnb
     * - Username: root
     * - Password: (empty)
     * 
     * @return Connection object if successful, null if connection fails
     */
    public static Connection connectDb() {
        try {
            // Load the MySQL JDBC driver (using legacy driver for compatibility)
            Class.forName("com.mysql.jdbc.Driver");
            
            // Establish connection to the MySQL database
            // Database: 'airbnb' - contains tables for admin data and transactions
            Connection connect = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/airbnb", // Database connection URL
                "root",                               // Database username
                ""                                    // Database password (empty)
            );
            
            return connect; // Return the established connection
        } catch (Exception e) {
            // Log the exception and return null if connection fails
            e.printStackTrace();
            return null;
        }
    }
}