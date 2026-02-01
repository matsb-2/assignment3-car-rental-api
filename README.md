# 🚗 Speedwagon Car Rental System V.2

A comprehensive Console Application for managing a car rental business. This project has been refactored to strictly adhere to **SOLID principles**, utilizes **Advanced OOP concepts**, and features a **PostgreSQL** database with a custom "JoJo's Bizarre Adventure" dataset.

---

## A. SOLID Documentation

The project architecture strictly follows the 5 SOLID principles to ensure maintainability and scalability:

* **S - Single Responsibility Principle (SRP)**
    * **Applied in:** Separating the application into three distinct layers.
    * **Explanation:**
        * `CarRepository`: Handles **only** raw SQL queries and mapping `ResultSet` to Objects.
        * `CarService`: Handles **only** business logic (e.g., validation, checking availability). It knows nothing about SQL.
        * `Main` (Controller): Handles **only** user input/output and exception display.

* **O - Open/Closed Principle (OCP)**
    * **Applied in:** The `Car` hierarchy.
    * **Explanation:** The system is **open for extension** (we can add `Truck`, `Bike`, or `ElectricCar` by extending `Car`) but **closed for modification** (we do not need to rewrite `CarService` or `BaseEntity` to add new types).

* **L - Liskov Substitution Principle (LSP)**
    * **Applied in:** Subclass substitution.
    * **Explanation:** `LuxuryCar` and `EconomyCar` can be substituted wherever the parent `Car` type is expected (e.g., in `SortingUtils` or `CarRepository`). They override methods like `calculatePrice()` without breaking the expected behavior of the parent class.

* **I - Interface Segregation Principle (ISP)**
    * **Applied in:** Interface design.
    * **Explanation:** Instead of one massive "God Interface", we use focused ones:
        * `Rentable`: Specific to rental logic (pricing, terms).
        * `CrudRepository<T>`: Specific to data access operations.
    * Clients are not forced to implement methods they don't use.

* **D - Dependency Inversion Principle (DIP)**
    * **Applied in:** Service Layer dependencies.
    * **Explanation:** High-level modules (`CarService`) do not depend on low-level modules (`CarRepository`). Both depend on abstractions (`CrudRepository` interface). Dependencies are injected via the constructor in `Main.java` initialization.

---

## B. Advanced OOP Features

* **Generics** (`src/repository/CrudRepository.java`)
    * Used to create a universal data access interface `CrudRepository<T>`. This allows us to handle `Car`, `Customer`, and `Rental` entities using the same method signatures (`create`, `findById`, `findAll`).

* **Lambdas** (`src/utils/SortingUtils.java`)
    * Used for concise dynamic sorting.
    * Example: `cars.sort((c1, c2) -> Double.compare(c1.getBasePrice(), c2.getBasePrice()));`

* **Reflection API** (`src/utils/ReflectionUtils.java`)
    * Used to inspect object metadata at runtime. The utility prints out private fields and method names of any object passed to it, useful for debugging or admin panels.

* **Interface Default & Static Methods** (`src/model/Rentable.java`)
    * **Default Method:** `printRentalTerms()` provides standard rental rules without forcing implementation in every subclass.
    * **Static Method:** `isLongTerm(int days)` provides a utility helper directly on the interface namespace.

---

## C. OOP Documentation

### 1. Abstract Class & Subclasses
* **`BaseEntity` (Abstract):** Contains common fields (`id`, `name`) and abstract methods (`getDetails`) enforced on all entities.
* **`Car` (Abstract):** Extends `BaseEntity`. Defines the contract for all vehicles.
* **`LuxuryCar` / `EconomyCar`:** Concrete subclasses. `LuxuryCar` adds a `luxuryTax` field and overrides price calculation logic.

### 2. Composition Relationships
* **`Rental` Class:** Demonstrates composition ("Has-A" relationship).
    * A `Rental` **has a** `Car`.
    * A `Rental` **has a** `Customer`.
    * These objects are stored as fields within the Rental entity.

