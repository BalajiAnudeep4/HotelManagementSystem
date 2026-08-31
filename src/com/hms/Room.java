package com.hms;

public class Room {

    private int roomNumber;
    private String roomType;
    private double price;
    private boolean booked;
    private Guest guest;

    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.booked = false;
        this.guest = null;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    @Override
    public String toString() {

        if (guest == null) {
            return "Room Number: " + roomNumber
                    + ", Type: " + roomType
                    + ", Price: " + price
                    + ", Status: Available";
        }

        return "Room Number: " + roomNumber
                + ", Type: " + roomType
                + ", Price: " + price
                + ", Status: Booked"
                + ", Guest: " + guest.getName()
                + ", Guest ID: " + guest.getGuestId();
    }
}