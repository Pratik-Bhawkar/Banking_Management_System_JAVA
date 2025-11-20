package com.banking.service;

import com.banking.model.*;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.AccountNotFoundException;

import java.util.List;
import java.util.Optional;

public class AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final TransactionService transactionService;
    
    public AccountService() {
        this.accountRepository = new AccountRepository();
        this.customerRepository = new CustomerRepository();
        this.transactionService = new TransactionService();
    }
    
    public Account createAccount(String customerId, AccountType accountType, double initialDeposit) 
            throws InvalidAccountException {
        // Validate customer exists
        Optional<Customer> customer = customerRepository.findById(customerId);
        if (!customer.isPresent()) {
            throw new InvalidAccountException("Customer not found with ID: " + customerId);
        }
        
        // Validate initial deposit meets minimum balance
        if (initialDeposit < accountType.getMinimumBalance()) {
            throw new InvalidAccountException(
                String.format("Initial deposit (%.2f) is below minimum balance (%.2f) for %s", 
                            initialDeposit, accountType.getMinimumBalance(), accountType.getDisplayName())
            );
        }
        
        // Generate account number
        String accountNumber = generateAccountNumber(accountType);
        
        // Create account
        Account account = new Account(accountNumber, customerId, accountType, initialDeposit);
        accountRepository.save(account);
        
        // Record initial deposit transaction
        transactionService.recordTransaction(accountNumber, TransactionType.DEPOSIT, 
                                            initialDeposit, initialDeposit, "Initial Deposit");
        
        return account;
    }
    
    public void deposit(String accountNumber, double amount) 
            throws AccountNotFoundException, InvalidAccountException {
        if (amount <= 0) {
            throw new InvalidAccountException("Deposit amount must be positive");
        }
        
        Account account = getAccount(accountNumber);
        
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new InvalidAccountException("Account is not active. Status: " + account.getStatus());
        }
        
        account.deposit(amount);
        accountRepository.update(account);
        
        transactionService.recordTransaction(accountNumber, TransactionType.DEPOSIT, 
                                            amount, account.getBalance(), "Cash Deposit");
    }
    
    public void withdraw(String accountNumber, double amount) 
            throws AccountNotFoundException, InsufficientBalanceException, InvalidAccountException {
        if (amount <= 0) {
            throw new InvalidAccountException("Withdrawal amount must be positive");
        }
        
        Account account = getAccount(accountNumber);
        
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new InvalidAccountException("Account is not active. Status: " + account.getStatus());
        }
        
        double minBalance = account.getAccountType().getMinimumBalance();
        if (account.getBalance() - amount < minBalance) {
            throw new InsufficientBalanceException(
                String.format("Insufficient balance. Available: %.2f, Required: %.2f (including min balance %.2f)", 
                            account.getBalance(), amount + minBalance, minBalance)
            );
        }
        
        account.withdraw(amount);
        accountRepository.update(account);
        
        transactionService.recordTransaction(accountNumber, TransactionType.WITHDRAWAL, 
                                            amount, account.getBalance(), "Cash Withdrawal");
    }
    
    public void transfer(String fromAccountNumber, String toAccountNumber, double amount) 
            throws AccountNotFoundException, InsufficientBalanceException, InvalidAccountException {
        if (amount <= 0) {
            throw new InvalidAccountException("Transfer amount must be positive");
        }
        
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new InvalidAccountException("Cannot transfer to the same account");
        }
        
        Account fromAccount = getAccount(fromAccountNumber);
        Account toAccount = getAccount(toAccountNumber);
        
        if (fromAccount.getStatus() != AccountStatus.ACTIVE || toAccount.getStatus() != AccountStatus.ACTIVE) {
            throw new InvalidAccountException("Both accounts must be active for transfer");
        }
        
        double minBalance = fromAccount.getAccountType().getMinimumBalance();
        if (fromAccount.getBalance() - amount < minBalance) {
            throw new InsufficientBalanceException(
                String.format("Insufficient balance for transfer. Available: %.2f, Required: %.2f", 
                            fromAccount.getBalance() - minBalance, amount)
            );
        }
        
        // Debit from source
        fromAccount.withdraw(amount);
        accountRepository.update(fromAccount);
        transactionService.recordTransaction(fromAccountNumber, TransactionType.TRANSFER_OUT, 
                                            amount, fromAccount.getBalance(), 
                                            "Transfer to " + toAccountNumber);
        
        // Credit to destination
        toAccount.deposit(amount);
        accountRepository.update(toAccount);
        transactionService.recordTransaction(toAccountNumber, TransactionType.TRANSFER_IN, 
                                            amount, toAccount.getBalance(), 
                                            "Transfer from " + fromAccountNumber);
    }
    
    public void closeAccount(String accountNumber) throws AccountNotFoundException, InvalidAccountException {
        Account account = getAccount(accountNumber);
        
        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new InvalidAccountException("Account is already closed");
        }
        
        if (account.getBalance() > 0) {
            throw new InvalidAccountException(
                String.format("Cannot close account with balance %.2f. Please withdraw all funds first.", 
                            account.getBalance())
            );
        }
        
        account.setStatus(AccountStatus.CLOSED);
        accountRepository.update(account);
    }
    
    public Account getAccount(String accountNumber) throws AccountNotFoundException {
        return accountRepository.findById(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }
    
    public List<Account> getAccountsByCustomer(String customerId) {
        return accountRepository.findByCustomerId(customerId);
    }
    
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
    
    public double getBalance(String accountNumber) throws AccountNotFoundException {
        return getAccount(accountNumber).getBalance();
    }
    
    public void applyInterest(String accountNumber) throws AccountNotFoundException {
        Account account = getAccount(accountNumber);
        double interestRate = account.getAccountType().getInterestRate();
        
        if (interestRate > 0 && account.getStatus() == AccountStatus.ACTIVE) {
            double interest = account.getBalance() * (interestRate / 100) / 12; // Monthly interest
            account.deposit(interest);
            accountRepository.update(account);
            
            transactionService.recordTransaction(accountNumber, TransactionType.INTEREST_CREDIT, 
                                                interest, account.getBalance(), 
                                                String.format("Monthly Interest @ %.2f%%", interestRate));
        }
    }
    
    private String generateAccountNumber(AccountType type) {
        String prefix;
        switch (type) {
            case SAVINGS: prefix = "SAV"; break;
            case CURRENT: prefix = "CUR"; break;
            case FIXED_DEPOSIT: prefix = "FD"; break;
            case SALARY: prefix = "SAL"; break;
            default: prefix = "ACC";
        }
        
        long timestamp = System.currentTimeMillis();
        int random = (int)(Math.random() * 10000);
        return String.format("%s%d%04d", prefix, timestamp % 100000000, random);
    }
}
