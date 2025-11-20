package com.banking.model;

public enum AccountType {
    SAVINGS("Savings Account", 4.0, 10000.0),
    CURRENT("Current Account", 0.0, 5000.0),
    FIXED_DEPOSIT("Fixed Deposit", 7.5, 50000.0),
    SALARY("Salary Account", 3.5, 0.0);
    
    private final String displayName;
    private final double interestRate;
    private final double minimumBalance;
    
    AccountType(String displayName, double interestRate, double minimumBalance) {
        this.displayName = displayName;
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }
    
    public String getDisplayName() { return displayName; }
    public double getInterestRate() { return interestRate; }
    public double getMinimumBalance() { return minimumBalance; }
    
    @Override
    public String toString() {
        return String.format("%s (Interest: %.2f%%, Min Balance: %.2f)", 
                           displayName, interestRate, minimumBalance);
    }
}
