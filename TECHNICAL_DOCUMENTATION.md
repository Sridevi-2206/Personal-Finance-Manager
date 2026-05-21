# Personal Finance Manager - Project Documentation

Complete technical documentation for the Personal Finance Manager application.

---

## 📚 Table of Contents

1. [Architecture Overview](#architecture-overview)
2. [Design Patterns](#design-patterns)
3. [Class Hierarchy](#class-hierarchy)
4. [Data Flow](#data-flow)
5. [API Reference](#api-reference)
6. [Database Schema](#database-schema)
7. [Exception Handling](#exception-handling)
8. [Performance Considerations](#performance-considerations)

---

## 🏛️ Architecture Overview

### MVC Pattern Implementation

The application follows the **Model-View-Controller (MVC)** architectural pattern:

```
┌─────────────────────────────────────────┐
│              MODEL LAYER                 │
├─────────────────────────────────────────┤
│  • User.java                             │
│  • Expense.java                          │
│  • Income.java                           │
│  • FinanceManager.java (Business Logic)  │
│  • FileHandler.java (Data Access)        │
└─────────────────────────────────────────┘
           ↓         ↑
┌─────────────────────────────────────────┐
│              CONTROLLER LAYER            │
├─────────────────────────────────────────┤
│  • Main.java (User Input Processing)    │
└─────────────────────────────────────────┘
           ↓         ↑
┌─────────────────────────────────────────┐
│              VIEW LAYER                  │
├─────────────────────────────────────────┤
│  • Console Output (Text-Based UI)        │
│  • Menu-Driven Interface                 │
└─────────────────────────────────────────┘
```

### Separation of Concerns

**Model Layer**: Handles data representation
- User: Represents user entity with credentials and financial data
- Expense: Represents individual expense transactions
- Income: Represents individual income transactions
- FinanceManager: Encapsulates all business logic

**View Layer**: Presents data to user
- Console-based text interface
- Menu-driven navigation
- Formatted output displays

**Controller Layer**: Manages user interactions
- Input validation and processing
- Exception handling
- Orchestration between model and view

---

## 🎨 Design Patterns

### 1. **Singleton Pattern (Implicit)**
```java
// Single instance of FinanceManager and Scanner throughout application
private static FinanceManager financeManager;
private static Scanner scanner;
```

### 2. **Model-View-Controller (MVC)**
Clear separation of concerns between data, business logic, and UI

### 3. **Factory Pattern (Implicit)**
```java
// Objects created through constructors with proper encapsulation
Expense expense = new Expense(amount, category, date, description);
Income income = new Income(amount, source, date, description);
```

### 4. **Comparable Interface (Strategy Pattern)**
```java
// Sort objects by implementing Comparable interface
public class Expense implements Comparable<Expense> {
    @Override
    public int compareTo(Expense other) {
        return other.date.compareTo(this.date);
    }
}
```

### 5. **Serializable Interface (Persistence)**
```java
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    // Allows potential object serialization
}
```

---

## 🔗 Class Hierarchy

### Class Relationships

```
User
├── Contains: List<Expense>
├── Contains: List<Income>
└── Properties: username, password, totalIncome, totalExpense, savingsGoal

Expense
├── Implements: Serializable
├── Implements: Comparable<Expense>
└── Properties: expenseId, amount, category, date, description, budgetLimit

Income
├── Implements: Serializable
├── Implements: Comparable<Income>
└── Properties: incomeId, amount, source, date, description

FinanceManager
├── Uses: User (current user management)
├── Uses: List<Expense>
├── Uses: List<Income>
└── Methods: Business logic operations

FileHandler
├── Static Methods: Data persistence
├── Uses: File I/O
└── Uses: BufferedReader/BufferedWriter

Main
├── Entry Point: main() method
├── Uses: FinanceManager
├── Uses: FileHandler
└── Methods: Menu and UI logic
```

---

## 🔄 Data Flow

### User Registration Flow
```
User Input (username, password)
    ↓
Main.register()
    ↓
Validation Check
    ↓
Create User Object
    ↓
FileHandler.saveUser()
    ↓
Save to users.txt
    ↓
Auto-login User
    ↓
Set as currentUser
```

### Add Expense Flow
```
User Input (amount, category, description)
    ↓
Main.addExpense()
    ↓
FinanceManager.addExpense()
    ↓
Validation (amount > 0, valid category)
    ↓
Create Expense Object
    ↓
Budget Check
    ↓
Add to User.expenses List
    ↓
Update User.totalExpense
    ↓
FileHandler.saveExpense()
    ↓
Write to expenses.txt
    ↓
Display Confirmation
```

### Generate Report Flow
```
User Request (month)
    ↓
FinanceManager.generateMonthlyReport()
    ↓
Filter Expenses by Month
    ↓
Filter Income by Month
    ↓
Calculate Totals
    ↓
Calculate Category Breakdown
    ↓
Format String Output
    ↓
Display to User
```

---

## 📖 API Reference

### User Class

```java
// Constructor
User(String username, String password)

// Getters
String getUsername()
String getPassword()
double getTotalIncome()
double getTotalExpense()
double getSavingsGoal()
List<Expense> getExpenses()
List<Income> getIncomes()

// Setters
void setUsername(String username)
void setPassword(String password)
void setTotalIncome(double totalIncome)
void setTotalExpense(double totalExpense)
void setSavingsGoal(double savingsGoal)
void setExpenses(List<Expense> expenses)
void setIncomes(List<Income> incomes)

// Methods
double getBalance()
String toString()
```

### Expense Class

```java
// Constructor
Expense(double amount, String category, LocalDate date, String description)

// Getters & Setters
int getExpenseId()
double getAmount() / void setAmount(double)
String getCategory() / void setCategory(String)
LocalDate getDate() / void setDate(LocalDate)
String getDescription() / void setDescription(String)
String getBudgetLimit() / void setBudgetLimit(String)

// Methods
int compareTo(Expense other)
String toString()
String toFileFormat()
```

### Income Class

```java
// Constructor
Income(double amount, String source, LocalDate date, String description)

// Getters & Setters
int getIncomeId()
double getAmount() / void setAmount(double)
String getSource() / void setSource(String)
LocalDate getDate() / void setDate(LocalDate)
String getDescription() / void setDescription(String)

// Methods
int compareTo(Income other)
String toString()
String toFileFormat()
```

### FinanceManager Class

```java
// Constructor
FinanceManager()

// User Management
void setCurrentUser(User user)
User getCurrentUser()

// Income Operations
void addIncome(double amount, String source, String description) throws Exception
List<Income> getIncomeHistory()
double getMonthlyIncome(YearMonth month)

// Expense Operations
void addExpense(double amount, String category, String description) throws Exception
void editExpense(int expenseId, double newAmount, String newCategory, String newDescription) throws Exception
void deleteExpense(int expenseId) throws Exception
List<Expense> getExpenseHistory()
List<Expense> getMonthlyExpenses(YearMonth month)
double getMonthlyExpense(YearMonth month)

// Search & Filter
List<Expense> searchByCategory(String category)
List<Expense> searchByDate(LocalDate date)
List<Expense> searchByDateRange(LocalDate startDate, LocalDate endDate)

// Budget Management
void setMonthlyBudgetLimit(double limit) throws Exception
double getMonthlyBudgetLimit()
boolean isMonthlyBudgetExceeded()
double getRemainingBudget()

// Savings Management
void setSavingsGoal(double goal) throws Exception
double getSavingsProgress()
boolean isSavingsGoalAchieved()

// Analysis & Reporting
String[] getExpenseCategories()
Map<String, Double> getCategoryWiseBreakdown()
String generateMonthlyReport(YearMonth month)
double getBalance()

// Utility
private boolean isValidCategory(String category)
```

### FileHandler Class

```java
// Static Methods

// File Initialization
static void initializeFiles()

// User Management
static void saveUser(User user)
static Map<String, String> loadUsers()
static boolean userExists(String username)

// Expense Management
static void saveExpense(String username, Expense expense)
static List<Expense> loadExpenses(String username)
static void deleteExpense(String username, int expenseId)

// Income Management
static void saveIncome(String username, Income income)
static List<Income> loadIncomes(String username)

// Reporting
static void exportExpensesReport(String username, List<Expense> expenses)
```

---

## 💾 Database Schema

### File: users.txt
```
Format: username,password
Example:
demo,demo123
john_doe,securepass123
sarah_smith,pass1234
```

### File: expenses.txt
```
Format: username|expenseId,amount,category,date,description,budgetLimit
Example:
demo|1001,800.000000,Food,2024-05-19,Grocery Shopping,No
demo|1002,1200.000000,Travel,2024-05-19,Uber Rides,No
john_doe|1003,500.000000,Entertainment,2024-05-20,Movie,Yes
```

### File: income.txt
```
Format: username|incomeId,amount,source,date,description
Example:
demo|2001,50000.000000,Salary,2024-05-19,Monthly Salary
demo|2002,5000.000000,Freelance,2024-05-19,Web Development
john_doe|2003,40000.000000,Salary,2024-05-20,May Salary
```

### File: expense_report_{username}.csv
```
Format: CSV with headers
Example:
Expense ID,Amount,Category,Date,Description,Budget Limit
1001,800.000000,Food,2024-05-19,Grocery Shopping,No
1002,1200.000000,Travel,2024-05-19,Uber Rides,No
1003,3000.000000,Bills,2024-05-19,Electricity,No
```

---

## ⚠️ Exception Handling

### Exception Types

#### 1. NumberFormatException
```java
try {
    double amount = Double.parseDouble(scanner.nextLine());
} catch (NumberFormatException e) {
    System.out.println("✗ Invalid input! Please enter a valid number.");
}
```
**When**: User enters non-numeric value for amounts
**Handling**: Display error message, return to menu

#### 2. IOException
```java
try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
    // File reading
} catch (IOException e) {
    System.err.println("Error loading users: " + e.getMessage());
}
```
**When**: File operations fail
**Handling**: Log error, continue operation

#### 3. DateTimeParseException
```java
try {
    LocalDate date = LocalDate.parse(scanner.nextLine());
} catch (Exception e) {
    System.out.println("✗ Error: " + e.getMessage());
}
```
**When**: Invalid date format
**Handling**: Display error message

#### 4. Custom Business Logic Exceptions
```java
public void addExpense(double amount, String category, String description) throws Exception {
    if (amount <= 0) {
        throw new Exception("Expense amount must be positive!");
    }
    if (!isValidCategory(category)) {
        throw new Exception("Invalid category!");
    }
    if (currentUser == null) {
        throw new Exception("No user logged in!");
    }
}
```
**When**: Business logic violations
**Handling**: Catch and display meaningful message

### Exception Handling Strategy

1. **Input Validation** - Check before processing
2. **Try-Catch Blocks** - Wrap risky operations
3. **Meaningful Messages** - Help users understand errors
4. **Graceful Degradation** - Continue on non-critical errors
5. **Logging** - Error logs for debugging

---

## ⚡ Performance Considerations

### 1. **Time Complexity**

| Operation | Method | Complexity |
|-----------|--------|-----------|
| Add Expense | addExpense() | O(1) |
| Search by Category | searchByCategory() | O(n) |
| Search by Date | searchByDate() | O(n) |
| Get Balance | getBalance() | O(1) |
| Generate Report | generateMonthlyReport() | O(n) |
| Load User | login() | O(m) |

where n = number of expenses/incomes, m = number of users

### 2. **Space Complexity**

```java
// Per User Complexity
User: O(1)                    // Fixed object size
Expenses List: O(n)           // n = number of expenses
Income List: O(m)             // m = number of incomes
Total Per User: O(n + m)
```

### 3. **Optimization Tips**

```java
// Use Stream API for filtering (O(n) but optimized)
currentUser.getExpenses().stream()
    .filter(e -> e.getCategory().equalsIgnoreCase(category))
    .collect(Collectors.toList())

// Use HashMap for user lookup (O(1) average)
Map<String, String> registeredUsers = new HashMap<>();
registeredUsers.containsKey(username);  // O(1) lookup

// Sort comparatively (O(n log n))
expenses.sort(Comparator.naturalOrder());
```

### 4. **Memory Management**

- **ArrayList**: Automatically resizes, good for frequent additions
- **HashMap**: Efficient for user lookups
- **LocalDate**: Immutable, thread-safe
- **Scanner**: Single instance, reused throughout

### 5. **File I/O Optimization**

```java
// Buffered I/O reduces system calls
BufferedReader reader = new BufferedReader(new FileReader(file));  // Faster
BufferedWriter writer = new BufferedWriter(new FileWriter(file));  // Faster
```

---

## 🔐 Data Validation Rules

### Amount Validation
```java
if (amount <= 0) {
    throw new Exception("Amount must be positive!");
}
```

### Category Validation
```java
private boolean isValidCategory(String category) {
    for (String cat : EXPENSE_CATEGORIES) {
        if (cat.equalsIgnoreCase(category)) {
            return true;
        }
    }
    return false;
}
```

### Username Validation
```java
if (registeredUsers.containsKey(username)) {
    System.out.println("✗ Username already exists!");
    return;
}
```

### Password Validation
```java
if (password.length() < 4) {
    System.out.println("✗ Password must be at least 4 characters long!");
    return;
}
```

### Date Validation
```java
LocalDate date = LocalDate.parse(dateString);  // Throws exception if invalid
```

---

## 🧪 Testing Recommendations

### Unit Testing Areas

1. **User Class**
   - Constructor initialization
   - Getter/Setter functionality
   - Balance calculation

2. **Expense Class**
   - Object creation
   - Comparison (sorting)
   - File format conversion

3. **FinanceManager Class**
   - Add income/expense
   - Search operations
   - Report generation
   - Budget checking

4. **FileHandler Class**
   - File creation
   - Data persistence
   - Data loading

### Integration Testing Areas

1. Registration flow
2. Login flow
3. Add and retrieve expense
4. Monthly report generation
5. Search and filter

### System Testing

1. Complete user workflow
2. Error handling
3. Data persistence across sessions
4. Budget warnings

---

## 📊 Data Type Choices

| Field | Type | Reason |
|-------|------|--------|
| amount | double | Supports decimal values (rupees with paise) |
| username | String | Text-based identifier |
| expenseId | int | Sufficient range, auto-increment |
| date | LocalDate | Java 8+ standard, immutable |
| expenses | ArrayList | Dynamic sizing, frequent additions |
| users | HashMap | O(1) lookup performance |

---

## 🎯 Future Architecture Improvements

1. **Database Layer**
   ```
   Replace FileHandler with:
   - JDBC for MySQL
   - JPA/Hibernate for ORM
   ```

2. **Service Layer**
   ```
   Add intermediate layer:
   UserService
   ExpenseService
   IncomeService
   ```

3. **Repository Pattern**
   ```
   UserRepository
   ExpenseRepository
   IncomeRepository
   ```

4. **Dependency Injection**
   ```
   Use Spring Framework
   @Autowired for dependencies
   ```

5. **MVC Framework**
   ```
   Use Spring MVC or Jakarta EE
   Controllers for HTTP requests
   Views for web interface
   ```

---

## 📚 Code Quality Metrics

- **Code Reusability**: High (utility methods in FinanceManager)
- **Maintainability**: High (clear separation of concerns)
- **Extensibility**: High (easy to add new features)
- **Testability**: Medium (good encapsulation)
- **Documentation**: High (comprehensive comments)

---

## 🔗 Dependencies

```java
// Java Standard Library
import java.io.*;           // File handling
import java.time.*;         // Date/Time
import java.util.*;         // Collections
import java.util.stream.*;  // Stream API
import java.util.stream.Collectors;

// No external dependencies required!
// Pure Java solution using standard library
```

---

Last Updated: May 2024
Version: 1.0
