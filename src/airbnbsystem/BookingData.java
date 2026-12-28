/*
 * Booking Data Model - Reservation Information Management
 * 
 * This class represents a booking/reservation in the Airbnb system.
 * It contains all the essential information about a booking including
 * the property being booked, dates, guest count, and total cost.
 * 
 * This is an immutable data transfer object (DTO) used for:
 * - Storing booking information in memory
 * - Transferring booking data between UI components and data storage
 * - Displaying booking details in tables and forms
 * - Managing booking history and receipts
 * - Calculating booking costs and durations
 * 
 * Note: This class uses final fields to ensure data immutability,
 * which is important for maintaining data integrity in booking records.
 * 
 * @author Blessing Shabangu
 */
package airbnbsystem;

/**
 * Immutable data model class for booking/reservation records
 * 
 * This class encapsulates all the information related to a booking
 * in the Airbnb system. It provides getter methods for accessing
 * booking data and is used throughout the application for managing
 * reservation information.
 * 
 * The class is designed as immutable to ensure booking data integrity
 * once a reservation is created.
 */
public class BookingData {
    // Immutable fields for booking data integrity
    private final Integer listingId;    // ID of the property being booked
    private final String checkInDate;   // Check-in date (formatted as string)
    private final String checkOutDate;  // Check-out date (formatted as string)
    private final Integer guests;       // Number of guests for this booking
    private final Double total;         // Total cost of the booking

    /**
     * Constructor for creating a new BookingData object
     * 
     * @param listingId ID of the property being booked
     * @param checkInDate Check-in date (formatted as string)
     * @param checkOutDate Check-out date (formatted as string)
     * @param guests Number of guests for this booking
     * @param total Total cost of the booking
     */
    public BookingData(Integer listingId, String checkInDate, String checkOutDate, Integer guests, Double total) {
        this.listingId = listingId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.guests = guests;
        this.total = total;
    }

    // Getter methods for accessing booking data
    // Note: No setter methods provided to maintain immutability
    public Integer getListingId() { return listingId; }
    public String getCheckInDate() { return checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }
    public Integer getGuests() { return guests; }
    public Double getTotal() { return total; }
}
