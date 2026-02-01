package model;

public class LuxuryCar extends Car {

    private double luxuryTax;

    public LuxuryCar(int id, String brand, String model, double basePrice, boolean isAvailable, double luxuryTax) {
        super(id, brand, model, basePrice, isAvailable);
        this.luxuryTax = luxuryTax;
    }

    @Override
    public double calculatePrice(int days) {

        return (getBasePrice() * days) * luxuryTax;
    }

    @Override
    public String getDetails() {
        return "Luxury Class: " + getName() + " (Includes " + luxuryTax + "x Tax)";
    }


    public double getLuxuryTax() { return luxuryTax; }
}