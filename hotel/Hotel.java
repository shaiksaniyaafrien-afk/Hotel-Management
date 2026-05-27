package hotel;

import java.util.Scanner;

public class Hotel {

    static Holder hotelHolder = new Holder();

    static Scanner sc = new Scanner(System.in);

    // ROOM FEATURES
    static void features(int type) {

        switch (type) {

            case 1:
                System.out.println(
                        "\nLuxury Double Room");
                System.out.println("AC Room");
                System.out.println("Free Breakfast");
                System.out.println("Charge = 4000");
                break;

            case 2:
                System.out.println(
                        "\nDeluxe Double Room");
                System.out.println("Non-AC");
                System.out.println("Charge = 3000");
                break;

            case 3:
                System.out.println(
                        "\nLuxury Single Room");
                System.out.println("AC Room");
                System.out.println("Charge = 2200");
                break;

            case 4:
                System.out.println(
                        "\nDeluxe Single Room");
                System.out.println("Non-AC");
                System.out.println("Charge = 1200");
                break;

            default:
                System.out.println("Invalid");
        }
    }

    // ROOM AVAILABILITY
    static void availability(int type) {

        int count = 0;

        switch (type) {

            case 1:

                for (DoubleRoom room :
                        hotelHolder.luxuryDoubleRoom) {

                    if (room == null) {
                        count++;
                    }
                }
                break;

            case 2:

                for (DoubleRoom room :
                        hotelHolder.deluxeDoubleRoom) {

                    if (room == null) {
                        count++;
                    }
                }
                break;

            case 3:

                for (SingleRoom room :
                        hotelHolder.luxurySingleRoom) {

                    if (room == null) {
                        count++;
                    }
                }
                break;

            case 4:

                for (SingleRoom room :
                        hotelHolder.deluxeSingleRoom) {

                    if (room == null) {
                        count++;
                    }
                }
                break;
        }

        System.out.println(
                "Available Rooms = " + count);
    }

    // SIMPLE BOOKING
    static void bookRoom(int type) {

        System.out.print("Enter customer name: ");

        String name = sc.next();

        System.out.print("Enter contact: ");

        String contact = sc.next();

        System.out.print("Enter gender: ");

        String gender = sc.next();

        switch (type) {

            case 3:

                hotelHolder.luxurySingleRoom[0] =
                        new SingleRoom(
                                name,
                                contact,
                                gender
                        );

                break;

            case 4:

                hotelHolder.deluxeSingleRoom[0] =
                        new SingleRoom(
                                name,
                                contact,
                                gender
                        );

                break;

            default:

                System.out.println(
                        "Demo booking added");
        }

        System.out.println("Room booked!");
    }

    // FOOD ORDER
    static void orderFood() {

        System.out.println("\nMENU");
        System.out.println("1. Sandwich - 50");
        System.out.println("2. Pasta - 60");
        System.out.println("3. Noodles - 70");
        System.out.println("4. Coke - 30");
    }
}