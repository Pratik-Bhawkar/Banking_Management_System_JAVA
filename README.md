# Banking Management System

## 📋 Overview

A comprehensive **Banking Management System** built in Java that demonstrates enterprise-level application development with clean architecture, robust error handling, and production-ready features. This system provides complete banking operations including customer management, account handling, transactions, and detailed reporting.

## 🎯 Key Features

### Customer Management
- ✅ Register new customers with complete KYC details
- ✅ PAN card validation (Indian format)
- ✅ Email and phone number validation
- ✅ Update customer information
- ✅ View customer profiles with linked accounts
- ✅ Duplicate detection (PAN, Email)

### Account Management
- ✅ Multiple account types: Savings, Current, Fixed Deposit, Salary
- ✅ Automatic account number generation
- ✅ Minimum balance enforcement per account type
- ✅ Interest rate configuration
- ✅ Account status management (Active, Inactive, Frozen, Closed)
- ✅ Balance inquiry with available balance calculation

### Transaction Operations
- ✅ **Deposit**: Cash deposits with transaction recording
- ✅ **Withdrawal**: Amount validation with minimum balance check
- ✅ **Transfer**: Inter-account transfers with atomic operations
- ✅ Transaction history with complete audit trail
- ✅ Reference number generation for each transaction
- ✅ Real-time balance updates

### Reporting & Analytics
- ✅ Customer summary reports
- ✅ Account summary by type and status
- ✅ Transaction analysis with breakdown
- ✅ Total balance across all accounts
- ✅ Detailed transaction history

### Technical Highlights
- ✅ **Layered Architecture**: Model-Service-Repository pattern
- ✅ **Data Persistence**: File-based storage using Java Serialization
- ✅ **Exception Handling**: Custom exceptions with meaningful messages
- ✅ **Input Validation**: Regex-based validation for email, phone, PAN
- ✅ **Type Safety**: Enums for account types, statuses, transaction types
- ✅ **Formatting**: Currency formatting (Indian Rupee), date/time formatting
- ✅ **Security**: PAN masking in displays

## 🏗️ Architecture

```
BankingManagementSystem/
├── src/
│   └── com/
│       └── banking/
│           ├── model/              # Domain Models
│           │   ├── Customer.java
│           │   ├── Account.java
│           │   ├── Transaction.java
│           │   ├── AccountType.java (enum)
│           │   ├── AccountStatus.java (enum)
│           │   └── TransactionType.java (enum)
│           │
│           ├── service/            # Business Logic Layer
│           │   ├── CustomerService.java
│           │   ├── AccountService.java
│           │   └── TransactionService.java
│           │
│           ├── repository/         # Data Access Layer
│           │   ├── CustomerRepository.java
│           │   ├── AccountRepository.java
│           │   └── TransactionRepository.java
│           │
│           ├── exception/          # Custom Exceptions
│           │   ├── CustomerNotFoundException.java
│           │   ├── DuplicateCustomerException.java
│           │   ├── AccountNotFoundException.java
│           │   ├── InsufficientBalanceException.java
│           │   └── InvalidAccountException.java
│           │
│           ├── util/               # Utility Classes
│           │   ├── ValidationUtil.java
│           │   ├── FormatUtil.java
│           │   └── InputUtil.java
│           │
│           └── BankingApplication.java  # Main Application
│
├── data/                           # Persistent Data Storage
│   ├── customers.dat
│   ├── accounts.dat
│   └── transactions.dat
│
└── README.md
```

## 🔧 Technical Stack

- **Language**: Java 8+
- **Architecture**: Layered (MVC-inspired)
- **Data Storage**: Serialization (File-based)
- **Design Patterns**: 
  - Repository Pattern
  - Service Layer Pattern
  - Singleton (implicit in repositories)
- **Key Features**: 
  - Generics
  - Collections Framework
  - Streams API
  - Optional
  - Enums
  - Exception Handling

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher
- Command line terminal

### Compilation

#### Using Command Line:
```bash
# Navigate to project directory
cd BankingManagementSystem

# Compile all Java files
javac -d bin src/com/banking/**/*.java

# Run the application
java -cp bin com.banking.BankingApplication
```

#### Using IDE (Eclipse/IntelliJ):
1. Import project as existing Java project
2. Ensure JDK 8+ is configured
3. Run `BankingApplication.java` as Java Application

### First Run
On first launch, the system will:
1. Create a `data/` directory for storing bank records
2. Initialize empty data files
3. Display the main menu

## 💡 Usage Guide

### 1. Customer Management

#### Register New Customer
```
Main Menu → Customer Management → Register New Customer

Required Information:
- Full Name (min 2 characters)
- Email (valid format)
- Phone (10 digits, starting with 6-9)
- Address (min 10 characters)
- PAN Number (format: ABCDE1234F)
```

**Example Customer Registration:**
```
Full Name: Rajesh Kumar
Email: rajesh.kumar@example.com
Phone: 9876543210
Address: 123 MG Road, Bangalore, Karnataka 560001
PAN Number: ABCDE1234F
```

### 2. Account Management

#### Open New Account
```
Main Menu → Account Management → Open New Account

Steps:
1. Enter Customer ID (obtained during registration)
2. Select Account Type:
   - Savings (4% interest, ₹10,000 min balance)
   - Current (0% interest, ₹5,000 min balance)
   - Fixed Deposit (7.5% interest, ₹50,000 min balance)
   - Salary (3.5% interest, ₹0 min balance)
3. Enter Initial Deposit (must meet minimum balance)
```

### 3. Transactions

#### Deposit Money
```
Main Menu → Transactions → Deposit Money

Steps:
1. Enter Account Number
2. Enter Amount
3. Transaction recorded with reference number
```

