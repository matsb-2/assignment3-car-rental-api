package model;


public interface Rentable {


    double calculatePrice(int days);


    default void printRentalTerms() {
        System.out.println("TERMS: Return the car with a full tank. Late fee: $50/day.");
    }


    static boolean isLongTerm(int days) {
        return days > 30;
    }
}