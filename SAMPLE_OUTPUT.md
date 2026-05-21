# Personal Finance Manager - Sample Output & Walkthroughs

This document shows actual console output from the Personal Finance Manager application.

---

## 🎬 Startup and Login

```
╔════════════════════════════════════════════╗
║  WELCOME TO PERSONAL FINANCE MANAGER       ║
║  Manage Your Money Wisely!                 ║
╚════════════════════════════════════════════╝

Loading sample data...
✓ Sample data loaded successfully!
  Login with username: demo, password: demo123


========== AUTHENTICATION MENU ==========
1. Login
2. Register
3. Exit
Enter your choice: 1

========== LOGIN ==========
Enter username: demo
Enter password: demo123
✓ Login successful! Welcome, demo!
```

---

## 📊 Main Menu Display

```
========== MAIN MENU ==========
1. Add Income
2. Add Expense
3. View Balance
4. View Monthly Report
5. Expense History
6. Search Expenses
7. Edit/Delete Expense
8. Savings Tracker
9. Budget Management
10. Category Breakdown
11. Export Report
12. Logout
Enter your choice: 
```

---

## 💰 Add Income Example

```
========== ADD INCOME ==========
Enter amount: ₹8000
Enter source (Salary/Freelance/Investment/Bonus/Other): Freelance
Enter description: Web Development Project
✓ Income added successfully!

========== MAIN MENU ==========
1. Add Income
2. Add Expense
... [menu continues]
Enter your choice: 
```

---

## 🏪 Add Expense Example

```
========== ADD EXPENSE ==========
Enter amount: ₹2500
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
Enter category number: 3
Enter description: Purchased Summer Clothes
✓ Expense added successfully!

========== MAIN MENU ==========
Enter your choice: 
```

### Budget Exceed Warning
```
========== ADD EXPENSE ==========
Enter amount: ₹45000
Select category:
1. Food
...
Enter category number: 4
Enter description: Annual Property Tax
✓ Expense added successfully!
⚠ WARNING: Your monthly budget limit has been exceeded!
  Budget Limit: ₹50000
  Monthly Expense: ₹51200
```

---

## 💵 View Balance Example

```
========== YOUR BALANCE ==========
Username: demo
Total Income: ₹63000.00
Total Expense: ₹9000.00
Current Balance: ₹54000.00
Status: ✓ You have positive balance

========== MAIN MENU ==========
Enter your choice: 
```

---

## 📈 Monthly Report Example

```
========== VIEW MONTHLY REPORT ==========
1. Current Month
2. Specific Month
Enter your choice: 1

========== MONTHLY REPORT FOR 2024-05 ==========
User: demo
Total Income: ₹63000.00
Total Expense: ₹9000.00
Net Balance: ₹54000.00
Budget Limit: ₹50000.00
Remaining Budget: ₹41000.00

--- Category Wise Breakdown ---
Bills: ₹3000.00
Shopping: ₹2500.00
Travel: ₹1200.00
Food: ₹800.00
Entertainment: ₹500.00
Healthcare: ₹1500.00
Education: ₹500.00

=====================================
```

---

## 📋 Expense History Example

```
========== EXPENSE HISTORY ==========
Total Expenses: 8

ID: 1001 | Amount: ₹800.00 | Category: Food | Date: 19-05-2024 | Budget Limit: No | Description: Grocery Shopping
ID: 1002 | Amount: ₹1200.00 | Category: Travel | Date: 19-05-2024 | Budget Limit: No | Description: Uber and Bus Fare
ID: 1003 | Amount: ₹3000.00 | Category: Bills | Date: 19-05-2024 | Budget Limit: No | Description: Electricity and Internet
ID: 1004 | Amount: ₹2000.00 | Category: Shopping | Date: 19-05-2024 | Budget Limit: No | Description: Clothes and Shoes
ID: 1005 | Amount: ₹500.00 | Category: Entertainment | Date: 19-05-2024 | Budget Limit: No | Description: Movie Tickets
ID: 1006 | Amount: ₹1500.00 | Category: Healthcare | Date: 19-05-2024 | Budget Limit: No | Description: Doctor Consultation
ID: 1007 | Amount: ₹2500.00 | Category: Shopping | Date: 20-05-2024 | Budget Limit: No | Description: Purchased Summer Clothes
ID: 1008 | Amount: ₹8000.00 | Category: Education | Date: 20-05-2024 | Budget Limit: No | Description: Online Course

========== MAIN MENU ==========
Enter your choice: 
```

---

## 🔍 Search Expenses - By Category

