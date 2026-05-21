# Personal Finance Manager

A complete Java-based console application for managing personal income, expenses, savings, and budgets efficiently.

## 📋 Project Overview

The **Personal Finance Manager** is a comprehensive financial management tool built with Core Java. It helps users track their income and expenses, manage budgets, set savings goals, and analyze their spending patterns through monthly reports and category-wise breakdowns.

### Key Features

1. ✅ **User Registration & Login** - Secure user authentication with persistent storage
2. ✅ **Add Income** - Record multiple income sources (Salary, Freelance, Investment, Bonus, etc.)
3. ✅ **Add Expense** - Log expenses with categorization
4. ✅ **Expense Categories** - Food, Travel, Shopping, Bills, Entertainment, Healthcare, Education, Utilities, Other
5. ✅ **View Balance** - Real-time balance calculation
6. ✅ **Monthly Reports** - Comprehensive month-wise financial summaries
7. ✅ **Expense History** - Complete transaction history sorted by date
8. ✅ **Search Functionality** - Search by category, date, or date range
9. ✅ **Edit/Delete Expenses** - Modify or remove transactions
10. ✅ **Savings Tracker** - Set and monitor savings goals
11. ✅ **Budget Limit Warning** - Alert when spending exceeds budget
12. ✅ **Category Breakdown** - Analyze spending by category with percentages
13. ✅ **Export Reports** - Export expense reports to CSV format

## 🏗️ Project Structure

```
PersonalFinanceManager/
├── src/
│   └── com/financialmanager/
│       ├── Main.java                 # Entry point with menu-driven interface
│       ├── User.java                 # User model class
│       ├── Expense.java              # Expense model class
│       ├── Income.java               # Income model class
│       ├── FinanceManager.java       # Business logic & core operations
│       └── FileHandler.java          # File I/O operations
├── data/
│   ├── users.txt                     # User credentials storage
│   ├── expenses.txt                  # Expenses database
│   └── income.txt                    # Income database
├── README.md                         # Project documentation
└── .gitignore                        # Git ignore file
```

## 💻 Technology Stack

- **Language**: Java (Core Java)
- **IDE**: Visual Studio Code
- **Data Storage**: Text files (CSV format)
- **Architecture**: MVC (Model-View-Controller) pattern
- **Collections**: ArrayList, HashMap, List
- **Date & Time**: Java 8+ LocalDate, YearMonth
- **Exception Handling**: Custom and built-in exceptions

## 📦 Class Details

### 1. **User.java**
Represents a user with login credentials and financial data.
```java
- username: String
- password: String
- totalIncome: double
- totalExpense: double
- savingsGoal: double
- expenses: List<Expense>
- incomes: List<Income>
```

### 2. **Expense.java**
Represents a single expense transaction.
```java
- expenseId: int (auto-generated)
- amount: double
- category: String
- date: LocalDate
- description: String
- budgetLimit: String
```

### 3. **Income.java**
Represents a single income transaction.
```java
- incomeId: int (auto-generated)
- amount: double
- source: String
- date: LocalDate
- description: String
```

### 4. **FinanceManager.java**
Core business logic for financial operations.
- Methods for adding/editing/deleting expenses and income
- Budget management and tracking
- Search and filter operations
- Report generation
- Category-wise analysis

### 5. **FileHandler.java**
Manages persistent data storage.
- User credential management
- Expense and income data persistence
- File initialization
- CSV export functionality

### 6. **Main.java**
Entry point with complete menu-driven interface.
- Authentication menu (Login/Register)
- Main application menu
- All feature implementations
- User interaction handling

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Visual Studio Code with Extension Pack for Java
- Git (optional)

### Installation & Setup

