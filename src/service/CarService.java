package service;

import model.Car;
import repository.CarRepository;
import exception.InvalidInputException;
import java.util.List;

public class CarService {
    private CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void registerCar(Car car) {

        if (!car.validate()) {
            throw new InvalidInputException("Car data is invalid (check price or name)");
        }
        

        carRepository.create(car);
        System.out.println("Service: Car '" + car.getName() + "' registered successfully.");
    }

    public List<Car> getAllCars() {
        return carRepository.getAll();
    }
}