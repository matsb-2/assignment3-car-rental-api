package repository;

import data.DatabaseConnection;
import model.Rental;
import exception.DatabaseOperationException;
import java.sql.*;

public class RentalRepository {
    public void create(Rental rental) {
        String sql = "INSERT INTO rentals (customer_id, car_id, days_rented, total_price) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             

            stmt.setInt(1, rental.getCustomer().getId());
            stmt.setInt(2, rental.getCar().getId());
            stmt.setInt(3, rental.getDaysRented());
            stmt.setDouble(4, rental.getTotalPrice());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating rental record", e);
        }
    }
}