package com.example.facilitybooking.models;

/**
 * Model class representing a Booking Request.
 * This links the User, the Facility, and the specific booking details.
 */
public class BookingRequest {
    private String id;
    private String userName;
    private String facilityName;
    private String bookingTime;
    private String status;

    public BookingRequest(String id, String userName, String facilityName, String bookingTime, String status) {
        this.id = id;
        this.userName = userName;
        this.facilityName = facilityName;
        this.bookingTime = bookingTime;
        this.status = status;
    }

    // Getters
    public String getId() { return id; }
    public String getUserName() { return userName; }
    public String getFacilityName() { return facilityName; }
    public String getBookingTime() { return bookingTime; }
    public String getStatus() { return status; }
}