package repository;

import data.DatabaseConnection;
import model.Customer;
import exception.DatabaseOperationException;
import exception.ResourceNotFoundException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {

    public void create(Customer customer) {
        String sql = "INSERT INTO customers (name, email, phone) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getEmail());
            stmt.setString(3, customer.getPhone());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error adding customer", e);
        }
    }

    public Customer getById(int id) throws ResourceNotFoundException {
        String sql = "SELECT * FROM customers WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Customer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
            } else {
                throw new ResourceNotFoundException("Customer not found");
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching customer", e);
        }
    }
}