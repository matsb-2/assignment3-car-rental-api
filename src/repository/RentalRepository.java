package repository;

import model.Rental;
import model.Car;
import model.Customer;
import exception.DatabaseOperationException;
import data.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalRepository implements CrudRepository<Rental> {
    // Нам нужны репозитории машин и клиентов, чтобы восстанавливать полные объекты
    private final CrudRepository<Car> carRepository = new CarRepository();
    private final CrudRepository<Customer> customerRepository = new CustomerRepository();

    @Override
    public void create(Rental rental) {
        // Сохраняем ID машины и клиента, а не сами объекты
        String sql = "INSERT INTO rentals (car_id, customer_id, rental_days, total_price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, rental.getCar().getId());
            stmt.setInt(2, rental.getCustomer().getId());
            stmt.setInt(3, rental.getRentalDays());
            stmt.setDouble(4, rental.getTotalPrice());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating rental", e);
        }
    }

    @Override
    public List<Rental> findAll() {
        List<Rental> list = new ArrayList<>();
        String sql = "SELECT * FROM rentals";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Восстанавливаем связи (Composition)
                int carId = rs.getInt("car_id");
                int custId = rs.getInt("customer_id");

                Car car = carRepository.findById(carId);
                Customer cust = customerRepository.findById(custId);

                if (car != null && cust != null) {
                    Rental r = new Rental(rs.getInt("id"), car, cust, rs.getInt("rental_days"));
                    list.add(r);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching rentals", e);
        }
        return list;
    }

    // findById и delete реализуются аналогично...
    @Override public Rental findById(int id) { return null; } // Для краткости опустим, если не нужно в Main
    @Override public boolean delete(int id) { return false; }
}