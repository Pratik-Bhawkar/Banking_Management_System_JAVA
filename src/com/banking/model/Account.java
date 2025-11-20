package com.banking.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String accountNumber;
    private String customerId;
    private AccountType accountType;
    private double balance;
    private AccountStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime lastTransactionDate;
    private List<Transaction> transactionHistory;
    
    public Account(String accountNumber, String customerId, AccountType accountType, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.status = AccountStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
        this.lastTransactionDate = LocalDateTime.now();
        this.transactionHistory = new ArrayList<>();
    }
    
    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getCustomerId() { return customerId; }
    public AccountType getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public AccountStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getLastTransactionDate() { return lastTransactionDate; }
    public List<Transaction> getTransactionHistory() { return new ArrayList<>(transactionHistory); }
    
    // Setters
    public void setBalance(double balance) { 
        this.balance = balance; 
        this.lastTransactionDate = LocalDateTime.now();
    }
    
    public void setStatus(AccountStatus status) { this.status = status; }
    
    public void addTransaction(Transaction transaction) {
        this.transactionHistory.add(transaction);
        this.lastTransactionDate = LocalDateTime.now();
    }
    
    public void deposit(double amount) {
        this.balance += amount;
        this.lastTransactionDate = LocalDateTime.now();
    }
    
    public void withdraw(double amount) {
        this.balance -= amount;
        this.lastTransactionDate = LocalDateTime.now();
    }
    
    @Override
    public String toString() {
        return String.format("Account[Number=%s, Type=%s, Balance=%.2f, Status=%s]", 
                           accountNumber, accountType, balance, status);
    }
}
