package org.example.util;

import org.example.model.*;
import org.example.service.RentalService;

import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public class FileManager {

    private final Path directory;

    // Constructor
    public FileManager(Path directory) {
        this.directory = directory;
    }

    // Read records from CSV file
    private List<String> read(String name) throws IOException {

        Path path = directory.resolve(name);

        if (!Files.exists(path)) {
            return List.of();
        }

        return Files.readAllLines(path)
                .stream()
                .filter(line -> !line.isBlank())
                .toList();
    }

    // Validate CSV record structure
    private String[] parseRecord(
            String line,
            int expectedColumns,
            String fileName) throws IOException {

        String[] values = line.split(",", -1);

        if (values.length != expectedColumns) {

            throw new IOException(
                    "Invalid record in " + fileName
                            + ". Expected " + expectedColumns
                            + " columns but found "
                            + values.length
                            + ". Record: " + line
            );
        }

        return values;
    }

    // Load existing records
    public RentalService load() throws IOException {

        RentalService service = new RentalService();

        // Load vehicle records
        for (String line : read("vehicles.csv")) {

            String[] a = parseRecord(
                    line, 4, "vehicles.csv");

            service.restore(
                    RentalService.createVehicle(
                            a[0],
                            a[1],
                            a[2],
                            Double.parseDouble(a[3])
                    )
            );
        }

        // Load customer records
        for (String line : read("customers.csv")) {

            String[] a = parseRecord(
                    line, 2, "customers.csv");

            service.restore(
                    new Customer(
                            a[0],
                            a[1]
                    )
            );
        }

        // Load rental records
        for (String line : read("rentals.csv")) {

            String[] a = parseRecord(
                    line, 6, "rentals.csv");

            service.restore(
                    new Rental(
                            a[0],
                            a[1],
                            a[2],
                            Integer.parseInt(a[3]),
                            Double.parseDouble(a[4]),
                            Boolean.parseBoolean(a[5])
                    )
            );
        }

        return service;
    }

    // Save all records into CSV files
    public void save(RentalService s) throws IOException {

        Files.createDirectories(directory);

        // Save vehicle records
        Files.write(
                directory.resolve("vehicles.csv"),

                s.vehicles()
                        .stream()
                        .map(v -> String.join(
                                ",",
                                v.getType(),
                                v.getId(),
                                v.getName(),
                                Double.toString(v.getRate())
                        ))
                        .toList()
        );

        // Save customer records
        Files.write(
                directory.resolve("customers.csv"),

                s.customers()
                        .stream()
                        .map(c -> c.id() + "," + c.name())
                        .toList()
        );

        // Save rental records
        Files.write(
                directory.resolve("rentals.csv"),

                s.rentals()
                        .stream()
                        .map(r ->
                                r.id() + "," +
                                        r.vehicleId() + "," +
                                        r.customerId() + "," +
                                        r.days() + "," +
                                        r.cost() + "," +
                                        r.returned()
                        )
                        .toList()
        );
    }
}