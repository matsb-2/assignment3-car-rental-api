package utils;

import model.Car;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class SortingUtils {


    public static void sortCarsByPriceAsc(List<Car> cars) {

        Collections.sort(cars, (c1, c2) -> Double.compare(c1.getBasePrice(), c2.getBasePrice()));
        System.out.println("Sorted by Price (Low -> High).");
    }


    public static void sortCarsByPriceDesc(List<Car> cars) {

        cars.sort(Comparator.comparingDouble(Car::getBasePrice).reversed());
        System.out.println("Sorted by Price (High -> Low).");
    }
}