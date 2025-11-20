package com.banking.repository;

import com.banking.model.Account;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class AccountRepository {
    private static final String DATA_FILE = "data/accounts.dat";
    private Map<String, Account> accounts;
    
    public AccountRepository() {
        this.accounts = new HashMap<>();
        loadData();
    }
    
    public void save(Account account) {
        accounts.put(account.getAccountNumber(), account);
        persistData();
    }
    
    public void update(Account account) {
        accounts.put(account.getAccountNumber(), account);
        persistData();
    }
    
    public void delete(String accountNumber) {
        accounts.remove(accountNumber);
        persistData();
    }
    
    public Optional<Account> findById(String accountNumber) {
        return Optional.ofNullable(accounts.get(accountNumber));
    }
    
    public List<Account> findByCustomerId(String customerId) {
        return accounts.values().stream()
                .filter(account -> account.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }
    
    public List<Account> findAll() {
        return new ArrayList<>(accounts.values());
    }
    
    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            accounts = (Map<String, Account>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading account data: " + e.getMessage());
            accounts = new HashMap<>();
        }
    }
    
    private void persistData() {
        File file = new File(DATA_FILE);
        file.getParentFile().mkdirs();
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.err.println("Error saving account data: " + e.getMessage());
        }
    }
}
