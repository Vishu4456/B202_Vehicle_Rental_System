# Vehicle Rental Management System

## Overview

The Vehicle Rental Management System is a Java-based console application developed for the B202 Advanced Programming module. It automates vehicle management, customer registration, rental transactions and return operations while demonstrating object-oriented programming principles.

## Features

- Add, view, search, update and delete vehicles.
- Register and view customers.
- Rent and return vehicles.
- Automatically calculate rental costs.
- Check vehicle availability.
- View rental transaction history.
- Store records using CSV files.
- Handle invalid inputs and exceptions.

## Technologies Used

- Java 17
- IntelliJ IDEA
- Maven
- JUnit
- CSV File Storage
- Git and GitHub

## Object-Oriented Programming

- **Encapsulation:** Private attributes and controlled data access.
- **Inheritance:** Car, Bike and Van extend the Vehicle class.
- **Abstraction:** Abstract Vehicle class and RentalOperations interface.
- **Polymorphism:** Overridden methods for vehicle-specific rental cost calculations.

## Project Structure

```text
B202_Vehicle_Rental_System/
├── src/
│   ├── main/java/org/example/
│   │   ├── model/
│   │   ├── service/
│   │   ├── exception/
│   │   ├── util/
│   │   └── Main.java
│   └── test/java/org/example/
│       └── RentalServiceTest.java
├── data/
│   ├── vehicles.csv
│   ├── customers.csv
│   └── rentals.csv
├── pom.xml
├── .gitignore
└── README.md
```

## Installation and Execution

1. Clone the repository:

   ```bash
   git clone https://github.com/Vishu4456/B202_Vehicle_Rental_System.git
   ```

2. Open the project in IntelliJ IDEA.
3. Configure JDK 17 and load Maven dependencies.
4. Run the `Main.java` file.
5. Select the required operation from the console menu.

## Automated Testing

JUnit tests are included to evaluate rental calculations, transaction processing, invalid operations and data persistence.

Run the tests using:

```bash
mvn clean test
```

Alternatively, execute `RentalServiceTest.java` directly in IntelliJ IDEA.

## Future Improvements

- Graphical user interface.
- Database integration.
- User authentication.
- Advanced booking and reporting functionality.

## Author

- **GitHub:** Vishu4456
- **Module:** B202 Advanced Programming
- **Institution:** Gisma University of Applied Sciences
- **Year:** 2026
