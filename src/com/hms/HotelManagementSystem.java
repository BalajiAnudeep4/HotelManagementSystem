package com.hms;

import java.util.Scanner;

public class HotelManagementSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        
        while (true) {
			System.out.println("*******************************************");
			System.out.println("*******************************************");
			System.out.println("*************** Welcome to ****************");
			System.out.println("********* Hotel Mangement System **********");
			System.out.println("***********  1. Add Guest      ************");
			System.out.println("***********  2. Add Room       ************");
			System.out.println("***********  3. View Guests    ************");
			System.out.println("***********  4. View Rooms     ************");
			System.out.println("***********  5. Assign Room    ************");
			System.out.println("***********  6. Check Room     ************");
			System.out.println("***********  7. Check Out      ************");
			System.out.println("***********  8. Exit           ************");
			System.out.println("*******************************************");
			System.out.println("*******************************************");
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {

                System.out.print("Enter Guest ID: ");
                int guestId = sc.nextInt();

                System.out.print("Enter Guest Name: ");
                String name = sc.next();

                System.out.print("Enter Phone Number: ");
                String phone = sc.next();

                Guest guest = new Guest(
                        guestId,
                        name,
                        phone
                );

                hotel.addGuest(guest);

                break;
            }

            case 2: {

                System.out.print("Enter Room Number: ");
                int roomNumber = sc.nextInt();

                System.out.print("Enter Room Type: ");
                String roomType = sc.next();

                System.out.print("Enter Room Price: ");
                double price = sc.nextDouble();

                Room room = new Room(
                        roomNumber,
                        roomType,
                        price
                );

                hotel.addRoom(room);

                break;
            }

            case 3: {

                hotel.viewGuests();

                break;
            }

            case 4: {

                hotel.viewRooms();

                break;
            }

            case 5: {

                System.out.print("Enter Guest ID: ");
                int assignGuestId = sc.nextInt();

                System.out.print("Enter Room Number: ");
                int assignRoomNumber = sc.nextInt();

                hotel.assignRoom(
                        assignGuestId,
                        assignRoomNumber
                );

                break;
            }

            case 6: {

                System.out.print("Enter Room Number: ");
                int checkRoomNumber = sc.nextInt();

                hotel.checkRoom(checkRoomNumber);

                break;
            }

            case 7: {

                System.out.print("Enter Room Number: ");
                int checkoutRoomNumber = sc.nextInt();

                System.out.print("Enter Number of Days: ");
                int days = sc.nextInt();

                hotel.checkOut(
                        checkoutRoomNumber,
                        days
                );

                break;
            }

            case 8: {

                System.out.println(
                        "Thank you for using Hotel Management System."
                );

                sc.close();
                return;
            }

            default: {

                System.out.println("Invalid choice.");

            }
            }
        }
    }
}