#### Withdraw Money
```
Main Menu → Transactions → Withdraw Money

Validations:
- Account must be active
- Sufficient balance after withdrawal (considering minimum balance)
- Positive amount
```

#### Transfer Money
```
Main Menu → Transactions → Transfer Money

Steps:
1. Enter Source Account Number
2. Enter Destination Account Number
3. Enter Amount
4. Confirm Transfer
5. Atomic operation (both debit and credit succeed or fail together)
```

### 4. Reports

#### View Transaction History
```
Main Menu → Transactions → View Transaction History

Displays:
- Transaction ID
- Type (Deposit/Withdrawal/Transfer)
- Amount
- Balance After Transaction
- Reference Number
- Description
- Timestamp
```

## 📊 Account Types Comparison

| Account Type | Interest Rate | Minimum Balance | Best For |
|-------------|---------------|-----------------|----------|
| **Savings** | 4.0% | ₹10,000 | Personal savings |
| **Current** | 0.0% | ₹5,000 | Business transactions |
| **Fixed Deposit** | 7.5% | ₹50,000 | Long-term savings |
| **Salary** | 3.5% | ₹0 | Salaried individuals |

## 🔒 Security Features

1. **PAN Masking**: PAN numbers displayed as `AB***4F` in views
2. **Transaction Integrity**: Atomic transfers (all-or-nothing)
3. **Balance Protection**: Minimum balance enforcement
4. **Input Sanitization**: All inputs trimmed and validated
5. **Exception Handling**: Graceful error handling without crashes

## 🎨 Code Quality Highlights

### Design Patterns Used
```java
// Repository Pattern - Data Access Abstraction
public class CustomerRepository {
    public void save(Customer customer) { ... }
    public Optional<Customer> findById(String id) { ... }
}

// Service Layer - Business Logic Encapsulation
public class AccountService {
    public void transfer(String from, String to, double amount) 
        throws InsufficientBalanceException { ... }
}

// Enum for Type Safety
public enum AccountType {
    SAVINGS("Savings Account", 4.0, 10000.0),
    CURRENT("Current Account", 0.0, 5000.0);
}
```

### Exception Hierarchy
```java
// Custom checked exceptions
AccountNotFoundException
InsufficientBalanceException
InvalidAccountException
CustomerNotFoundException
DuplicateCustomerException
```

### Validation Examples
```java
// Email Validation
Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

// Indian Phone Validation (10 digits starting with 6-9)
Pattern.compile("^[6-9]\\d{9}$")

// PAN Validation (Indian format)
Pattern.compile("^[A-Z]{5}[0-9]{4}[A-Z]{1}$")
```

## 📈 Sample Workflow

```
1. Register Customer "Priya Sharma"
   → Customer ID: CUST1732089123456

2. Open Savings Account for CUST1732089123456
   → Initial Deposit: ₹25,000
   → Account Number: SAV173208912340001

3. Deposit ₹10,000 to SAV173208912340001
   → New Balance: ₹35,000

4. Withdraw ₹5,000 from SAV173208912340001
   → New Balance: ₹30,000

5. Open Current Account for same customer
   → Initial Deposit: ₹15,000
   → Account Number: CUR173208912340002

6. Transfer ₹8,000 from Savings to Current
   → Savings Balance: ₹22,000
   → Current Balance: ₹23,000

7. View Transaction History
   → Shows all 5 transactions with timestamps
```

## 🛠️ Extending the System

### Add New Account Type
```java
// In AccountType.java enum
BUSINESS("Business Account", 2.5, 25000.0);
```

### Add New Transaction Type
```java
// In TransactionType.java enum
LOAN_DISBURSEMENT("Loan Disbursement"),
LOAN_REPAYMENT("Loan Repayment");
```

### Add New Report
```java
// In BankingApplication.java
private void monthlyTransactionReport() {
    // Implement logic
}
```

## 📝 Data Persistence

### Storage Format
- **Format**: Java Object Serialization
- **Location**: `data/` directory
- **Files**:
  - `customers.dat`: Customer records
  - `accounts.dat`: Account records
  - `transactions.dat`: Transaction history

### Data Recovery
- Data persists across application restarts
- Automatic file creation on first run
- Graceful handling of corrupted data

## 🐛 Error Handling Examples

```java
// Insufficient Balance
Account balance: ₹15,000
Minimum balance: ₹10,000
Withdrawal attempt: ₹7,000
Result: ❌ Error - Insufficient balance. Available: ₹5,000, Required: ₹7,000

// Duplicate Customer
PAN: ABCDE1234F already registered
Result: ❌ Error - Customer with PAN ABCDE1234F already exists

// Invalid Account Status
Account status: CLOSED
Operation: Deposit
Result: ❌ Error - Account is not active. Status: Closed
```

## 🎓 Learning Outcomes

This project demonstrates:
1. **OOP Principles**: Encapsulation, Inheritance, Polymorphism
2. **Java Collections**: HashMap, ArrayList, Optional
3. **Java Streams**: Filtering, mapping, collecting
4. **Exception Handling**: Try-catch, custom exceptions
5. **File I/O**: Serialization, deserialization
6. **Design Patterns**: Repository, Service Layer
7. **Clean Code**: Naming conventions, code organization
8. **Business Logic**: Banking domain modeling

## 📞 Support & Contribution

For questions or improvements:
- Review the code structure in `src/com/banking/`
- Check exception messages for debugging
- Extend classes following existing patterns

## 📄 License

This project is created for educational and portfolio purposes.

---

**Built with ❤️ using Java | November 2025**
