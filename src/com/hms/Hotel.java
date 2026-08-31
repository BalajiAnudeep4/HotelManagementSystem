package com.hms;

import java.util.LinkedHashMap;

public class Hotel {

    private LinkedHashMap<Integer, Guest> guests;
    private LinkedHashMap<Integer, Room> rooms;

    public Hotel() {
        guests = new LinkedHashMap<>();
        rooms = new LinkedHashMap<>();
    }

    // Add Guest
    public void addGuest(Guest guest) {

        if (guests.containsKey(guest.getGuestId())) {
            System.out.println("Guest ID already exists.");
            return;
        }

        guests.put(guest.getGuestId(), guest);

        System.out.println("Guest added successfully.");
    }

    // Add Room
    public void addRoom(Room room) {

        if (rooms.containsKey(room.getRoomNumber())) {
            System.out.println("Room number already exists.");
            return;
        }

        rooms.put(room.getRoomNumber(), room);

        System.out.println("Room added successfully.");
    }

    // View Guests
    public void viewGuests() {

        System.out.println("\n----- GUEST DETAILS -----");

        if (guests.isEmpty()) {
            System.out.println("No guests available.");
            return;
        }

        for (Guest guest : guests.values()) {
            System.out.println(guest);
        }
    }

    // View Rooms
    public void viewRooms() {

        System.out.println("\n----- ROOM DETAILS -----");

        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
            return;
        }

        for (Room room : rooms.values()) {
            System.out.println(room);
        }
    }

    // Assign Room to Guest
    public void assignRoom(int guestId, int roomNumber) {

        Guest guest = guests.get(guestId);

        if (guest == null) {
            System.out.println("Guest not found.");
            return;
        }

        Room room = rooms.get(roomNumber);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (room.isBooked()) {
            System.out.println("Room is already occupied.");
            return;
        }

        room.setGuest(guest);
        room.setBooked(true);

        System.out.println("\nRoom assigned successfully.");
        System.out.println("Guest: " + guest.getName());
        System.out.println("Guest ID: " + guest.getGuestId());
        System.out.println("Room Number: " + room.getRoomNumber());
    }

    // Check Room
    public void checkRoom(int roomNumber) {

        Room room = rooms.get(roomNumber);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (room.isBooked()) {

            System.out.println("\nRoom is occupied.");
            System.out.println("Guest: "
                    + room.getGuest().getName());
            System.out.println("Guest ID: "
                    + room.getGuest().getGuestId());

        } else {

            System.out.println("Room is available.");
        }
    }

    // Check Out
    public void checkOut(int roomNumber, int days) {

        Room room = rooms.get(roomNumber);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.isBooked()) {
            System.out.println("Room is not occupied.");
            return;
        }

        if (days <= 0) {
            System.out.println("Invalid number of days.");
            return;
        }

        double bill = room.getPrice() * days;

        System.out.println("\n----- BILL -----");

        System.out.println("Guest: "
                + room.getGuest().getName());

        System.out.println("Guest ID: "
                + room.getGuest().getGuestId());

        System.out.println("Room Number: "
                + room.getRoomNumber());

        System.out.println("Room Type: "
                + room.getRoomType());

        System.out.println("Price Per Day: "
                + room.getPrice());

        System.out.println("Number of Days: "
                + days);

        System.out.println("Total Bill: "
                + bill);

        // Remove guest from room
        room.setGuest(null);

        // Make room available
        room.setBooked(false);

        System.out.println("\nCheck-out successful.");
        System.out.println("Room is now available.");
    }
}