package com.banking.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String customerId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String panNumber;
    private LocalDateTime createdAt;
    
    public Customer(String customerId, String name, String email, String phone, String address, String panNumber) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.panNumber = panNumber;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getPanNumber() { return panNumber; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(customerId, customer.customerId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }
    
    @Override
    public String toString() {
        return String.format("Customer[ID=%s, Name=%s, Email=%s, Phone=%s, PAN=%s]", 
                           customerId, name, email, phone, panNumber);
    }
}
