Speedwagon Foundation Car Rental API

A. Project Overview
This project is a REST-like Console Application for managing a Car Rental system. It demonstrates advanced Object-Oriented Programming (OOP) principles and integrates with a PostgreSQL database using JDBC.

Purpose: The application allows the "Speedwagon Foundation" managers to:

View the fleet of available cars (Economy vs Luxury).

Register new customers (with validation).

Process car rentals with automatic price calculation and status updates.

B. OOP Design Documentation
The project follows a strict multi-layer architecture: Controller (Main) -> Service -> Repository -> Database.

1. Inheritance & Abstract Classes

BaseEntity (Abstract): The parent class for all entities (Car, Customer, Rental). Contains common fields like id, name and enforces implementation of getEntityDetails().

Car (Abstract): Extends BaseEntity.

EconomyCar & LuxuryCar: Concrete subclasses. They inherit common properties but implement specific behaviors (e.g., pricing).

2. Polymorphism

Pricing Logic: The calculatePrice(int days) method behaves differently depending on the object type:

EconomyCar: Standard rate (price * days).

LuxuryCar: Applies a "Luxury Tax" (+10% markup) automatically.

Data Retrieval: The CarRepository reads raw data from SQL and dynamically instantiates the correct Java class (LuxuryCar or EconomyCar) based on the car_type column.

3. Interfaces

Validatable: Ensures all entities check their data integrity (e.g., price > 0, email contains '@') before saving to the DB.

Rentable: Defines the contract for rental price calculations.

4. Composition / Aggregation

The Rental class demonstrates composition. It does not store just IDs; it aggregates full Customer and Car objects:

Java
private Customer customer;
private Car car; 

Database Description
The project uses PostgreSQL.

Schema:

customers: Stores client info.

Constraints: email must be UNIQUE.

cars: Stores vehicle info and status.

Constraints: price_per_day > 0.

Discriminator: car_type column stores "Luxury" or "Economy".

rentals: Connects Cars and Customers.

Foreign Keys: Links to customers(id) and cars(id).

Sample SQL :

SQL
INSERT INTO customers (name, email, phone) VALUES
('Jotaro Kujo', 'yare.yare@ocean.jp', '+8190000000');

INSERT INTO cars (brand, model, car_type, price_per_day, is_available) VALUES
('Rolls-Royce', 'Phantom', 'Luxury', 500.00, true);
D. Controller & API Usage
The Main.java class acts as the Controller. It provides an interactive CLI (Command Line Interface).

Supported Operations:

READ: View all cars (displays ID, Model, Type, and Availability status).

CREATE: Register a new Customer.

UPDATE/TRANSACTION: Rent a Car. This creates a Rental record AND updates the Car's availability to false.

Example Workflow:


=== WELCOME TO SPEEDWAGON FOUNDATION RENTAL ===

Select action:
1. Show all cars (and their status)
2. Register a new client
3. Rent a car
0. Exit

E. Instructions to Compile and Run
   Prerequisites:

Java Development Kit (JDK) 8 or higher.

PostgreSQL installed and running.

PostgreSQL JDBC Driver (added to classpath).

Commands:

Compile:

Bash
javac -cp ".;postgresql-42.7.8.jar" src/*.java src/model/*.java src/repository/*.java src/service/*.java src/data/*.java src/exception/*.java -d out
Run:

Bash
java -cp "out;postgresql-42.7.8.jar" Main
(Note: Replace postgresql-42.7.8.jar with your actual driver path)

F. Screenshots


1. Main Menu & List Cars: Displays the polymorphic list of cars (Economy vs Luxury).

2. Customer Registration: Demonstrates input and saving to DB.

3. Successful Rental: Shows business logic validation and price calculation.

G. Reflection
What I Learned:

JDBC Complexity: I learned that manual JDBC requires careful handling of Connection and PreparedStatement to avoid memory leaks (using try-with-resources).

OOP in Practice: I realized how useful polymorphism is. The Service layer doesn't need to know if a car is Luxury or Economy; it just calls calculatePrice(), and Java handles the rest.

Layered Architecture: Separating Logic (Service) from Data Access (Repository) makes the code much cleaner and easier to debug than putting everything in Main.

Challenges:

Mapping SQL ResultSets back to specific Java subclasses was tricky but solved using a factory-like pattern in the Repository.

Handling Foreign Key constraints when testing the rental logic.