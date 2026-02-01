package service;

import model.Customer;
import repository.CrudRepository;
import exception.ResourceNotFoundException;
import java.util.List;

public class CustomerService {
    private final CrudRepository<Customer> customerRepository;

    public CustomerService(CrudRepository<Customer> customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void registerCustomer(Customer customer) {
        if (customer.getEmail() == null || !customer.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        customerRepository.create(customer);
        System.out.println("✅ Customer registered: " + customer.getName());
    }

    public Customer getCustomerById(int id) {
        Customer c = customerRepository.findById(id);
        if (c == null) throw new ResourceNotFoundException("Customer ID " + id + " not found.");
        return c;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}