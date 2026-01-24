import model.*;
import repository.*;
import service.*;
import exception.*;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        CarRepository carRepo = new CarRepository();
        CustomerRepository custRepo = new CustomerRepository();
        RentalRepository rentalRepo = new RentalRepository();

        CarService carService = new CarService(carRepo);
        RentalService rentalService = new RentalService(carRepo, custRepo, rentalRepo);

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== WELCOME TO SPEEDWAGON FOUNDATION RENTAL ===");

        while (true) {

            System.out.println("\nSelect action:");
            System.out.println("1. Show all cars (and their status)");
            System.out.println("2. Register a new client");
            System.out.println("3. Reny a car");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":

                        List<Car> cars = carService.getAllCars();
                        System.out.println("\n--- List of cars ---");
                        for (Car car : cars) {
                            String status = car.isAvailable() ? "[AVAILABLE]" : "[BUSY]";

                            System.out.println(car.getId() + ". " + car.getEntityDetails() + " " + status + " | Price: $" + car.getBasePricePerDay());
                        }
                        break;

                    case "2":

                        System.out.println("\n--- Client registration ---");
                        System.out.print("Input name: ");
                        String name = scanner.nextLine();
                        System.out.print("Input email: ");
                        String email = scanner.nextLine();
                        System.out.print("Input phone number: ");
                        String phone = scanner.nextLine();

                        Customer newCustomer = new Customer(0, name, email, phone);
                        custRepo.create(newCustomer);
                        System.out.println("Success! Client " + name + " added to the database2.");
                        break;

                    case "3":

                        System.out.println("\n--- Rent registration ---");

                        System.out.print("Enter client ID: ");
                        int custId = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter car ID: ");
                        int carId = Integer.parseInt(scanner.nextLine());

                        System.out.print("How many days?: ");
                        int days = Integer.parseInt(scanner.nextLine());


                        rentalService.rentCar(custId, carId, days);
                        break;

                    case "0":
                        System.out.println("Arrivederci!");
                        return;

                    default:
                        System.out.println("Invalid command. Try again");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Enter a number!");
            } catch (ResourceNotFoundException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Validation error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}