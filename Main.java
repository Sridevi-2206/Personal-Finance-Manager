package com.financialmanager;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

/**
 * Main class - Entry point of Personal Finance Manager application
 * Provides menu-driven console interface for all operations
 */
public class Main {
    
    private static FinanceManager financeManager;
    private static Map<String, String> registeredUsers;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        // Initialize file handling
        FileHandler.initializeFiles();
        
        // Initialize components
        financeManager = new FinanceManager();
        registeredUsers = FileHandler.loadUsers();
        scanner = new Scanner(System.in);
        
        // Load sample data if no users exist
        if (registeredUsers.isEmpty()) {
            loadSampleData();
        }
        
        // Start application
        displayWelcomeScreen();
        mainLoop();
        
        scanner.close();
    }
    
    /**
     * Display welcome screen
     */
    private static void displayWelcomeScreen() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  WELCOME TO PERSONAL FINANCE MANAGER       ║");
        System.out.println("║  Manage Your Money Wisely!                 ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();
    }
    
    /**
     * Main application loop
     */
    private static void mainLoop() {
        boolean exit = false;
        
        while (!exit) {
            if (financeManager.getCurrentUser() == null) {
                displayAuthMenu();
            } else {
                displayMainMenu();
            }
        }
    }
    
    /**
     * Display authentication menu (Login/Register)
     */
    private static void displayAuthMenu() {
        System.out.println("\n========== AUTHENTICATION MENU ==========");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    register();
                    break;
                case 3:
                    System.out.println("\nThank you for using Personal Finance Manager!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }
    
    /**
     * Login user
     */
    private static void login() {
        System.out.println("\n========== LOGIN ==========");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        if (registeredUsers.containsKey(username)) {
            if (registeredUsers.get(username).equals(password)) {
                // Create user object and load data
                User user = new User(username, password);
                user.setExpenses(FileHandler.loadExpenses(username));
                user.setIncomes(FileHandler.loadIncomes(username));
                
                // Calculate totals
                double totalIncome = user.getIncomes().stream().mapToDouble(Income::getAmount).sum();
                double totalExpense = user.getExpenses().stream().mapToDouble(Expense::getAmount).sum();
                user.setTotalIncome(totalIncome);
                user.setTotalExpense(totalExpense);
                
                financeManager.setCurrentUser(user);
                System.out.println("✓ Login successful! Welcome, " + username + "!");
            } else {
                System.out.println("✗ Incorrect password!");
            }
        } else {
            System.out.println("✗ Username not found!");
        }
    }
    
    /**
     * Register new user
     */
    private static void register() {
        System.out.println("\n========== REGISTER ==========");
        System.out.print("Enter new username: ");
        String username = scanner.nextLine().trim();
        
        if (registeredUsers.containsKey(username)) {
            System.out.println("✗ Username already exists!");
            return;
        }
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        if (password.length() < 4) {
            System.out.println("✗ Password must be at least 4 characters long!");
            return;
        }
        
        // Save new user
        User newUser = new User(username, password);
        FileHandler.saveUser(newUser);
        registeredUsers.put(username, password);
        
        // Auto-login new user
        financeManager.setCurrentUser(newUser);
        System.out.println("✓ Registration successful! Welcome, " + username + "!");
    }
    
    /**
     * Display main menu after login
     */
    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add Income");
        System.out.println("2. Add Expense");
        System.out.println("3. View Balance");
        System.out.println("4. View Monthly Report");
        System.out.println("5. Expense History");
        System.out.println("6. Search Expenses");
        System.out.println("7. Edit/Delete Expense");
        System.out.println("8. Savings Tracker");
        System.out.println("9. Budget Management");
        System.out.println("10. Category Breakdown");
        System.out.println("11. Export Report");
        System.out.println("12. Logout");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    addIncome();
                    break;
                case 2:
                    addExpense();
                    break;
                case 3:
                    viewBalance();
                    break;
                case 4:
                    viewMonthlyReport();
                    break;
                case 5:
                    viewExpenseHistory();
                    break;
                case 6:
                    searchExpenses();
                    break;
                case 7:
                    editOrDeleteExpense();
                    break;
                case 8:
                    savingsTracker();
                    break;
                case 9:
                    budgetManagement();
                    break;
                case 10:
                    categoryBreakdown();
                    break;
                case 11:
                    exportReport();
                    break;
                case 12:
                    financeManager.setCurrentUser(null);
                    System.out.println("✓ Logged out successfully!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }
    
    /**
     * Add income
     */
    private static void addIncome() {
        System.out.println("\n========== ADD INCOME ==========");
        try {
            System.out.print("Enter amount: ₹");
            double amount = Double.parseDouble(scanner.nextLine());
            
            System.out.print("Enter source (Salary/Freelance/Investment/Bonus/Other): ");
            String source = scanner.nextLine().trim();
            
            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();
            
            financeManager.addIncome(amount, source, description);
            System.out.println("✓ Income added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid amount! Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Add expense
     */
    private static void addExpense() {
        System.out.println("\n========== ADD EXPENSE ==========");
        try {
            System.out.print("Enter amount: ₹");
            double amount = Double.parseDouble(scanner.nextLine());
            
            System.out.println("Select category:");
            String[] categories = financeManager.getExpenseCategories();
            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }
            System.out.print("Enter category number: ");
            int categoryIndex = Integer.parseInt(scanner.nextLine()) - 1;
            
            if (categoryIndex < 0 || categoryIndex >= categories.length) {
                System.out.println("✗ Invalid category!");
                return;
            }
            
            String category = categories[categoryIndex];
            
            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();
            
            financeManager.addExpense(amount, category, description);
            
            // Check if budget is exceeded
            if (financeManager.isMonthlyBudgetExceeded()) {
                System.out.println("⚠ WARNING: Your monthly budget limit has been exceeded!");
                System.out.println("  Budget Limit: ₹" + financeManager.getMonthlyBudgetLimit());
                System.out.println("  Monthly Expense: ₹" + financeManager.getMonthlyExpense(YearMonth.now()));
            }
            
            System.out.println("✓ Expense added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter valid numbers.");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * View balance
     */
    private static void viewBalance() {
        System.out.println("\n========== YOUR BALANCE ==========");
        User user = financeManager.getCurrentUser();
        System.out.println(String.format("Username: %s", user.getUsername()));
        System.out.println(String.format("Total Income: ₹%.2f", user.getTotalIncome()));
        System.out.println(String.format("Total Expense: ₹%.2f", user.getTotalExpense()));
        System.out.println(String.format("Current Balance: ₹%.2f", financeManager.getBalance()));
        
        if (financeManager.getBalance() > 0) {
            System.out.println("Status: ✓ You have positive balance");
        } else if (financeManager.getBalance() < 0) {
            System.out.println("Status: ⚠ You are in deficit");
        } else {
            System.out.println("Status: Your balance is zero");
        }
    }
    
    /**
     * View monthly report
     */
    private static void viewMonthlyReport() {
        System.out.println("\n========== VIEW MONTHLY REPORT ==========");
        System.out.println("1. Current Month");
        System.out.println("2. Specific Month");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            YearMonth month;
            
            if (choice == 1) {
                month = YearMonth.now();
            } else if (choice == 2) {
                System.out.print("Enter year (YYYY): ");
                int year = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter month (1-12): ");
                int monthVal = Integer.parseInt(scanner.nextLine());
                month = YearMonth.of(year, monthVal);
            } else {
                System.out.println("Invalid choice!");
                return;
            }
            
            System.out.println(financeManager.generateMonthlyReport(month));
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * View expense history
     */
    private static void viewExpenseHistory() {
        System.out.println("\n========== EXPENSE HISTORY ==========");
        List<Expense> expenses = financeManager.getExpenseHistory();
        
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded!");
        } else {
            System.out.println(String.format("Total Expenses: %d\n", expenses.size()));
            for (Expense expense : expenses) {
                System.out.println(expense);
            }
        }
    }
    
    /**
     * Search expenses
     */
    private static void searchExpenses() {
        System.out.println("\n========== SEARCH EXPENSES ==========");
        System.out.println("1. Search by Category");
        System.out.println("2. Search by Date");
        System.out.println("3. Search by Date Range");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            List<Expense> results = new ArrayList<>();
            
            switch (choice) {
                case 1:
                    System.out.println("Available categories: ");
                    for (String cat : financeManager.getExpenseCategories()) {
                        System.out.println("  - " + cat);
                    }
                    System.out.print("Enter category: ");
                    String category = scanner.nextLine().trim();
                    results = financeManager.searchByCategory(category);
                    break;
                    
                case 2:
                    System.out.print("Enter date (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());
                    results = financeManager.searchByDate(date);
                    break;
                    
                case 3:
                    System.out.print("Enter start date (yyyy-MM-dd): ");
                    LocalDate startDate = LocalDate.parse(scanner.nextLine());
                    System.out.print("Enter end date (yyyy-MM-dd): ");
                    LocalDate endDate = LocalDate.parse(scanner.nextLine());
                    results = financeManager.searchByDateRange(startDate, endDate);
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
                    return;
            }
            
            if (results.isEmpty()) {
                System.out.println("No expenses found matching your criteria!");
            } else {
                System.out.println(String.format("Found %d expense(s):\n", results.size()));
                for (Expense expense : results) {
                    System.out.println(expense);
                }
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Edit or delete expense
     */
    private static void editOrDeleteExpense() {
        System.out.println("\n========== MANAGE EXPENSES ==========");
        System.out.println("1. Edit Expense");
        System.out.println("2. Delete Expense");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter expense ID: ");
            int expenseId = Integer.parseInt(scanner.nextLine());
            
            if (choice == 1) {
                System.out.print("Enter new amount: ₹");
                double newAmount = Double.parseDouble(scanner.nextLine());
                
                System.out.println("Select new category:");
                String[] categories = financeManager.getExpenseCategories();
                for (int i = 0; i < categories.length; i++) {
                    System.out.println((i + 1) + ". " + categories[i]);
                }
                System.out.print("Enter category number: ");
                int categoryIndex = Integer.parseInt(scanner.nextLine()) - 1;
                String newCategory = categories[categoryIndex];
                
                System.out.print("Enter new description: ");
                String newDescription = scanner.nextLine().trim();
                
                financeManager.editExpense(expenseId, newAmount, newCategory, newDescription);
                System.out.println("✓ Expense updated successfully!");
            } else if (choice == 2) {
                financeManager.deleteExpense(expenseId);
                System.out.println("✓ Expense deleted successfully!");
            } else {
                System.out.println("Invalid choice!");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Savings tracker
     */
    private static void savingsTracker() {
        System.out.println("\n========== SAVINGS TRACKER ==========");
        System.out.println("1. Set Savings Goal");
        System.out.println("2. View Savings Progress");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            if (choice == 1) {
                System.out.print("Enter savings goal amount: ₹");
                double goal = Double.parseDouble(scanner.nextLine());
                financeManager.setSavingsGoal(goal);
                System.out.println("✓ Savings goal set successfully!");
            } else if (choice == 2) {
                double goal = financeManager.getCurrentUser().getSavingsGoal();
                double progress = financeManager.getSavingsProgress();
                
                System.out.println(String.format("Savings Goal: ₹%.2f", goal));
                System.out.println(String.format("Current Savings: ₹%.2f", progress));
                
                if (goal > 0) {
                    double percentage = (progress / goal) * 100;
                    System.out.println(String.format("Progress: %.2f%%", Math.min(percentage, 100)));
                    
                    if (financeManager.isSavingsGoalAchieved()) {
                        System.out.println("✓ Congratulations! You have achieved your savings goal!");
                    } else {
                        System.out.println(String.format("Remaining to save: ₹%.2f", goal - progress));
                    }
                } else {
                    System.out.println("No savings goal set yet!");
                }
            } else {
                System.out.println("Invalid choice!");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Budget management
     */
    private static void budgetManagement() {
        System.out.println("\n========== BUDGET MANAGEMENT ==========");
        System.out.println("1. Set Monthly Budget Limit");
        System.out.println("2. View Current Budget Status");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            if (choice == 1) {
                System.out.print("Enter monthly budget limit: ₹");
                double limit = Double.parseDouble(scanner.nextLine());
                financeManager.setMonthlyBudgetLimit(limit);
                System.out.println("✓ Budget limit set successfully!");
            } else if (choice == 2) {
                YearMonth currentMonth = YearMonth.now();
                double budget = financeManager.getMonthlyBudgetLimit();
                double spent = financeManager.getMonthlyExpense(currentMonth);
                double remaining = financeManager.getRemainingBudget();
                
                System.out.println(String.format("Month: %s", currentMonth));
                System.out.println(String.format("Budget Limit: ₹%.2f", budget));
                System.out.println(String.format("Amount Spent: ₹%.2f", spent));
                System.out.println(String.format("Remaining Budget: ₹%.2f", remaining));
                
                double percentage = (spent / budget) * 100;
                System.out.println(String.format("Budget Used: %.2f%%", percentage));
                
                if (financeManager.isMonthlyBudgetExceeded()) {
                    System.out.println("⚠ WARNING: Budget exceeded!");
                    System.out.println(String.format("Exceeded by: ₹%.2f", spent - budget));
                } else {
                    System.out.println("✓ Within budget limit");
                }
            } else {
                System.out.println("Invalid choice!");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Category breakdown
     */
    private static void categoryBreakdown() {
        System.out.println("\n========== CATEGORY WISE BREAKDOWN ==========");
        Map<String, Double> breakdown = financeManager.getCategoryWiseBreakdown();
        
        if (breakdown.isEmpty()) {
            System.out.println("No expenses recorded!");
        } else {
            double total = breakdown.values().stream().mapToDouble(Double::doubleValue).sum();
            System.out.println(String.format("Total Expenses: ₹%.2f\n", total));
            
            breakdown.entrySet().stream()
                    .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .forEach(entry -> {
                        double percentage = (entry.getValue() / total) * 100;
                        System.out.println(String.format("%s: ₹%.2f (%.2f%%)", 
                                entry.getKey(), entry.getValue(), percentage));
                    });
        }
    }
    
    /**
     * Export report
     */
    private static void exportReport() {
        System.out.println("\n========== EXPORT REPORT ==========");
        List<Expense> expenses = financeManager.getExpenseHistory();
        if (expenses.isEmpty()) {
            System.out.println("No expenses to export!");
        } else {
            FileHandler.exportExpensesReport(financeManager.getCurrentUser().getUsername(), expenses);
        }
    }
    
    /**
     * Load sample data for demonstration
     */
    private static void loadSampleData() {
        System.out.println("Loading sample data...");
        
        // Create sample user
        User sampleUser = new User("demo", "demo123");
        FileHandler.saveUser(sampleUser);
        registeredUsers.put("demo", "demo123");
        
        // Set sample user as current
        financeManager.setCurrentUser(sampleUser);
        
        try {
            financeManager.setMonthlyBudgetLimit(50000);
            
            // Add sample income
            financeManager.addIncome(50000, "Salary", "Monthly Salary");
            financeManager.addIncome(5000, "Freelance", "Web Development Project");
            
            // Add sample expenses
            financeManager.addExpense(800, "Food", "Grocery Shopping");
            financeManager.addExpense(1200, "Travel", "Uber and Bus Fare");
            financeManager.addExpense(3000, "Bills", "Electricity and Internet");
            financeManager.addExpense(2000, "Shopping", "Clothes and Shoes");
            financeManager.addExpense(500, "Entertainment", "Movie Tickets");
            financeManager.addExpense(1500, "Healthcare", "Doctor Consultation");
            
            // Set savings goal
            financeManager.setSavingsGoal(100000);
            
        } catch (Exception e) {
            System.err.println("Error loading sample data: " + e.getMessage());
        }
        
        System.out.println("✓ Sample data loaded successfully!");
        System.out.println("  Login with username: demo, password: demo123\n");
    }
}
