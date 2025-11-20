package com.banking.repository;

import com.banking.model.Customer;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class CustomerRepository {
    private static final String DATA_FILE = "data/customers.dat";
    private Map<String, Customer> customers;
    
    public CustomerRepository() {
        this.customers = new HashMap<>();
        loadData();
    }
    
    public void save(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
        persistData();
    }
    
    public void update(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
        persistData();
    }
    
    public void delete(String customerId) {
        customers.remove(customerId);
        persistData();
    }
    
    public Optional<Customer> findById(String customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }
    
    public Optional<Customer> findByEmail(String email) {
        return customers.values().stream()
                .filter(customer -> customer.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
    
    public Optional<Customer> findByPanNumber(String panNumber) {
        return customers.values().stream()
                .filter(customer -> customer.getPanNumber().equalsIgnoreCase(panNumber))
                .findFirst();
    }
    
    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }
    
    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            customers = (Map<String, Customer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading customer data: " + e.getMessage());
            customers = new HashMap<>();
        }
    }
    
    private void persistData() {
        File file = new File(DATA_FILE);
        file.getParentFile().mkdirs();
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(customers);
        } catch (IOException e) {
            System.err.println("Error saving customer data: " + e.getMessage());
        }
    }
}
