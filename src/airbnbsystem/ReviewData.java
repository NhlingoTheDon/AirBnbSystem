/*
 * Review Data Model - Property Review Information Management
 * 
 * This class represents a review/rating for a property in the Airbnb system.
 * It contains all the essential information about a review including
 * the reviewer details, rating, review text, dates, and property information.
 * 
 * This is a data transfer object (DTO) used for:
 * - Storing review information in memory
 * - Transferring review data between UI components and data storage
 * - Displaying review details in tables and forms
 * - Managing review history and statistics
 * - Calculating average ratings and review analytics
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

import java.time.LocalDate;

/**
 * Data model class for property reviews and ratings
 * 
 * This class encapsulates all the information related to a property review
 * in the Airbnb system. It provides getter and setter methods for accessing
 * and modifying review data, and includes helper methods for formatting
 * display information.
 */
public class ReviewData {
    // Core review identification
    private Integer reviewId;        // Unique identifier for the review
    private Integer listingId;       // ID of the property being reviewed
    
    // Reviewer information
    private String guestName;        // Name of the guest who wrote the review
    private Integer rating;          // Rating given (1-5 stars)
    private String reviewText;       // Written review text/comment
    private LocalDate reviewDate;    // Date when the review was written
    
    // Property context (for display purposes)
    private String propertyType;     // Type of property being reviewed
    private String location;         // Location of the property being reviewed

    /**
     * Constructor for creating a new ReviewData object
     * 
     * @param reviewId Unique identifier for the review
     * @param listingId ID of the property being reviewed
     * @param guestName Name of the guest who wrote the review
     * @param rating Rating given (1-5 stars)
     * @param reviewText Written review text/comment
     * @param reviewDate Date when the review was written
     * @param propertyType Type of property being reviewed
     * @param location Location of the property being reviewed
     */
    public ReviewData(Integer reviewId, Integer listingId, String guestName, Integer rating, 
                     String reviewText, LocalDate reviewDate, String propertyType, String location) {
        this.reviewId = reviewId;
        this.listingId = listingId;
        this.guestName = guestName;
        this.rating = rating;
        this.reviewText = reviewText;
        this.reviewDate = reviewDate;
        this.propertyType = propertyType;
        this.location = location;
    }

    // Getter methods for accessing review data
    public Integer getReviewId() { return reviewId; }
    public Integer getListingId() { return listingId; }
    public String getGuestName() { return guestName; }
    public Integer getRating() { return rating; }
    public String getReviewText() { return reviewText; }
    public LocalDate getReviewDate() { return reviewDate; }
    public String getPropertyType() { return propertyType; }
    public String getLocation() { return location; }

    // Setter methods for modifying review data
    public void setReviewId(Integer reviewId) { this.reviewId = reviewId; }
    public void setListingId(Integer listingId) { this.listingId = listingId; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public void setRating(Integer rating) { this.rating = rating; }
    public void setReviewText(String reviewText) { this.reviewText = reviewText; }
    public void setReviewDate(LocalDate reviewDate) { this.reviewDate = reviewDate; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }
    public void setLocation(String location) { this.location = location; }

    /**
     * Helper method to convert numeric rating to star display format
     * 
     * This method converts the numeric rating (1-5) into a visual star representation
     * using filled stars (★) for the rating and empty stars (☆) for the remainder.
     * 
     * @return String representation of the rating as stars (e.g., "★★★☆☆")
     */
    public String getRatingStars() {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i < rating) {
                stars.append("★"); // Filled star for rating
            } else {
                stars.append("☆"); // Empty star for remainder
            }
        }
        return stars.toString();
    }

    /**
     * Helper method to format the review date for display
     * 
     * This method converts the LocalDate to a string format suitable for display
     * in the user interface.
     * 
     * @return String representation of the review date
     */
    public String getFormattedDate() {
        return reviewDate.toString();
    }
}
