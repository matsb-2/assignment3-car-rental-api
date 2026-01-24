
package service;

import model.*;
import repository.*;
import exception.*;

public class RentalService {
    private CarRepository carRepository;
    private CustomerRepository customerRepository;
    private RentalRepository rentalRepository;


    public RentalService(CarRepository carRepo, CustomerRepository custRepo, RentalRepository rentRepo) {
        this.carRepository = carRepo;
        this.customerRepository = custRepo;
        this.rentalRepository = rentRepo;
    }


    public void rentCar(int customerId, int carId, int days) throws Exception {

        if (days <= 0) {
            throw new InvalidInputException("Rental days must be positive.");
        }


        Customer customer = customerRepository.getById(customerId);
        Car car = carRepository.getById(carId);


        if (!car.isAvailable()) {
            throw new InvalidInputException("Car " + car.getName() + " is already rented!");
        }


        Rental rental = new Rental(0, customer, car, days); 


        rentalRepository.create(rental);
        

        carRepository.updateAvailability(carId, false);

        System.out.println("Service: Rental processed. Total Price: $" + rental.getTotalPrice());
    }
}