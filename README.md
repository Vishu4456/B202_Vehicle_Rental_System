# Vehicle Rental Management System
Java 17 console application using Maven. Open pom.xml in IntelliJ and run org.example.Main. Run Maven test for JUnit tests.

Register a vehicle and customer, copy their generated IDs, rent a vehicle and copy the rental ID to return it. Rates use generic currency units: cars base rate, bikes 10% discount, vans 15% surcharge. Costs are fixed at booking. Rental days are planned days, not measured elapsed time.

CSV files are created in data/ relative to the working directory. Names cannot contain commas or newlines. Data is local and intended for a single user. Saving three files is not transactional; do not edit them manually. Vehicle deletion is blocked when rental history exists. No authentication or database is included.

Architecture: Main (UI), model (domain), service (business rules), util (persistence), exception (domain errors). Vehicle is abstract; subclasses override pricing. Customer and Rental are immutable records. Add your own design decisions, tests, screenshots and demonstration link before submission. Use fictional customer names.
