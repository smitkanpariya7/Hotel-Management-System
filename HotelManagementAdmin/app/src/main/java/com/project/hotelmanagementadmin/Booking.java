package com.project.hotelmanagementadmin;

public class Booking {
    private String guestName;
    private String checkInDate;
    private String checkOutDate;
    private int guests;  // Keep it as an integer to avoid further issues
    private String roomType;

    public Booking() {} // Required empty constructor for Firestore

    public Booking(String guestName, String checkInDate, String checkOutDate, int guests, String roomType) {
        this.guestName = guestName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.guests = guests;
        this.roomType = roomType;
    }

    public String getGuestName() { return guestName; }
    public String getCheckInDate() { return checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }
    public int getGuests() { return guests; }
    public String getRoomType() { return roomType; }
}
