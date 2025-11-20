package com.banking.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    private String transactionId;
    private String accountNumber;
    private TransactionType type;
    private double amount;
    private double balanceAfter;
    private LocalDateTime timestamp;
    private String description;
    private String referenceNumber;
    
    public Transaction(String transactionId, String accountNumber, TransactionType type, 
                      double amount, double balanceAfter, String description) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
        this.description = description;
        this.referenceNumber = generateReferenceNumber();
    }
    
    private String generateReferenceNumber() {
        return "REF" + System.currentTimeMillis() + (int)(Math.random() * 1000);
    }
    
    // Getters
    public String getTransactionId() { return transactionId; }
    public String getAccountNumber() { return accountNumber; }
    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDescription() { return description; }
    public String getReferenceNumber() { return referenceNumber; }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: %.2f | Balance: %.2f | Ref: %s | %s", 
                           timestamp.format(FORMATTER), type, amount, balanceAfter, 
                           referenceNumber, description);
    }
}