```
========== SEARCH EXPENSES ==========
1. Search by Category
2. Search by Date
3. Search by Date Range
Enter your choice: 1
Available categories: 
  - Food
  - Travel
  - Shopping
  - Bills
  - Entertainment
  - Healthcare
  - Education
  - Utilities
  - Other
Enter category: Shopping
Found 2 expense(s):

ID: 1004 | Amount: ₹2000.00 | Category: Shopping | Date: 19-05-2024 | Budget Limit: No | Description: Clothes and Shoes
ID: 1007 | Amount: ₹2500.00 | Category: Shopping | Date: 20-05-2024 | Budget Limit: No | Description: Purchased Summer Clothes

========== MAIN MENU ==========
Enter your choice: 
```

---

## 🔍 Search Expenses - By Date Range

```
========== SEARCH EXPENSES ==========
1. Search by Category
2. Search by Date
3. Search by Date Range
Enter your choice: 3
Enter start date (yyyy-MM-dd): 2024-05-18
Enter end date (yyyy-MM-dd): 2024-05-20
Found 7 expense(s):

ID: 1001 | Amount: ₹800.00 | Category: Food | Date: 19-05-2024 | Budget Limit: No | Description: Grocery Shopping
ID: 1002 | Amount: ₹1200.00 | Category: Travel | Date: 19-05-2024 | Budget Limit: No | Description: Uber and Bus Fare
ID: 1003 | Amount: ₹3000.00 | Category: Bills | Date: 19-05-2024 | Budget Limit: No | Description: Electricity and Internet
ID: 1004 | Amount: ₹2000.00 | Category: Shopping | Date: 19-05-2024 | Budget Limit: No | Description: Clothes and Shoes
ID: 1005 | Amount: ₹500.00 | Category: Entertainment | Date: 19-05-2024 | Budget Limit: No | Description: Movie Tickets
ID: 1006 | Amount: ₹1500.00 | Category: Healthcare | Date: 19-05-2024 | Budget Limit: No | Description: Doctor Consultation
ID: 1007 | Amount: ₹2500.00 | Category: Shopping | Date: 20-05-2024 | Budget Limit: No | Description: Purchased Summer Clothes

========== MAIN MENU ==========
Enter your choice: 
```

---

## ✏️ Edit/Delete Expense

```
========== MANAGE EXPENSES ==========
1. Edit Expense
2. Delete Expense
Enter your choice: 1
Enter expense ID: 1005
Enter new amount: ₹750
Select new category:
1. Food
2. Travel
3. Shopping
4. Bills
5. Entertainment
6. Healthcare
7. Education
8. Utilities
9. Other
Enter category number: 5
Enter new description: Movie Tickets and Popcorn
✓ Expense updated successfully!
```

### Delete Expense
```
========== MANAGE EXPENSES ==========
1. Edit Expense
2. Delete Expense
Enter your choice: 2
Enter expense ID: 1006
✓ Expense deleted successfully!
```

---

## 🎯 Savings Tracker

```
========== SAVINGS TRACKER ==========
1. Set Savings Goal
2. View Savings Progress
Enter your choice: 2
Savings Goal: ₹100000.00
Current Savings: ₹54000.00
Progress: 54.00%
Remaining to save: ₹46000.00

========== MAIN MENU ==========
Enter your choice: 
```

### Savings Goal Achievement
```
========== SAVINGS TRACKER ==========
1. Set Savings Goal
2. View Savings Progress
Enter your choice: 2
Savings Goal: ₹50000.00
Current Savings: ₹54000.00
Progress: 100.00%
✓ Congratulations! You have achieved your savings goal!

========== MAIN MENU ==========
Enter your choice: 
```

---

## 💳 Budget Management

```
========== BUDGET MANAGEMENT ==========
1. Set Monthly Budget Limit
2. View Current Budget Status
Enter your choice: 2
Month: 2024-05
Budget Limit: ₹50000.00
Amount Spent: ₹9000.00
Remaining Budget: ₹41000.00
Budget Used: 18.00%
✓ Within budget limit

========== MAIN MENU ==========
Enter your choice: 
```

### Set Budget Limit
```
========== BUDGET MANAGEMENT ==========
1. Set Monthly Budget Limit
2. View Current Budget Status
Enter your choice: 1
Enter monthly budget limit: ₹60000
✓ Budget limit set successfully!
```

---

## 📊 Category Breakdown

```
========== CATEGORY WISE BREAKDOWN ==========
Total Expenses: ₹9000.00

Bills: ₹3000.00 (33.33%)
Shopping: ₹2500.00 (27.78%)
Travel: ₹1200.00 (13.33%)
Healthcare: ₹1500.00 (16.67%)
Entertainment: ₹750.00 (8.33%)
Food: ₹800.00 (8.89%)
Education: ₹500.00 (5.56%)

========== MAIN MENU ==========
Enter your choice: 
```

---

## 📤 Export Report

```
========== EXPORT REPORT ==========
Report exported successfully to: data/expense_report_demo.csv

========== MAIN MENU ==========
Enter your choice: 
```

