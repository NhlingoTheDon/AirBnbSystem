/*
 * Listing Data Model - Property Information Management
 * 
 * This class represents a property listing in the Airbnb system.
 * It contains all the essential information about a property including
 * identification, host details, property characteristics, pricing,
 * location, capacity, availability status, and image references.
 * 
 * This is a data transfer object (DTO) used for:
 * - Storing property information in memory
 * - Transferring data between UI components and data storage
 * - Displaying property details in tables and forms
 * - Managing property availability and booking status
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

/**
 * Data model class for property listings
 * 
 * This class encapsulates all the information related to a property listing
 * in the Airbnb system. It provides getter and setter methods for accessing
 * and modifying property data, and is used throughout the application for
 * managing property information.
 */
public class ListingData {
    // Core identification fields
    private Integer listingID;      // Unique identifier for the property listing
    private Integer hostID;         // ID of the host who owns/manages this property
    
    // Property characteristics
    private String propertyType;    // Type of property (e.g., Apartment, House, Villa, etc.)
    private String price;           // Price per night for the property
    private String location;        // Geographic location of the property
    private String guests;          // Maximum number of guests the property can accommodate
    
    // Status and media
    private String availability;    // Current availability status (Yes/No)
    private String imagePath;       // File path to the property's main image

    /**
     * Constructor for creating a new ListingData object
     * 
     * @param listingID Unique identifier for the property listing
     * @param hostID ID of the host who owns/manages this property
     * @param propertyType Type of property (e.g., Apartment, House, Villa, etc.)
     * @param price Price per night for the property
     * @param location Geographic location of the property
     * @param guests Maximum number of guests the property can accommodate
     * @param availability Current availability status (Yes/No)
     * @param imagePath File path to the property's main image
     */
    public ListingData(Integer listingID, Integer hostID, String propertyType, String price, String location, String guests, String availability, String imagePath) {
        this.listingID = listingID;
        this.hostID = hostID;
        this.propertyType = propertyType;
        this.price = price;
        this.location = location;
        this.guests = guests;
        this.availability = availability;
        this.imagePath = imagePath;
    }

    // Getter methods for accessing property data
    public Integer getListingID() { return listingID; }
    public Integer getHostID() { return hostID; }
    public String getPropertyType() { return propertyType; }
    public String getPrice() { return price; }
    public String getLocation() { return location; }
    public String getGuests() { return guests; }
    public String getAvailability() { return availability; }
    public String getImagePath() { return imagePath; }

    // Setter methods for modifying property data
    // Note: listingID is not included in setters as it should remain immutable after creation
    public void setHostID(Integer hostID) { this.hostID = hostID; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }
    public void setPrice(String price) { this.price = price; }
    public void setGuests(String guests) { this.guests = guests; }
    public void setAvailability(String availability) { this.availability = availability; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}