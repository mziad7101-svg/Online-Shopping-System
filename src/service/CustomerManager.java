package service;

import model.Customer;

import java.util.LinkedHashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Optional;

public class CustomerManager {
    private LinkedHashMap<Integer, Customer> customers = new LinkedHashMap<>();
    private HashSet<String> emails = new HashSet<>();

    public void addCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        if (customers.containsKey(customer.getId())) {
            throw new IllegalArgumentException("Customer ID cannot be duplicated");

        }
        if (emails.contains(customer.getEmail())) {
            throw new IllegalArgumentException("Customer Email cannot be duplicated");
        }
        emails.add(customer.getEmail());
        customers.put(customer.getId(), customer);
    }

    public Optional<Customer> findCustomerByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        email = email.trim().toLowerCase(Locale.ROOT);
        for (Customer customer : customers.values()) {
            if (customer.getEmail().equals(email)) {
                return Optional.of(customer);
            }
        }
        return Optional.empty();

    }
}