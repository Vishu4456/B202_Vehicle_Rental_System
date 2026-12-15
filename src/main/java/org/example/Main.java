package org.example;

import org.example.service.RentalService;
import org.example.util.FileManager;
import org.example.exception.RentalException;

import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    // Method for accepting user input
    private static String ask(String prompt) {
        System.out.print(prompt + ": ");
        return input.nextLine().trim();
    }

    // Main method
    public static void main(String[] args) {

        FileManager files = new FileManager(Path.of("data"));

        try {

            RentalService s = files.load();

            while (true) {

                System.out.println("\n========================================");
                System.out.println("    VEHICLE RENTAL MANAGEMENT SYSTEM");
                System.out.println("========================================");
                System.out.println("1. Add vehicle");
                System.out.println("2. List vehicles");
                System.out.println("3. Search vehicle by ID");
                System.out.println("4. Update vehicle");
                System.out.println("5. Delete vehicle");
                System.out.println("6. Register customer");
                System.out.println("7. List customers");
                System.out.println("8. Rent vehicle");
                System.out.println("9. Return vehicle");
                System.out.println("10. Rental history");
                System.out.println("11. Available vehicles");
                System.out.println("0. Exit");
                System.out.println("========================================");

                if (!input.hasNextLine()) {
                    return;
                }

                try {

                    switch (ask("Choice")) {

                        // Add a new vehicle
                        case "1" -> {

                            String type = ask("Type (Car/Bike/Van)");
                            String name = ask("Name");
                            double rate = Double.parseDouble(
                                    ask("Daily rate"));

                            System.out.println(
                                    s.addVehicle(type, name, rate));

                            files.save(s);

                            System.out.println(
                                    "Vehicle added successfully!");
                        }

                        // Display all vehicles
                        case "2" -> {

                            System.out.println("\n--- Vehicle List ---");

                            s.vehicles().forEach(v ->
                                    System.out.println(
                                            v + " | " +
                                                    (s.available(v.getId())
                                                            ? "Available"
                                                            : "Rented")
                                    )
                            );
                        }

                        // Search vehicle by ID
                        case "3" -> {

                            String vehicleId = ask("Vehicle ID");

                            System.out.println(s.find(vehicleId));
                        }

                        // Update vehicle information
                        case "4" -> {

                            String vehicleId = ask("Vehicle ID");
                            String newName = ask("New name");

                            double newRate = Double.parseDouble(
                                    ask("New daily rate"));

                            s.update(vehicleId, newName, newRate);

                            files.save(s);

                            System.out.println(
                                    "Vehicle updated successfully!");
                        }

                        // Delete a vehicle
                        case "5" -> {

                            String vehicleId = ask("Vehicle ID");

                            s.delete(vehicleId);

                            files.save(s);

                            System.out.println(
                                    "Vehicle deleted successfully!");
                        }

                        // Register a new customer
                        case "6" -> {

                            String customerName = ask("Customer name");

                            System.out.println(
                                    s.register(customerName));

                            files.save(s);

                            System.out.println(
                                    "Customer registered successfully!");
                        }

                        // Display all registered customers
                        case "7" -> {

                            System.out.println("\n--- Customer List ---");

                            s.customers().forEach(System.out::println);
                        }

                        // Rent a vehicle
                        case "8" -> {

                            String vehicleId = ask("Vehicle ID");
                            String customerId = ask("Customer ID");

                            int days = Integer.parseInt(
                                    ask("Rental days"));

                            System.out.println(
                                    s.rent(vehicleId, customerId, days));

                            files.save(s);

                            System.out.println(
                                    "Vehicle rented successfully!");
                        }

                        // Return a rented vehicle
                        case "9" -> {

                            String rentalId = ask("Rental ID");

                            s.returnVehicle(rentalId);

                            files.save(s);

                            System.out.println(
                                    "Vehicle returned successfully!");
                        }

                        // Display rental transaction history
                        case "10" -> {

                            System.out.println(
                                    "\n--- Rental Transaction History ---");

                            s.rentals().forEach(System.out::println);
                        }

                        // Display available vehicles
                        case "11" -> {

                            System.out.println(
                                    "\n--- Available Vehicles ---");

                            s.vehicles()
                                    .stream()
                                    .filter(v -> s.available(v.getId()))
                                    .forEach(System.out::println);
                        }

                        // Exit the application
                        case "0" -> {

                            System.out.println("\n========================================");
                            System.out.println("Thank you for using the Rental System!");
                            System.out.println("Goodbye!");
                            System.out.println("========================================");

                            return;
                        }

                        // Handle invalid menu selection
                        default -> {

                            System.out.println(
                                    "Invalid option! Please try again.");
                        }
                    }

                } catch (IllegalArgumentException | RentalException e) {

                    System.out.println("Error: " + e.getMessage());
                }
            }

        } catch (IOException | RuntimeException e) {

            System.err.println(
                    "Application stopped: " + e.getMessage());
        }
    }
}