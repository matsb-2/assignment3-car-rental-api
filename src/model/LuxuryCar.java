package model;

public class LuxuryCar extends Car {
    public LuxuryCar(int id, String brand, String model, double price, boolean isAvailable) {
        super(id, brand, model, price, isAvailable);
    }


    @Override
    public double calculatePrice(int days) {
        return (basePricePerDay * days) * 1.10; 
    }

    @Override
    public String getEntityDetails() {
        return "Luxury Car: " + getName() + " (Premium service included)";
    }
    
    @Override
    public String getTableName() { return "cars"; }
}