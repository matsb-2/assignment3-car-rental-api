package repository;

import model.Car;
import model.EconomyCar;
import model.LuxuryCar;
import exception.DatabaseOperationException;
import data.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarRepository implements CrudRepository<Car> {

    @Override
    public void create(Car car) {

        String sql = "INSERT INTO cars (brand, model, base_price, is_available, car_type, luxury_tax) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {


            String[] parts = car.getName().split(" ", 2);
            String brand = parts.length > 0 ? parts[0] : "Unknown";
            String model = parts.length > 1 ? parts[1] : "Model";

            stmt.setString(1, brand);
            stmt.setString(2, model);
            stmt.setDouble(3, car.getBasePrice());
            stmt.setBoolean(4, car.isAvailable());


            if (car instanceof LuxuryCar) {
                stmt.setString(5, "Luxury");
                stmt.setDouble(6, ((LuxuryCar) car).getLuxuryTax());
            } else {
                stmt.setString(5, "Economy");
                stmt.setDouble(6, 0.0);
            }

            stmt.executeUpdate();

        } catch (SQLException e) {

            throw new DatabaseOperationException("Error saving car: " + car.getName(), e);
        }
    }

    @Override
    public Car findById(int id) {
        String sql = "SELECT * FROM cars WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapRowToCar(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error finding car with ID: " + id, e);
        }
        return null;
    }

    @Override
    public List<Car> findAll() {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                cars.add(mapRowToCar(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching all cars", e);
        }
        return cars;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM cars WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            throw new DatabaseOperationException("Error deleting car ID: " + id, e);
        }
    }


    private Car mapRowToCar(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String brand = rs.getString("brand");
        String model = rs.getString("model");
        double price = rs.getDouble("base_price");
        boolean available = rs.getBoolean("is_available");
        String type = rs.getString("car_type");
        double tax = rs.getDouble("luxury_tax");

        if ("Luxury".equalsIgnoreCase(type)) {
            return new LuxuryCar(id, brand, model, price, available, tax);
        } else {
            return new EconomyCar(id, brand, model, price, available);
        }
    }
}