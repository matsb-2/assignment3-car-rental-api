package service;

import model.Car;
import repository.CrudRepository; // [DIP] Зависим от Интерфейса!
import exception.ResourceNotFoundException;
import java.util.List;

public class CarService {

    // Поле интерфейсного типа (Abstract dependency)
    private final CrudRepository<Car> carRepository;

    // [Dependency Injection]
    // Мы можем передать сюда CarRepository, или FakeCarRepository для тестов
    public CarService(CrudRepository<Car> carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(int id) {
        Car car = carRepository.findById(id);
        if (car == null) {
            // [Exception Handling] Сервис решает, что делать, если данные не найдены
            throw new ResourceNotFoundException("Car with ID " + id + " not found.");
        }
        return car;
    }

    public void registerCar(Car car) {
        // [Business Logic / Validation]
        if (car.getBasePrice() <= 0) {
            throw new IllegalArgumentException("Price must be positive!");
        }
        if (car.getName() == null || car.getName().isEmpty()) {
            throw new IllegalArgumentException("Car name cannot be empty!");
        }

        carRepository.create(car);
        System.out.println("✅ Car registered successfully: " + car.getDetails());
    }

    public void removeCar(int id) {
        // Проверяем существование перед удалением
        if (carRepository.findById(id) == null) {
            throw new ResourceNotFoundException("Cannot delete. Car ID " + id + " does not exist.");
        }
        carRepository.delete(id);
        System.out.println("✅ Car ID " + id + " deleted.");
    }
}