### 3. Polymorphism
* **Runtime Polymorphism:** The `calculatePrice(int days)` method is defined in `Car` but behaves differently depending on whether the object is an instance of `EconomyCar` (base rate) or `LuxuryCar` (base rate * tax). The `CarService` treats them all uniformly as `Car`.

### 4. UML Diagram

mermaid
classDiagram
    class BaseEntity {
        <<abstract>>
        -id: int
        -name: String
        +getDetails()*
    }
    class Car {
        <<abstract>>
        -basePrice: double
        +calculatePrice(days)*
    }
    class Customer {
        -email: String
        -phone: String
    }
    class Rental {
        -car: Car
        -customer: Customer
        -days: int
        -totalPrice: double
    }
    class Rentable {
        <<interface>>
        +calculatePrice(days)
        +printRentalTerms()
        +isLongTerm(days)$
    }
    
    BaseEntity <|-- Car
    BaseEntity <|-- Customer
    BaseEntity <|-- Rental
    Car <|-- EconomyCar
    Car <|-- LuxuryCar
    Car ..|> Rentable
    Rental o-- Car
    Rental o-- Customer

## D. Database Section

The project uses **PostgreSQL**.

### Schema & Constraints
1.  **`cars`**: Uses **Single Table Inheritance** strategy to store different car types.
    * `PK`: id
    * `Discriminator`: car_type ('Economy'/'Luxury')
    * `Constraints`: `base_price > 0`, `is_available` boolean.
2.  **`customers`**:
    * `PK`: id
    * `Constraints`: `email` must be UNIQUE.
3.  **`rentals`**:
    * `FK`: `car_id` references cars(`id`) `ON DELETE CASCADE`.
    * `FK`: `customer_id` references customers(`id`) `ON DELETE CASCADE`.

### Setup Script (JoJo Dataset)
Execute this SQL to create the schema and seed data with custom references:

