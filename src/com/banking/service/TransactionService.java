package com.banking.service;

import com.banking.model.Transaction;
import com.banking.model.TransactionType;
import com.banking.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

public class TransactionService {
    private final TransactionRepository transactionRepository;
    
    public TransactionService() {
        this.transactionRepository = new TransactionRepository();
    }
    
    public Transaction recordTransaction(String accountNumber, TransactionType type, 
                                        double amount, double balanceAfter, String description) {
        String transactionId = generateTransactionId();
        Transaction transaction = new Transaction(transactionId, accountNumber, type, 
                                                  amount, balanceAfter, description);
        transactionRepository.save(transaction);
        return transaction;
    }
    
    public List<Transaction> getTransactionHistory(String accountNumber) {
        return transactionRepository.findByAccountNumber(accountNumber);
    }
    
    public List<Transaction> getTransactionsByDateRange(String accountNumber, 
                                                       LocalDateTime startDate, 
                                                       LocalDateTime endDate) {
        return transactionRepository.findByAccountNumberAndDateRange(accountNumber, startDate, endDate);
    }
    
    public List<Transaction> getRecentTransactions(String accountNumber, int limit) {
        List<Transaction> allTransactions = transactionRepository.findByAccountNumber(accountNumber);
        int size = allTransactions.size();
        if (size <= limit) {
            return allTransactions;
        }
        return allTransactions.subList(size - limit, size);
    }
    
    private String generateTransactionId() {
        long timestamp = System.currentTimeMillis();
        int random = (int)(Math.random() * 100000);
        return String.format("TXN%d%05d", timestamp, random);
    }
}
