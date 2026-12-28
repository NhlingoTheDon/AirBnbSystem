/*
 * Booking View Model - Simplified Property Display Information
 * 
 * This class represents a simplified view of property information
 * specifically designed for booking-related displays. It contains
 * only the essential information needed for booking interfaces.
 * 
 * This is a lightweight data transfer object (DTO) used for:
 * - Displaying property information in booking forms
 * - Showing property details in booking confirmations
 * - Managing property selection during booking process
 * - Providing a simplified view of property data
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

/**
 * Simplified data model class for property booking views
 * 
 * This class provides a lightweight representation of property information
 * specifically tailored for booking-related user interfaces. It contains
 * only the essential property details needed for the booking process.
 */
public class BookingView {
    // Essential property information for booking displays
    private String propertyType;    // Type of property (e.g., Apartment, House, Villa, etc.)
    private String price;           // Price per night for the property
    private String location;        // Geographic location of the property

    /**
     * Constructor for creating a new BookingView object
     * 
     * @param propertyType Type of property (e.g., Apartment, House, Villa, etc.)
     * @param price Price per night for the property
     * @param location Geographic location of the property
     */
    public BookingView(String propertyType, String price, String location) {
        this.propertyType = propertyType;
        this.price = price;
        this.location = location;
    }

    // Getter methods for accessing property information
    public String getPropertyType() {
        return propertyType;
    }

    public String getPrice() {
        return price;
    }

    public String getLocation() {
        return location;
    }
}