/*
 * Message Data Model - Chat Message Information Management
 * 
 * This class represents a chat message in the Airbnb system.
 * It contains all the essential information about a message including
 * the sender, message content, timestamp, and unique identifier.
 * 
 * This is a data transfer object (DTO) used for:
 * - Storing chat message information in memory
 * - Transferring message data between UI components and data storage
 * - Displaying message details in chat interfaces
 * - Managing chat history and message threads
 * - Formatting messages for display purposes
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

import java.time.LocalDateTime;

/**
 * Data model class for chat messages
 * 
 * This class encapsulates all the information related to a chat message
 * in the Airbnb system. It provides getter and setter methods for accessing
 * and modifying message data, and includes helper methods for formatting
 * display information.
 */
public class MessageData {
    // Core message information
    private String username;         // Username of the message sender
    private String message;          // The actual message content/text
    private LocalDateTime timestamp; // Date and time when the message was sent
    private String messageId;        // Unique identifier for the message

    /**
     * Constructor for creating a new MessageData object
     * 
     * @param username Username of the message sender
     * @param message The actual message content/text
     * @param timestamp Date and time when the message was sent
     * @param messageId Unique identifier for the message
     */
    public MessageData(String username, String message, LocalDateTime timestamp, String messageId) {
        this.username = username;
        this.message = message;
        this.timestamp = timestamp;
        this.messageId = messageId;
    }

    // Getter methods for accessing message data
    public String getUsername() { return username; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getMessageId() { return messageId; }

    // Setter methods for modifying message data
    public void setUsername(String username) { this.username = username; }
    public void setMessage(String message) { this.message = message; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setMessageId(String messageId) { this.messageId = messageId; }

    /**
     * Helper method to format timestamp for display
     * 
     * This method converts the LocalDateTime to a more readable string format
     * by replacing the 'T' separator with a space and limiting to 19 characters
     * to show only date and time without milliseconds.
     * 
     * @return Formatted timestamp string (e.g., "2024-01-15 14:30:25")
     */
    public String getFormattedTimestamp() {
        return timestamp.toString().replace("T", " ").substring(0, 19);
    }

    /**
     * Helper method to format the complete message for display
     * 
     * This method creates a formatted string that includes the timestamp,
     * username, and message content in a chat-like format suitable for
     * display in the user interface.
     * 
     * @return Formatted message string (e.g., "[2024-01-15 14:30:25] John: Hello everyone!")
     */
    public String getFormattedMessage() {
        return "[" + getFormattedTimestamp() + "] " + username + ": " + message;
    }
}
