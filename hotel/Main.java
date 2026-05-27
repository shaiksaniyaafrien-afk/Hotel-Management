package hotel;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // LOAD PREVIOUS DATA
        try {

            File file = new File("backup.txt");

            if (file.exists()) {

                FileInputStream fin =
                        new FileInputStream(file);

                ObjectInputStream ois =
                        new ObjectInputStream(fin);

                Hotel.hotelHolder =
                        (Holder) ois.readObject();

                ois.close();
                fin.close();

                System.out.println(
                        "Previous data loaded successfully.");
            }

        } catch (Exception e) {

            System.out.println(
                    "No previous data found.");
        }

        Scanner sc = new Scanner(System.in);

        int choice;
        int roomType;

        do {

            System.out.println(
                    "\n===== HOTEL MANAGEMENT SYSTEM =====");

            System.out.println(
                    "1. Display Room Features");

            System.out.println(
                    "2. Display Room Availability");

            System.out.println(
                    "3. Book Room");

            System.out.println(
                    "4. Order Food");

            System.out.println(
                    "5. Exit");

            System.out.print(
                    "Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println(
                            "\nChoose Room Type");

                    System.out.println(
                            "1. Luxury Double Room");

                    System.out.println(
                            "2. Deluxe Double Room");

                    System.out.println(
                            "3. Luxury Single Room");

                    System.out.println(
                            "4. Deluxe Single Room");

                    roomType = sc.nextInt();

                    Hotel.features(roomType);

                    break;

                case 2:

                    System.out.println(
                            "\nChoose Room Type");

                    System.out.println(
                            "1. Luxury Double Room");

                    System.out.println(
                            "2. Deluxe Double Room");

                    System.out.println(
                            "3. Luxury Single Room");

                    System.out.println(
                            "4. Deluxe Single Room");

                    roomType = sc.nextInt();

                    Hotel.availability(roomType);

                    break;

                case 3:

                    System.out.println(
                            "\nChoose Room Type");

                    System.out.println(
                            "1. Luxury Double Room");

                    System.out.println(
                            "2. Deluxe Double Room");

                    System.out.println(
                            "3. Luxury Single Room");

                    System.out.println(
                            "4. Deluxe Single Room");

                    roomType = sc.nextInt();

                    Hotel.bookRoom(roomType);

                    break;

                case 4:

                    Hotel.orderFood();

                    break;

                case 5:

                    Thread t =
                            new Thread(
                                    new Write(
                                            Hotel.hotelHolder
                                    )
                            );

                    t.start();

                    System.out.println(
                            "Data saved successfully.");

                    System.out.println(
                            "Thank You for using the system!");

                    break;

                default:

                    System.out.println(
                            "Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}

// compilation: javac hotel/*.java
//Run: java hotel.Main