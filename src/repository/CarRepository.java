
package repository;

import data.DatabaseConnection;
import model.Car;
import model.EconomyCar;
import model.LuxuryCar;
import exception.DatabaseOperationException;
import exception.ResourceNotFoundException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarRepository {


    public void create(Car car) {
        String sql = "INSERT INTO cars (brand, model, car_type, price_per_day, is_available) VALUES (?, ?, ?, ?, ?)";
        

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, car.getName().split(" ")[0]);
            stmt.setString(2, car.getName().split(" ")[1]);
            

            String type = (car instanceof LuxuryCar) ? "Luxury" : "Economy";
            stmt.setString(3, type);
            
            stmt.setDouble(4, car.getBasePricePerDay());
            stmt.setBoolean(5, car.isAvailable());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating car", e);
        }
    }


    public List<Car> getAll() {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                cars.add(mapRowToCar(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching cars", e);
        }
        return cars;
    }


    public Car getById(int id) throws ResourceNotFoundException {
        String sql = "SELECT * FROM cars WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToCar(rs);
                } else {
                    throw new ResourceNotFoundException("Car with ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error finding car", e);
        }
    }
    

    public void updateAvailability(int id, boolean isAvailable) {
        String sql = "UPDATE cars SET is_available = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, isAvailable);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error updating car", e);
        }
    }


    private Car mapRowToCar(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String brand = rs.getString("brand");
        String model = rs.getString("model");
        String type = rs.getString("car_type");
        double price = rs.getDouble("price_per_day");
        boolean available = rs.getBoolean("is_available");


        if ("Luxury".equalsIgnoreCase(type)) {
            return new LuxuryCar(id, brand, model, price, available);
        } else {
            return new EconomyCar(id, brand, model, price, available);
        }
    }
}