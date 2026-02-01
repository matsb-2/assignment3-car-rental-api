package model;

public class EconomyCar extends Car {

    public EconomyCar(int id, String brand, String model, double basePrice, boolean isAvailable) {
        super(id, brand, model, basePrice, isAvailable);
    }

    @Override
    public double calculatePrice(int days) {

        return getBasePrice() * days;
    }

    @Override
    public String getDetails() {
        return "Economy Class: " + getName() + " (Standard Rate)";
    }
}