#### Step 1: Install Java JDK
1. Download JDK 11 or later from [Oracle](https://www.oracle.com/java/technologies/javase-downloads.html) or [OpenJDK](https://adoptium.net/)
2. Install and set JAVA_HOME environment variable
3. Verify installation:
   ```bash
   java -version
   javac -version
   ```

#### Step 2: Set Up VS Code
1. Open Visual Studio Code
2. Install the following extensions:
   - **Extension Pack for Java** (by Microsoft)
   - **Code Runner** (optional, for quick execution)

#### Step 3: Open Project
1. Open the project folder in VS Code:
   ```bash
   File → Open Folder → Select "Personal Finance Manager" folder
   ```

#### Step 4: Compile Project
VS Code's Java extension will auto-compile on save, or you can manually compile:
```bash
cd src
javac com/financialmanager/*.java
```

#### Step 5: Run Application
```bash
cd src
java com.financialmanager.Main
```

Or use VS Code's Run button in the Main.java file.

## 📖 Usage Guide

### Login/Register
```
========== AUTHENTICATION MENU ==========
1. Login
2. Register
3. Exit

Enter your choice: 1
Enter username: demo
Enter password: demo123
✓ Login successful! Welcome, demo!
```

### Default Sample Account
- **Username**: demo
- **Password**: demo123
- **Pre-loaded with sample data**

### Main Menu Options

```
========== MAIN MENU ==========
1. Add Income          - Record new income from various sources
2. Add Expense         - Log new expense with category
3. View Balance        - Check current financial balance
4. View Monthly Report - Generate comprehensive monthly report
5. Expense History     - View all expenses sorted by date
6. Search Expenses     - Find expenses by category/date
7. Edit/Delete Expense - Modify or remove transactions
8. Savings Tracker     - Set and monitor savings goals
9. Budget Management   - Set budget limits and check status
10. Category Breakdown  - Analyze spending by category
11. Export Report      - Export expenses to CSV
12. Logout             - Log out from current account
```

## 📊 Sample Output

### Adding Expense
```
========== ADD EXPENSE ==========
Enter amount: ₹2000
Select category:
1. Food
2. Travel
3. Shopping
4. Bills
5. Entertainment
6. Healthcare
7. Education
8. Utilities
9. Other
Enter category number: 4
Enter description: Monthly Electricity Bill
✓ Expense added successfully!
```

### Viewing Balance
```
========== YOUR BALANCE ==========
Username: demo
Total Income: ₹55000.00
Total Expense: ₹9000.00
Current Balance: ₹46000.00
Status: ✓ You have positive balance
```

### Monthly Report
```
========== MONTHLY REPORT FOR 2024-05 ==========
User: demo
Total Income: ₹55000.00
Total Expense: ₹9000.00
Net Balance: ₹46000.00
Budget Limit: ₹50000.00
Remaining Budget: ₹41000.00

--- Category Wise Breakdown ---
Bills: ₹3000.00
Shopping: ₹2000.00
Travel: ₹1200.00
Food: ₹800.00
Entertainment: ₹500.00
Healthcare: ₹1500.00
```

## 🔑 Key Functionalities

### 1. User Management
- User registration with password validation
- Secure login system
- Data persistence per user

### 2. Financial Tracking
- Income tracking with multiple sources
- Expense categorization
- Real-time balance calculation
- Auto-increment IDs for transactions

### 3. Search & Filter
- Search by expense category
- Search by specific date
- Search by date range
- Sorted results for easy analysis

### 4. Budget Management
- Set monthly budget limits
- Track spending against budget
- Budget exceed warnings
- Remaining budget calculation

### 5. Savings Goal
- Set customizable savings goals
- Track savings progress
- Progress percentage calculation
- Goal achievement notifications

### 6. Reports & Analytics
- Monthly financial summaries
- Category-wise expense breakdown
- Percentage-based analysis
- CSV export functionality

## 💾 Data Storage

All data is stored in text files using CSV format for easy backup and portability:

### users.txt
```
username1,password1
username2,password2
```

### expenses.txt
```
username|1001,2000.000000,Bills,2024-05-19,Monthly Bill,No
username|1002,500.000000,Entertainment,2024-05-19,Movie,No
```

### income.txt
```
username|2001,50000.000000,Salary,2024-05-19,Monthly Salary
username|2002,5000.000000,Freelance,2024-05-19,Web Project
```

## 🔐 Security Features

- Password-protected user accounts
- User-specific data isolation
- Secure file handling
- Exception handling throughout
- Input validation

## 🎯 Object-Oriented Programming Concepts Used

1. **Encapsulation** - Getters/Setters for data hiding
2. **Inheritance** - Serializable interface implementation
3. **Polymorphism** - Comparable interface (compareTo method)
4. **Abstraction** - Separate concerns (User, Expense, Income, FinanceManager, FileHandler)
5. **Collections** - ArrayList, HashMap, List usage
6. **Composition** - User contains Expense and Income lists

## ✨ Exception Handling

The application includes comprehensive exception handling:
- NumberFormatException for invalid inputs
- IOException for file operations
- Custom exceptions for business logic
- Null pointer checks

## 🚀 Future Enhancements

### Optional Advanced Features

1. **Swing GUI**
   - Visual interface instead of console
   - Forms for data entry
   - Charts for visualization

2. **MySQL Database**
   - JDBC connectivity
   - Scalable data storage
   - Advanced queries

3. **Enhanced Reporting**
   - PDF export
   - Charts and graphs
   - Year-on-year comparison

4. **Advanced Analytics**
   - Expense trends
   - Spending predictions
   - Financial health score

5. **Cloud Backup**
   - Cloud storage integration
   - Data synchronization
   - Multi-device access

## 🐛 Troubleshooting

### Issue: "No main manifest attribute"
**Solution**: Run from src directory with full class path

### Issue: "FileNotFound Exception"
**Solution**: Ensure data/ directory exists in the working directory

### Issue: "Cannot find symbol" errors
**Solution**: Make sure all Java files are compiled in correct package structure

### Issue: "StringIndexOutOfBoundsException" in FileHandler
**Solution**: Check data file format, ensure proper CSV formatting

## 📝 Code Quality

- **Clean Code**: Follows Java naming conventions
- **Comments**: Detailed comments for all methods
- **Modularity**: Separated concerns with different classes
- **Reusability**: Utility methods and collections
- **Error Handling**: Comprehensive exception handling

## 📄 Sample Data

The application comes with sample data:
- **Username**: demo
- **Password**: demo123
- **Sample Income**: ₹55,000 (Salary + Freelance)
- **Sample Expenses**: ₹9,000 across various categories
- **Sample Savings Goal**: ₹100,000

## 🤝 Contributing

This is a educational project suitable for:
- College mini-projects
- Portfolio development
- Learning Java concepts
- Interview preparation

## 📜 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

Created as a comprehensive Java learning project demonstrating:
- Core Java concepts
- Object-Oriented Programming
- File handling and persistence
- Menu-driven application design
- Business logic implementation

## 📞 Support

For issues or questions:
1. Check the troubleshooting section
2. Review the code comments
3. Verify data file format
4. Ensure Java version compatibility

---

**Happy Financial Management! 💰**

Version: 1.0
Last Updated: May 2024
