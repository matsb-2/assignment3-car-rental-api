package service;

import model.Car;
import model.Customer;
import model.Rental;
import repository.CrudRepository;
import exception.InvalidInputException;

public class RentalService {
    private final CrudRepository<Rental> rentalRepository;
    private final CarService carService;       // Используем сервис, чтобы менять статус машины
    private final CustomerService customerService;

    public RentalService(CrudRepository<Rental> rentalRepo, CarService carService, CustomerService custService) {
        this.rentalRepository = rentalRepo;
        this.carService = carService;
        this.customerService = custService;
    }

    public void rentCar(int carId, int customerId, int days) {
        // 1. Получаем объекты
        Car car = carService.getCarById(carId);
        Customer customer = customerService.getCustomerById(customerId);

        // 2. Валидация (Бизнес-логика)
        if (!car.isAvailable()) {
            throw new InvalidInputException("Car is already rented!");
        }
        if (days <= 0) {
            throw new InvalidInputException("Rental days must be positive.");
        }

        // 3. Создаем аренду (Composition)
        Rental rental = new Rental(0, car, customer, days);

        // 4. Сохраняем в БД
        rentalRepository.create(rental);

        // 5. Обновляем статус машины (она теперь занята)
        // (Для этого в CarRepository нужен метод update, или просто пересохраним статус)
        // В рамках Milestone 2 можно просто вывести лог, или добавить метод updateStatus в CarRepo.
        car.setAvailable(false);
        // carService.updateCar(car); // Если реализуешь update

        System.out.println("✅ SUCCESS: " + customer.getName() + " rented " + car.getName() + " for $" + rental.getTotalPrice());
    }
}