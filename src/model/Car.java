package model;

public abstract class Car extends BaseEntity implements Rentable{
    private double basePrice;
    private boolean isAvailable;

    public Car(int id, String brand, String model, double basePrice, boolean isAvailable) {
        super(id, brand + " " + model);
        this.basePrice = basePrice;
        this.isAvailable = isAvailable;
    }


    @Override
    public String getEntityType() {
        return "Vehicle";
    }


    public abstract double calculatePrice(int days);


    public double getBasePrice() { return basePrice; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}