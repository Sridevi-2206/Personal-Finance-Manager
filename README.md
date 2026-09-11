# Personal Finance Manager

A desktop Java application to track income, expenses, and monthly category
budgets — built with plain Java + Swing. No database installation needed:
all data is stored in simple CSV files under `data/`, so the app runs
immediately after cloning.

## Features
- Add / delete income and expense transactions with category, amount, date, and note
- Dashboard with total balance, this month's income/expense, and a bar chart of spending by category
- Set a monthly spending limit per category and get an "OVER BUDGET" flag when exceeded
- Data persists automatically between runs (CSV files, no setup required)

## Tech Stack
- Java 17 (Swing for the UI)
- Maven for building
- No external dependencies

## Project Structure
```
com.financemanager
 ├── model/      -> Transaction, TransactionType, Budget
 ├── storage/    -> CsvStorage (reads/writes data/*.csv)
 ├── service/    -> TransactionService, BudgetService (business logic)
 ├── ui/         -> MainFrame, DashboardPanel, TransactionsPanel, BudgetsPanel
 └── Main.java   -> entry point
```

## How to Run

### Option 1: Using Maven (recommended)
Make sure you have Java 17+ and Maven installed, then from the project root:

```bash
mvn clean package
java -jar target/personal-finance-manager.jar
```

### Option 2: Using plain javac (no Maven needed)
From the project root:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.financemanager.Main
```

On Windows (PowerShell), replace the second command with:
```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
```

## Notes
- The app creates a `data/` folder with `transactions.csv` and `budgets.csv`
  automatically on first run — you don't need to set anything up.
- Dates must be entered as `yyyy-MM-dd` (e.g. `2026-09-11`).
- Months for budgets must be entered as `yyyy-MM` (e.g. `2026-09`).

## Possible Extensions (good talking points for interviews)
- Recurring transactions (e.g. rent every month)
- Export transactions to CSV/PDF report
- Multi-user login
- Switch storage layer to SQLite/MySQL via JDBC (the `CsvStorage` class is
  isolated behind simple methods, so swapping it for a database-backed
  implementation wouldn't require touching the UI or service layers)
