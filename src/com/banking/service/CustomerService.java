package com.banking.service;

import com.banking.model.Customer;
import com.banking.repository.CustomerRepository;
import com.banking.exception.DuplicateCustomerException;
import com.banking.exception.CustomerNotFoundException;

import java.util.List;
import java.util.Optional;

public class CustomerService {
    private final CustomerRepository customerRepository;
    
    public CustomerService() {
        this.customerRepository = new CustomerRepository();
    }
    
    public Customer createCustomer(String name, String email, String phone, String address, String panNumber) 
            throws DuplicateCustomerException {
        // Check if customer with same PAN already exists
        if (customerRepository.findByPanNumber(panNumber).isPresent()) {
            throw new DuplicateCustomerException("Customer with PAN " + panNumber + " already exists");
        }
        
        // Check if email already exists
        if (customerRepository.findByEmail(email).isPresent()) {
            throw new DuplicateCustomerException("Customer with email " + email + " already exists");
        }
        
        String customerId = generateCustomerId();
        Customer customer = new Customer(customerId, name, email, phone, address, panNumber);
        customerRepository.save(customer);
        
        return customer;
    }
    
    public void updateCustomer(String customerId, String name, String email, String phone, String address) 
            throws CustomerNotFoundException {
        Customer customer = getCustomer(customerId);
        
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
        
        customerRepository.update(customer);
    }
    
    public Customer getCustomer(String customerId) throws CustomerNotFoundException {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId));
    }
    
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    
    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
    
    public Optional<Customer> findByPanNumber(String panNumber) {
        return customerRepository.findByPanNumber(panNumber);
    }
    
    public void deleteCustomer(String customerId) throws CustomerNotFoundException {
        if (!customerRepository.findById(customerId).isPresent()) {
            throw new CustomerNotFoundException("Customer not found: " + customerId);
        }
        customerRepository.delete(customerId);
    }
    
    private String generateCustomerId() {
        long timestamp = System.currentTimeMillis();
        int random = (int)(Math.random() * 10000);
        return String.format("CUST%d%04d", timestamp % 100000000, random);
    }
}