### Sample CSV File Content
```csv
Expense ID,Amount,Category,Date,Description,Budget Limit
1001,800.000000,Food,2024-05-19,Grocery Shopping,No
1002,1200.000000,Travel,2024-05-19,Uber and Bus Fare,No
1003,3000.000000,Bills,2024-05-19,Electricity and Internet,No
1004,2000.000000,Shopping,2024-05-19,Clothes and Shoes,No
1005,750.000000,Entertainment,2024-05-19,Movie Tickets and Popcorn,No
1007,2500.000000,Shopping,2024-05-20,Purchased Summer Clothes,No
1008,8000.000000,Education,2024-05-20,Online Course,No
```

---

## 👤 Register New User

```
========== AUTHENTICATION MENU ==========
1. Login
2. Register
3. Exit
Enter your choice: 2

========== REGISTER ==========
Enter new username: john_doe
Enter password: securepass123
✓ Registration successful! Welcome, john_doe!

========== MAIN MENU ==========
1. Add Income
2. Add Expense
...
Enter your choice: 
```

### Invalid Registration
```
========== REGISTER ==========
Enter new username: demo
Enter password: anypassword
✗ Username already exists!

========== AUTHENTICATION MENU ==========
Enter your choice: 
```

---

## 🚪 Logout and Exit

```
========== MAIN MENU ==========
1. Add Income
...
12. Logout
Enter your choice: 12
✓ Logged out successfully!

========== AUTHENTICATION MENU ==========
1. Login
2. Register
3. Exit
Enter your choice: 3

Thank you for using Personal Finance Manager!
```

---

## ⚠️ Error Handling Examples

### Invalid Amount Input
```
========== ADD EXPENSE ==========
Enter amount: ₹abc
Select category:
...
✗ Invalid input! Please enter valid numbers.

========== MAIN MENU ==========
Enter your choice: 
```

### Invalid Menu Choice
```
========== MAIN MENU ==========
1. Add Income
...
Enter your choice: 15
Invalid choice! Please try again.

========== MAIN MENU ==========
Enter your choice: 
```

### Incorrect Login
```
========== LOGIN ==========
Enter username: demo
Enter password: wrongpassword
✗ Incorrect password!

========== AUTHENTICATION MENU ==========
Enter your choice: 
```

### User Not Found
```
========== LOGIN ==========
Enter username: nonexistent
Enter password: anypassword
✗ Username not found!

========== AUTHENTICATION MENU ==========
Enter your choice: 
```

### Invalid Date Format
```
========== SEARCH EXPENSES ==========
Enter start date (yyyy-MM-dd): 2024/05/18
✗ Error: java.time.format.DateTimeParseException
```

---

## 📊 Complete Workflow Example

### Scenario: New User Registration and Transaction

```
========== AUTHENTICATION MENU ==========
1. Login
2. Register
3. Exit
Enter your choice: 2

========== REGISTER ==========
Enter new username: sarah_smith
Enter password: pass1234
✓ Registration successful! Welcome, sarah_smith!

========== MAIN MENU ==========
1. Add Income
...
Enter your choice: 1

========== ADD INCOME ==========
Enter amount: ₹45000
Enter source (Salary/Freelance/Investment/Bonus/Other): Salary
Enter description: Monthly Salary - May 2024
✓ Income added successfully!

========== MAIN MENU ==========
Enter your choice: 2

========== ADD EXPENSE ==========
Enter amount: ₹500
Select category:
1. Food
...
Enter category number: 1
Enter description: Groceries from supermarket
✓ Expense added successfully!

========== MAIN MENU ==========
Enter your choice: 3

========== YOUR BALANCE ==========
Username: sarah_smith
Total Income: ₹45000.00
Total Expense: ₹500.00
Current Balance: ₹44500.00
Status: ✓ You have positive balance

========== MAIN MENU ==========
Enter your choice: 8

========== SAVINGS TRACKER ==========
1. Set Savings Goal
2. View Savings Progress
Enter your choice: 1
Enter savings goal amount: ₹50000
✓ Savings goal set successfully!

========== MAIN MENU ==========
Enter your choice: 8

========== SAVINGS TRACKER ==========
1. Set Savings Goal
2. View Savings Progress
Enter your choice: 2
Savings Goal: ₹50000.00
Current Savings: ₹44500.00
Progress: 89.00%
Remaining to save: ₹5500.00

========== MAIN MENU ==========
Enter your choice: 12
✓ Logged out successfully!
```

---

## 🎯 Key Points from Sample Output

1. ✅ **Clear Menu Structure** - Easy to navigate
2. ✅ **User Feedback** - Confirmation messages with ✓
3. ✅ **Error Handling** - Clear error messages with ✗
4. ✅ **Currency Symbols** - ₹ for Indian Rupee
5. ✅ **Formatted Output** - Organized table-like displays
6. ✅ **Data Validation** - Checks for invalid inputs
7. ✅ **Real-time Calculations** - Balance, percentages, etc.
8. ✅ **Warning Alerts** - Budget exceeded warnings

---

Last Updated: May 2024
