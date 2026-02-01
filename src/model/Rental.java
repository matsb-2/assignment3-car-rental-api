package model;

public class Rental extends BaseEntity {
    // Composition: Аренда содержит ссылки на Машину и Клиента
    private Car car;
    private Customer customer;

    private int rentalDays; // Количество дней аренды
    private double totalPrice;

    public Rental(int id, Car car, Customer customer, int rentalDays) {
        super(id, "Rental Transaction");
        this.car = car;
        this.customer = customer;
        this.rentalDays = rentalDays;

        // Полиморфизм в действии:
        // Если car - это LuxuryCar, посчитается с налогом.
        // Если car - это EconomyCar, посчитается стандартно.
        this.totalPrice = car.calculatePrice(rentalDays);
    }

    // --- Реализация абстрактных методов BaseEntity ---

    @Override
    public String getDetails() {
        return String.format("Rental: %s rented %s for %d days. Total: $%.2f",
                customer.getName(), car.getName(), rentalDays, totalPrice);
    }

    @Override
    public String getEntityType() {
        return "Transaction";
    }

    // --- Getters ---

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }


    public int getRentalDays() {
        return rentalDays;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}