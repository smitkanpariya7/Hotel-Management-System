package com.project.hotelmanagementadmin;

public class RoomModel {
    private String id;
    private String roomType;
    private String roomStatus;
    private long roomNumber;
    private double roomPrice; // New field

    // No-arg constructor required for Firestore
    public RoomModel() {}

    public RoomModel(String id, String roomType, String roomStatus, long roomNumber, double roomPrice) {
        this.id = id;
        this.roomType = roomType;
        this.roomStatus = roomStatus;
        this.roomNumber = roomNumber;
        this.roomPrice = roomPrice;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public String getRoomStatus() { return roomStatus; }
    public void setRoomStatus(String roomStatus) { this.roomStatus = roomStatus; }

    public long getRoomNumber() { return roomNumber; }
    public void setRoomNumber(long roomNumber) { this.roomNumber = roomNumber; }

    public double getRoomPrice() { return roomPrice; }
    public void setRoomPrice(double roomPrice) { this.roomPrice = roomPrice; }
}
