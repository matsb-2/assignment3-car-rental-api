package model;

public abstract class Car extends BaseEntity implements Rentable, Validatable {
    protected double basePricePerDay;
    protected boolean isAvailable;

    public Car(int id, String brand, String model, double basePricePerDay, boolean isAvailable) {
        super(id, brand + " " + model);
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = isAvailable;
    }


    public double getBasePricePerDay() { return basePricePerDay; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    

    @Override
    public boolean validate() {
        return basePricePerDay > 0 && getName() != null && !getName().isEmpty();
    }
}