```sql
DROP TABLE IF EXISTS rentals;
DROP TABLE IF EXISTS cars;
DROP TABLE IF EXISTS customers;

-- 1. Cars (STI Strategy)
CREATE TABLE cars (
    id SERIAL PRIMARY KEY,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    base_price DOUBLE PRECISION NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,
    car_type VARCHAR(20) DEFAULT 'Economy',
    luxury_tax DOUBLE PRECISION DEFAULT 0.0
);

-- 2. Customers
CREATE TABLE customers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20) NOT NULL
);

-- 3. Rentals
CREATE TABLE rentals (
    id SERIAL PRIMARY KEY,
    car_id INT REFERENCES cars(id) ON DELETE CASCADE,
    customer_id INT REFERENCES customers(id) ON DELETE CASCADE,
    rental_days INT NOT NULL,
    total_price DOUBLE PRECISION NOT NULL
);

-- Seed Data (JoJo References)
INSERT INTO customers (name, email, phone) VALUES 
('Jotaro Kujo', 'yare.yare@daze.jp', '+81 90 1234 5678'),
('Dio Brando', 'kono.dio.da@za.warudo', '+20 100 666 9999');

INSERT INTO cars (brand, model, base_price, is_available, car_type, luxury_tax) VALUES 
('Toyota', 'AE86 Trueno', 40.0, true, 'Economy', 0.0),
('Rolls-Royce', 'Phantom', 500.0, true, 'Luxury', 3.0);

## E. Architecture Explanation

The application follows a strict **Controller-Service-Repository** layered architecture, ensuring separation of concerns and adherence to the Single Responsibility Principle.

### Roles
1.  **Controller (`Main.java`)**: Acts as the entry point. It handles user interaction (Console UI), captures input, displays output, and manages the menu loop. It does **not** contain business logic.
2.  **Service Layer (`CarService`, `RentalService`)**: Acts as the bridge. It receives data from the controller, validates it (e.g., checking if a car is available, ensuring price is positive), and calls the Repository.
3.  **Repository Layer (`CarRepository`, `RentalRepository`)**: Acts as the data access layer. It opens JDBC connections, executes raw SQL queries, maps `ResultSet` rows to Java Objects, and handles database exceptions.

### Request/Response Flow Example
**Scenario: Registering a new Car**
1.  **Request**: User selects "Register Car" in `Main`. The Controller asks for brand, model, and price.
2.  **Processing**: `Main` creates a `Car` object and passes it to `CarService.registerCar()`.
3.  **Validation**: `CarService` checks `if (price <= 0)`. If invalid, it throws an exception. If valid, it calls `carRepository.create()`.
4.  **Persistence**: `CarRepository` executes `INSERT INTO cars...`.
5.  **Response**: The success message returns to the Service, then to the Controller, which prints "✅ Car registered successfully" to the user.

---

## F. Execution Instructions

### Prerequisites
* **Java**: JDK 17 or higher.
* **Database**: PostgreSQL (v14 or higher recommended).
* **Dependencies**: PostgreSQL JDBC Driver (must be included in the classpath).

### Step-by-Step Setup
1.  **Database Configuration**:
    * Open PostgreSQL (via pgAdmin or terminal).
    * Create a new database named `car_rental_db`.
    * Execute the SQL script provided in **Section D** (Schema & Constraints) to create tables and seed the "JoJo" dataset.

2.  **Project Configuration**:
    * Open the project in IntelliJ IDEA.
    * Navigate to `src/data/DatabaseConnection.java`.
    * Update the `URL`, `USER`, and `PASSWORD` fields to match your local PostgreSQL credentials:
        ```java
        private static final String URL = "jdbc:postgresql://localhost:5432/car_rental_db";
        private static final String USER = "your_postgres_username";
        private static final String PASSWORD = "your_postgres_password";
        ```

3.  **Running the Application**:
    * Right-click on `src/Main.java`.
    * Select **Run 'Main'**.
    * Use the console menu (enter numbers 0-6) to interact with the system.

---

## G. Screenshots

*(Note: Actual screenshots demonstrate the working application)*

**1. Successful CRUD (Registration & Rental)**
> [Place screenshot here showing: 1. Registering a customer, 2. Renting a car, 3. Success message]
> *Description: The system successfully links a Customer to a Car via a Rental transaction.*

**2. Validation Failures (Exception Handling)**
> [Place screenshot here showing: Trying to rent an unavailable car -> Error Message]
> *Description: The Service layer catches invalid operations and throws `InvalidInputException`, preventing data corruption.*

**3. Sorted Lists (Lambdas)**
> [Place screenshot here showing: "Show All Cars" -> Sorted by Price]
> *Description: Demonstration of Lambda expressions sorting the list High-to-Low.*

**4. Reflection Utility Output**
> [Place screenshot here showing: Option 6 output]
> *Description: The Reflection API inspecting the private fields of the `LuxuryCar` class at runtime.*

---

## H. Reflection

### What I Learned
This project was a deep dive into enterprise-level Java architecture. The most valuable lesson was understanding **Dependency Injection (DIP)**. Initially, my classes were tightly coupled (Service creating new Repository inside itself). Refactoring to pass dependencies via constructors made the logic much clearer and the application easier to test. I also learned the power of **Generics** to avoid writing duplicate CRUD code for every single entity.

### Challenges
1.  **Single Table Inheritance**: Mapping the `cars` table to two different Java classes (`LuxuryCar` vs `EconomyCar`) was tricky. I had to manually check the `car_type` string in the `ResultSet` inside the Repository to decide which constructor to call.
2.  **Foreign Keys & Cascading**: Ensuring that creating a Rental required valid existing IDs for Car and Customer. I had to ensure the order of operations in the database setup script was correct (creating parents before children).

### Value of SOLID Architecture
Strictly following SOLID made debugging significantly faster. When an SQL error occurred, I knew exactly where to look (Repository). When a validation logic failed, I looked in the Service. This separation of concerns (SRP) combined with Interface usage (ISP) means the application is robust, scalable, and ready for future features like a Web Interface without rewriting the core logic.