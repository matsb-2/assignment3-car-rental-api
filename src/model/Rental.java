package model;

public class Rental extends BaseEntity implements Validatable {

    private Customer customer;
    private Car car;
    
    private int daysRented;
    private double totalPrice;

    public Rental(int id, Customer customer, Car car, int daysRented) {
        super(id, "Rental #" + id);
        this.customer = customer;
        this.car = car;
        this.daysRented = daysRented;

        this.totalPrice = car.calculatePrice(daysRented);
    }


    public Customer getCustomer() { return customer; }
    public Car getCar() { return car; }
    public double getTotalPrice() { return totalPrice; }
    public int getDaysRented() { return daysRented; }

    @Override
    public String getEntityDetails() {
        return "Rental: " + customer.getName() + " rented " + car.getName() + 
               " for " + daysRented + " days. Total: " + totalPrice;
    }

    @Override
    public String getTableName() { return "rentals"; }

    @Override
    public boolean validate() {
        return customer != null && car != null && daysRented > 0;
    }
}