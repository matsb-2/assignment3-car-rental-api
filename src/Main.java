import model.*;
import repository.*;
import service.*;
import utils.*;
import exception.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    // Сканер делаем статическим, чтобы использовать везде
    private static final Scanner scanner = new Scanner(System.in);

    // Объявляем сервисы
    private static CarService carService;
    private static CustomerService customerService;
    private static RentalService rentalService;

    public static void main(String[] args) {
        initializeServices();

        System.out.println("Welcome to Car Rental Management System");

        while (true) {
            printMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                handleMenuChoice(choice);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            System.out.println("------------------------------------------");
        }
    }

    private static void initializeServices() {
        // DIP: Внедряем зависимости
        CrudRepository<Car> carRepo = new CarRepository();
        CrudRepository<Customer> custRepo = new CustomerRepository();
        CrudRepository<Rental> rentalRepo = new RentalRepository();

        carService = new CarService(carRepo);
        customerService = new CustomerService(custRepo);
        rentalService = new RentalService(rentalRepo, carService, customerService);
    }

    private static void printMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. 🚗 Show All Cars (Sort options)");
        System.out.println("2. ➕ Register New Car");
        System.out.println("3. 👥 Show All Customers");
        System.out.println("4. 👤 Register New Customer");
        System.out.println("5. 🔑 Rent a Car");
        System.out.println("6. 🛠  Admin: Inspect Class (Reflection)");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void handleMenuChoice(int choice) {
        switch (choice) {
            case 1 -> showCarsMenu();
            case 2 -> registerCarMenu();
            case 3 -> showAllCustomers();
            case 4 -> registerCustomerMenu();
            case 5 -> rentCarMenu();
            case 6 -> reflectionDemo();
            case 0 -> {
                System.out.println("Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("❌ Unknown option.");
        }
    }

    // --- 1. Просмотр машин (с Лямбдами) ---
    private static void showCarsMenu() {
        List<Car> cars = carService.getAllCars();
        if (cars.isEmpty()) {
            System.out.println("No cars found.");
            return;
        }

        System.out.println("Sort by: 1. ID (Default) | 2. Price (Low->High) | 3. Price (High->Low)");
        String sortChoice = scanner.nextLine();

        if (sortChoice.equals("2")) {
            SortingUtils.sortCarsByPriceAsc(cars); // ЛЯМБДА
        } else if (sortChoice.equals("3")) {
            SortingUtils.sortCarsByPriceDesc(cars); // ЛЯМБДА
        }

        System.out.println("\n--- Available Cars ---");
        for (Car c : cars) {
            String status = c.isAvailable() ? "[Available]" : "[Rented]";
            System.out.printf("%s ID: %d | %s | $%.2f/day\n", status, c.getId(), c.getName(), c.getBasePrice());
        }
    }

    // --- 2. Регистрация машины (Полиморфизм) ---
    private static void registerCarMenu() {
        System.out.println("Choose Type: 1. Economy | 2. Luxury");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.print("Brand: ");
        String brand = scanner.nextLine();
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Base Price per day: ");
        double price = Double.parseDouble(scanner.nextLine());

        Car newCar;
        if (type == 2) {
            System.out.print("Enter Luxury Tax Multiplier (e.g. 1.5): ");
            double tax = Double.parseDouble(scanner.nextLine());
            newCar = new LuxuryCar(0, brand, model, price, true, tax);
        } else {
            newCar = new EconomyCar(0, brand, model, price, true);
        }

        carService.registerCar(newCar); // Валидация внутри сервиса
    }

    // --- 3. Просмотр клиентов ---
    private static void showAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        System.out.println("\n--- Customers ---");
        for (Customer c : customers) {
            System.out.println("ID: " + c.getId() + " | " + c.getName() + " (" + c.getEmail() + ")");
        }
    }

    // --- 4. Регистрация клиента ---
    private static void registerCustomerMenu() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: "); // ✅ Спрашиваем телефон
        String phone = scanner.nextLine();

        // Создаем клиента с телефоном
        Customer customer = new Customer(0, name, email, phone);
        customerService.registerCustomer(customer);
    }

    // --- 5. Аренда (Composition & Validation) ---
    private static void rentCarMenu() {
        System.out.print("Enter Customer ID: ");
        int custId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Car ID: ");
        int carId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Rental Days: ");
        int days = Integer.parseInt(scanner.nextLine());

        // Демонстрация Static метода из Interface
        if (Rentable.isLongTerm(days)) {
            System.out.println("ℹ️ Note: This is a long-term rental.");
        }

        try {
            rentalService.rentCar(carId, custId, days);
        } catch (InvalidInputException | ResourceNotFoundException e) {
            System.out.println("❌ Rental Failed: " + e.getMessage());
        }
    }

    // --- 6. Reflection Demo ---
    private static void reflectionDemo() {
        System.out.println("Inspecting 'LuxuryCar' class via Reflection...");
        Car dummy = new LuxuryCar(0, "Test", "Car", 100, true, 2.0);
        ReflectionUtils.inspectClass(dummy);
    }
}