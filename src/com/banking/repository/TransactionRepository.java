package com.banking.repository;

import com.banking.model.Transaction;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class TransactionRepository {
    private static final String DATA_FILE = "data/transactions.dat";
    private List<Transaction> transactions;
    
    public TransactionRepository() {
        this.transactions = new ArrayList<>();
        loadData();
    }
    
    public void save(Transaction transaction) {
        transactions.add(transaction);
        persistData();
    }
    
    public List<Transaction> findByAccountNumber(String accountNumber) {
        return transactions.stream()
                .filter(txn -> txn.getAccountNumber().equals(accountNumber))
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList());
    }
    
    public List<Transaction> findByAccountNumberAndDateRange(String accountNumber, 
                                                             LocalDateTime startDate, 
                                                             LocalDateTime endDate) {
        return transactions.stream()
                .filter(txn -> txn.getAccountNumber().equals(accountNumber))
                .filter(txn -> !txn.getTimestamp().isBefore(startDate) && 
                              !txn.getTimestamp().isAfter(endDate))
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList());
    }
    
    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }
    
    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            transactions = (List<Transaction>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading transaction data: " + e.getMessage());
            transactions = new ArrayList<>();
        }
    }
    
    private void persistData() {
        File file = new File(DATA_FILE);
        file.getParentFile().mkdirs();
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(transactions);
        } catch (IOException e) {
            System.err.println("Error saving transaction data: " + e.getMessage());
        }
    }
}
