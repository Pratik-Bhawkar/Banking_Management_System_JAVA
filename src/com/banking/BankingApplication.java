package com.banking;

import com.banking.model.*;
import com.banking.service.*;
import com.banking.exception.*;
import com.banking.util.*;

import java.util.List;

public class BankingApplication {
    private final CustomerService customerService;
    private final AccountService accountService;
    private final TransactionService transactionService;
    
    public BankingApplication() {
        this.customerService = new CustomerService();
        this.accountService = new AccountService();
        this.transactionService = new TransactionService();
    }
    
    public void start() {
        FormatUtil.clearScreen();
        System.out.println("\n");
        FormatUtil.printHeader("WELCOME TO BANKING MANAGEMENT SYSTEM");
        System.out.println("\nInitializing system...\n");
        
        boolean running = true;
        while (running) {
            try {
                int choice = showMainMenu();
                
                switch (choice) {
                    case 1:
                        customerMenu();
                        break;
                    case 2:
                        accountMenu();
                        break;
                    case 3:
                        transactionMenu();
                        break;
                    case 4:
                        reportsMenu();
                        break;
                    case 0:
                        running = false;
                        System.out.println("\nThank you for using Banking Management System!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                InputUtil.pause();
            }
        }
    }
    
    private int showMainMenu() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("MAIN MENU");
        System.out.println("\n1. Customer Management");
        System.out.println("2. Account Management");
        System.out.println("3. Transactions");
        System.out.println("4. Reports");
        System.out.println("0. Exit");
        FormatUtil.printLine('-', 60);
        return InputUtil.readInt("\nEnter your choice: ");
    }
    
    private void customerMenu() {
        boolean back = false;
        while (!back) {
            FormatUtil.clearScreen();
            FormatUtil.printHeader("CUSTOMER MANAGEMENT");
            System.out.println("\n1. Register New Customer");
            System.out.println("2. View Customer Details");
            System.out.println("3. Update Customer Information");
            System.out.println("4. List All Customers");
            System.out.println("0. Back to Main Menu");
            FormatUtil.printLine('-', 60);
            
            int choice = InputUtil.readInt("\nEnter your choice: ");
            
            switch (choice) {
                case 1:
                    registerCustomer();
                    break;
                case 2:
                    viewCustomer();
                    break;
                case 3:
                    updateCustomer();
                    break;
                case 4:
                    listAllCustomers();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    InputUtil.pause();
            }
        }
    }
    
    private void registerCustomer() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("REGISTER NEW CUSTOMER");
        
        try {
            String name = InputUtil.readString("\nEnter Full Name: ");
            if (!ValidationUtil.isValidName(name)) {
                System.out.println("Invalid name. Must be at least 2 characters.");
                InputUtil.pause();
                return;
            }
            
            String email = InputUtil.readString("Enter Email: ");
            if (!ValidationUtil.isValidEmail(email)) {
                System.out.println("Invalid email format.");
                InputUtil.pause();
                return;
            }
            
            String phone = InputUtil.readString("Enter Phone (10 digits): ");
            if (!ValidationUtil.isValidPhone(phone)) {
                System.out.println("Invalid phone number. Must be 10 digits starting with 6-9.");
                InputUtil.pause();
                return;
            }
            
            String address = InputUtil.readString("Enter Address: ");
            if (!ValidationUtil.isValidAddress(address)) {
                System.out.println("Invalid address. Must be at least 10 characters.");
                InputUtil.pause();
                return;
            }
            
            String pan = InputUtil.readString("Enter PAN Number: ").toUpperCase();
            if (!ValidationUtil.isValidPAN(pan)) {
                System.out.println("Invalid PAN format. Format: ABCDE1234F");
                InputUtil.pause();
                return;
            }
            
            Customer customer = customerService.createCustomer(name, email, phone, address, pan);
            
            System.out.println("\n✓ Customer registered successfully!");
            System.out.println("Customer ID: " + customer.getCustomerId());
            System.out.println("Name: " + customer.getName());
            System.out.println("Email: " + customer.getEmail());
            
        } catch (DuplicateCustomerException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void viewCustomer() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("VIEW CUSTOMER DETAILS");
        
        String customerId = InputUtil.readString("\nEnter Customer ID: ");
        
        try {
            Customer customer = customerService.getCustomer(customerId);
            
            System.out.println("\n" + "=".repeat(60));
            System.out.println("Customer ID    : " + customer.getCustomerId());
            System.out.println("Name           : " + customer.getName());
            System.out.println("Email          : " + customer.getEmail());
            System.out.println("Phone          : " + customer.getPhone());
            System.out.println("Address        : " + customer.getAddress());
            System.out.println("PAN Number     : " + FormatUtil.maskPAN(customer.getPanNumber()));
            System.out.println("Registered On  : " + FormatUtil.formatDateTime(customer.getCreatedAt()));
            System.out.println("=".repeat(60));
            
            // Show accounts
            List<Account> accounts = accountService.getAccountsByCustomer(customerId);
            if (!accounts.isEmpty()) {
                System.out.println("\nAccounts:");
                for (Account account : accounts) {
                    System.out.printf("  %s - %s - Balance: %s\n", 
                        FormatUtil.formatAccountNumber(account.getAccountNumber()),
                        account.getAccountType().getDisplayName(),
                        FormatUtil.formatCurrency(account.getBalance())
                    );
                }
            }
            
        } catch (CustomerNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void updateCustomer() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("UPDATE CUSTOMER INFORMATION");
        
        String customerId = InputUtil.readString("\nEnter Customer ID: ");
        
        try {
            Customer customer = customerService.getCustomer(customerId);
            
            System.out.println("\nCurrent Information:");
            System.out.println("Name    : " + customer.getName());
            System.out.println("Email   : " + customer.getEmail());
            System.out.println("Phone   : " + customer.getPhone());
            System.out.println("Address : " + customer.getAddress());
            
            System.out.println("\nEnter new information (press Enter to keep current value):");
            
            String name = InputUtil.readString("Name [" + customer.getName() + "]: ");
            name = name.isEmpty() ? customer.getName() : name;
            
            String email = InputUtil.readString("Email [" + customer.getEmail() + "]: ");
            email = email.isEmpty() ? customer.getEmail() : email;
            
            String phone = InputUtil.readString("Phone [" + customer.getPhone() + "]: ");
            phone = phone.isEmpty() ? customer.getPhone() : phone;
            
            String address = InputUtil.readString("Address [" + customer.getAddress() + "]: ");
            address = address.isEmpty() ? customer.getAddress() : address;
            
            customerService.updateCustomer(customerId, name, email, phone, address);
            
            System.out.println("\n✓ Customer information updated successfully!");
            
        } catch (CustomerNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void listAllCustomers() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("ALL CUSTOMERS");
        
        List<Customer> customers = customerService.getAllCustomers();
        
        if (customers.isEmpty()) {
            System.out.println("\nNo customers registered yet.");
        } else {
            System.out.println("\nTotal Customers: " + customers.size());
            System.out.println("\n" + "=".repeat(100));
            System.out.printf("%-20s %-25s %-30s %-15s\n", "Customer ID", "Name", "Email", "Phone");
            System.out.println("=".repeat(100));
            
            for (Customer customer : customers) {
                System.out.printf("%-20s %-25s %-30s %-15s\n",
                    customer.getCustomerId(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhone()
                );
            }
            System.out.println("=".repeat(100));
        }
        
        InputUtil.pause();
    }
    
    private void accountMenu() {
        boolean back = false;
        while (!back) {
            FormatUtil.clearScreen();
            FormatUtil.printHeader("ACCOUNT MANAGEMENT");
            System.out.println("\n1. Open New Account");
            System.out.println("2. View Account Details");
            System.out.println("3. Check Balance");
            System.out.println("4. Close Account");
            System.out.println("5. List All Accounts");
            System.out.println("0. Back to Main Menu");
            FormatUtil.printLine('-', 60);
            
            int choice = InputUtil.readInt("\nEnter your choice: ");
            
            switch (choice) {
                case 1:
                    openAccount();
                    break;
                case 2:
                    viewAccount();
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    closeAccount();
                    break;
                case 5:
                    listAllAccounts();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    InputUtil.pause();
            }
        }
    }
    
    private void openAccount() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("OPEN NEW ACCOUNT");
        
        try {
            String customerId = InputUtil.readString("\nEnter Customer ID: ");
            
            // Verify customer exists
            Customer customer = customerService.getCustomer(customerId);
            System.out.println("Customer: " + customer.getName());
            
            System.out.println("\nSelect Account Type:");
            AccountType[] types = AccountType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + ". " + types[i].toString());
            }
            
            int typeChoice = InputUtil.readInt("\nEnter choice: ");
            if (typeChoice < 1 || typeChoice > types.length) {
                System.out.println("Invalid account type.");
                InputUtil.pause();
                return;
            }
            
            AccountType accountType = types[typeChoice - 1];
            
            System.out.println("\nMinimum balance required: " + 
                FormatUtil.formatCurrency(accountType.getMinimumBalance()));
            
            double initialDeposit = InputUtil.readDouble("Enter initial deposit amount: ");
            
            Account account = accountService.createAccount(customerId, accountType, initialDeposit);
            
            System.out.println("\n✓ Account created successfully!");
            System.out.println("Account Number: " + FormatUtil.formatAccountNumber(account.getAccountNumber()));
            System.out.println("Account Type: " + account.getAccountType().getDisplayName());
            System.out.println("Initial Balance: " + FormatUtil.formatCurrency(account.getBalance()));
            
        } catch (CustomerNotFoundException | InvalidAccountException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void viewAccount() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("VIEW ACCOUNT DETAILS");
        
        String accountNumber = InputUtil.readString("\nEnter Account Number: ");
        
        try {
            Account account = accountService.getAccount(accountNumber);
            Customer customer = customerService.getCustomer(account.getCustomerId());
            
            System.out.println("\n" + "=".repeat(60));
            System.out.println("Account Number  : " + FormatUtil.formatAccountNumber(account.getAccountNumber()));
            System.out.println("Account Type    : " + account.getAccountType().getDisplayName());
            System.out.println("Account Status  : " + account.getStatus());
            System.out.println("Current Balance : " + FormatUtil.formatCurrency(account.getBalance()));
            System.out.println("Minimum Balance : " + FormatUtil.formatCurrency(account.getAccountType().getMinimumBalance()));
            System.out.println("Interest Rate   : " + account.getAccountType().getInterestRate() + "%");
            System.out.println("Opened On       : " + FormatUtil.formatDateTime(account.getCreatedAt()));
            System.out.println("Last Transaction: " + FormatUtil.formatDateTime(account.getLastTransactionDate()));
            System.out.println("\nAccount Holder  : " + customer.getName());
            System.out.println("Customer ID     : " + customer.getCustomerId());
            System.out.println("=".repeat(60));
            
            // Show recent transactions
            List<Transaction> recentTxns = transactionService.getRecentTransactions(accountNumber, 5);
            if (!recentTxns.isEmpty()) {
                System.out.println("\nRecent Transactions (Last 5):");
                for (Transaction txn : recentTxns) {
                    System.out.println("  " + txn.toString());
                }
            }
            
        } catch (AccountNotFoundException | CustomerNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void checkBalance() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("CHECK BALANCE");
        
        String accountNumber = InputUtil.readString("\nEnter Account Number: ");
        
        try {
            double balance = accountService.getBalance(accountNumber);
            Account account = accountService.getAccount(accountNumber);
            
            System.out.println("\nAccount Number: " + FormatUtil.formatAccountNumber(accountNumber));
            System.out.println("Account Type: " + account.getAccountType().getDisplayName());
            System.out.println("\nCurrent Balance: " + FormatUtil.formatCurrency(balance));
            System.out.println("Available Balance: " + 
                FormatUtil.formatCurrency(balance - account.getAccountType().getMinimumBalance()));
            
        } catch (AccountNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void closeAccount() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("CLOSE ACCOUNT");
        
        String accountNumber = InputUtil.readString("\nEnter Account Number: ");
        
        try {
            Account account = accountService.getAccount(accountNumber);
            
            System.out.println("\nAccount Details:");
            System.out.println("Account Number: " + FormatUtil.formatAccountNumber(account.getAccountNumber()));
            System.out.println("Account Type: " + account.getAccountType().getDisplayName());
            System.out.println("Current Balance: " + FormatUtil.formatCurrency(account.getBalance()));
            
            if (account.getBalance() > 0) {
                System.out.println("\n⚠ Account has balance. Please withdraw all funds before closing.");
                InputUtil.pause();
                return;
            }
            
            boolean confirm = InputUtil.readBoolean("\nAre you sure you want to close this account?");
            
            if (confirm) {
                accountService.closeAccount(accountNumber);
                System.out.println("\n✓ Account closed successfully!");
            } else {
                System.out.println("\nAccount closure cancelled.");
            }
            
        } catch (AccountNotFoundException | InvalidAccountException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void listAllAccounts() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("ALL ACCOUNTS");
        
        List<Account> accounts = accountService.getAllAccounts();
        
        if (accounts.isEmpty()) {
            System.out.println("\nNo accounts found.");
        } else {
            System.out.println("\nTotal Accounts: " + accounts.size());
            System.out.println("\n" + "=".repeat(120));
            System.out.printf("%-20s %-25s %-20s %-15s %-15s\n", 
                "Account Number", "Type", "Balance", "Status", "Customer ID");
            System.out.println("=".repeat(120));
            
            for (Account account : accounts) {
                System.out.printf("%-20s %-25s %-20s %-15s %-15s\n",
                    FormatUtil.formatAccountNumber(account.getAccountNumber()),
                    account.getAccountType().getDisplayName(),
                    FormatUtil.formatCurrency(account.getBalance()),
                    account.getStatus(),
                    account.getCustomerId()
                );
            }
            System.out.println("=".repeat(120));
        }
        
        InputUtil.pause();
    }
    
    private void transactionMenu() {
        boolean back = false;
        while (!back) {
            FormatUtil.clearScreen();
            FormatUtil.printHeader("TRANSACTIONS");
            System.out.println("\n1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Transfer Money");
            System.out.println("4. View Transaction History");
            System.out.println("0. Back to Main Menu");
            FormatUtil.printLine('-', 60);
            
            int choice = InputUtil.readInt("\nEnter your choice: ");
            
            switch (choice) {
                case 1:
                    depositMoney();
                    break;
                case 2:
                    withdrawMoney();
                    break;
                case 3:
                    transferMoney();
                    break;
                case 4:
                    viewTransactionHistory();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    InputUtil.pause();
            }
        }
    }
    
    private void depositMoney() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("DEPOSIT MONEY");
        
        try {
            String accountNumber = InputUtil.readString("\nEnter Account Number: ");
            Account account = accountService.getAccount(accountNumber);
            
            System.out.println("\nAccount Holder: " + 
                customerService.getCustomer(account.getCustomerId()).getName());
            System.out.println("Current Balance: " + FormatUtil.formatCurrency(account.getBalance()));
            
            double amount = InputUtil.readDouble("\nEnter deposit amount: ");
            
            if (!ValidationUtil.isValidAmount(amount)) {
                System.out.println("Invalid amount.");
                InputUtil.pause();
                return;
            }
            
            accountService.deposit(accountNumber, amount);
            
            double newBalance = accountService.getBalance(accountNumber);
            System.out.println("\n✓ Deposit successful!");
            System.out.println("Amount Deposited: " + FormatUtil.formatCurrency(amount));
            System.out.println("New Balance: " + FormatUtil.formatCurrency(newBalance));
            
        } catch (AccountNotFoundException | InvalidAccountException | CustomerNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void withdrawMoney() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("WITHDRAW MONEY");
        
        try {
            String accountNumber = InputUtil.readString("\nEnter Account Number: ");
            Account account = accountService.getAccount(accountNumber);
            
            System.out.println("\nAccount Holder: " + 
                customerService.getCustomer(account.getCustomerId()).getName());
            System.out.println("Current Balance: " + FormatUtil.formatCurrency(account.getBalance()));
            System.out.println("Available Balance: " + 
                FormatUtil.formatCurrency(account.getBalance() - account.getAccountType().getMinimumBalance()));
            
            double amount = InputUtil.readDouble("\nEnter withdrawal amount: ");
            
            if (!ValidationUtil.isValidAmount(amount)) {
                System.out.println("Invalid amount.");
                InputUtil.pause();
                return;
            }
            
            accountService.withdraw(accountNumber, amount);
            
            double newBalance = accountService.getBalance(accountNumber);
            System.out.println("\n✓ Withdrawal successful!");
            System.out.println("Amount Withdrawn: " + FormatUtil.formatCurrency(amount));
            System.out.println("New Balance: " + FormatUtil.formatCurrency(newBalance));
            
        } catch (AccountNotFoundException | InsufficientBalanceException | 
                 InvalidAccountException | CustomerNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void transferMoney() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("TRANSFER MONEY");
        
        try {
            String fromAccount = InputUtil.readString("\nEnter Source Account Number: ");
            Account sourceAccount = accountService.getAccount(fromAccount);
            
            System.out.println("\nSource Account:");
            System.out.println("Account Holder: " + 
                customerService.getCustomer(sourceAccount.getCustomerId()).getName());
            System.out.println("Available Balance: " + 
                FormatUtil.formatCurrency(sourceAccount.getBalance() - 
                    sourceAccount.getAccountType().getMinimumBalance()));
            
            String toAccount = InputUtil.readString("\nEnter Destination Account Number: ");
            Account destAccount = accountService.getAccount(toAccount);
            
            System.out.println("\nDestination Account:");
            System.out.println("Account Holder: " + 
                customerService.getCustomer(destAccount.getCustomerId()).getName());
            
            double amount = InputUtil.readDouble("\nEnter transfer amount: ");
            
            if (!ValidationUtil.isValidAmount(amount)) {
                System.out.println("Invalid amount.");
                InputUtil.pause();
                return;
            }
            
            boolean confirm = InputUtil.readBoolean("\nConfirm transfer of " + 
                FormatUtil.formatCurrency(amount) + "?");
            
            if (confirm) {
                accountService.transfer(fromAccount, toAccount, amount);
                
                System.out.println("\n✓ Transfer successful!");
                System.out.println("Amount Transferred: " + FormatUtil.formatCurrency(amount));
                System.out.println("New Balance (Source): " + 
                    FormatUtil.formatCurrency(accountService.getBalance(fromAccount)));
            } else {
                System.out.println("\nTransfer cancelled.");
            }
            
        } catch (AccountNotFoundException | InsufficientBalanceException | 
                 InvalidAccountException | CustomerNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void viewTransactionHistory() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("TRANSACTION HISTORY");
        
        try {
            String accountNumber = InputUtil.readString("\nEnter Account Number: ");
            Account account = accountService.getAccount(accountNumber);
            
            System.out.println("\nAccount: " + FormatUtil.formatAccountNumber(accountNumber));
            System.out.println("Account Holder: " + 
                customerService.getCustomer(account.getCustomerId()).getName());
            
            List<Transaction> transactions = transactionService.getTransactionHistory(accountNumber);
            
            if (transactions.isEmpty()) {
                System.out.println("\nNo transactions found.");
            } else {
                System.out.println("\nTotal Transactions: " + transactions.size());
                System.out.println("\n" + "=".repeat(120));
                
                for (Transaction txn : transactions) {
                    System.out.println(txn.toString());
                }
                
                System.out.println("=".repeat(120));
            }
            
        } catch (AccountNotFoundException | CustomerNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    private void reportsMenu() {
        boolean back = false;
        while (!back) {
            FormatUtil.clearScreen();
            FormatUtil.printHeader("REPORTS");
            System.out.println("\n1. Customer Summary Report");
            System.out.println("2. Account Summary Report");
            System.out.println("3. Transaction Summary Report");
            System.out.println("0. Back to Main Menu");
            FormatUtil.printLine('-', 60);
            
            int choice = InputUtil.readInt("\nEnter your choice: ");
            
            switch (choice) {
                case 1:
                    customerSummaryReport();
                    break;
                case 2:
                    accountSummaryReport();
                    break;
                case 3:
                    transactionSummaryReport();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    InputUtil.pause();
            }
        }
    }
    
    private void customerSummaryReport() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("CUSTOMER SUMMARY REPORT");
        
        List<Customer> customers = customerService.getAllCustomers();
        
        System.out.println("\nTotal Customers: " + customers.size());
        
        int withAccounts = 0;
        int withoutAccounts = 0;
        
        for (Customer customer : customers) {
            List<Account> accounts = accountService.getAccountsByCustomer(customer.getCustomerId());
            if (accounts.isEmpty()) {
                withoutAccounts++;
            } else {
                withAccounts++;
            }
        }
        
        System.out.println("Customers with Accounts: " + withAccounts);
        System.out.println("Customers without Accounts: " + withoutAccounts);
        
        InputUtil.pause();
    }
    
    private void accountSummaryReport() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("ACCOUNT SUMMARY REPORT");
        
        List<Account> accounts = accountService.getAllAccounts();
        
        System.out.println("\nTotal Accounts: " + accounts.size());
        
        int savings = 0, current = 0, fd = 0, salary = 0;
        int active = 0, inactive = 0, closed = 0;
        double totalBalance = 0;
        
        for (Account account : accounts) {
            switch (account.getAccountType()) {
                case SAVINGS: savings++; break;
                case CURRENT: current++; break;
                case FIXED_DEPOSIT: fd++; break;
                case SALARY: salary++; break;
            }
            
            switch (account.getStatus()) {
                case ACTIVE: active++; break;
                case INACTIVE: inactive++; break;
                case CLOSED: closed++; break;
            }
            
            totalBalance += account.getBalance();
        }
        
        System.out.println("\nAccount Types:");
        System.out.println("  Savings Accounts: " + savings);
        System.out.println("  Current Accounts: " + current);
        System.out.println("  Fixed Deposits: " + fd);
        System.out.println("  Salary Accounts: " + salary);
        
        System.out.println("\nAccount Status:");
        System.out.println("  Active: " + active);
        System.out.println("  Inactive: " + inactive);
        System.out.println("  Closed: " + closed);
        
        System.out.println("\nTotal Balance Across All Accounts: " + FormatUtil.formatCurrency(totalBalance));
        
        InputUtil.pause();
    }
    
    private void transactionSummaryReport() {
        FormatUtil.clearScreen();
        FormatUtil.printHeader("TRANSACTION SUMMARY REPORT");
        
        String accountNumber = InputUtil.readString("\nEnter Account Number (or press Enter for all): ");
        
        try {
            List<Transaction> transactions;
            
            if (accountNumber.isEmpty()) {
                // This would require a method to get all transactions
                System.out.println("\nShowing transactions for specific account only.");
                InputUtil.pause();
                return;
            } else {
                Account account = accountService.getAccount(accountNumber);
                transactions = transactionService.getTransactionHistory(accountNumber);
                
                System.out.println("\nAccount: " + FormatUtil.formatAccountNumber(accountNumber));
                System.out.println("Account Holder: " + 
                    customerService.getCustomer(account.getCustomerId()).getName());
            }
            
            if (transactions.isEmpty()) {
                System.out.println("\nNo transactions found.");
            } else {
                int deposits = 0, withdrawals = 0, transfers = 0;
                double totalDeposit = 0, totalWithdrawal = 0;
                
                for (Transaction txn : transactions) {
                    switch (txn.getType()) {
                        case DEPOSIT:
                            deposits++;
                            totalDeposit += txn.getAmount();
                            break;
                        case WITHDRAWAL:
                            withdrawals++;
                            totalWithdrawal += txn.getAmount();
                            break;
                        case TRANSFER_IN:
                        case TRANSFER_OUT:
                            transfers++;
                            break;
                    }
                }
                
                System.out.println("\nTotal Transactions: " + transactions.size());
                System.out.println("\nTransaction Breakdown:");
                System.out.println("  Deposits: " + deposits + " (Total: " + FormatUtil.formatCurrency(totalDeposit) + ")");
                System.out.println("  Withdrawals: " + withdrawals + " (Total: " + FormatUtil.formatCurrency(totalWithdrawal) + ")");
                System.out.println("  Transfers: " + transfers);
            }
            
        } catch (AccountNotFoundException | CustomerNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        
        InputUtil.pause();
    }
    
    public static void main(String[] args) {
        BankingApplication app = new BankingApplication();
        app.start();
    }
}
