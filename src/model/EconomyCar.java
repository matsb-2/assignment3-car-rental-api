package model;

public class EconomyCar extends Car {
    public EconomyCar(int id, String brand, String model, double price, boolean isAvailable) {
        super(id, brand, model, price, isAvailable);
    }


    @Override
    public double calculatePrice(int days) {
        return basePricePerDay * days;
    }

    @Override
    public String getEntityDetails() {
        return "Economy Car: " + getName() + " (Fuel efficient)";
    }

    @Override
    public String getTableName() { return "cars"; }
}