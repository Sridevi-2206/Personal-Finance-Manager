package com.financialmanager;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

/**
 * FinanceManager class - Core business logic for managing finances
 * Handles all operations related to income, expense, and budget management
 */
public class FinanceManager {
    
    private User currentUser;
    private double monthlyBudgetLimit;
    private static final String[] EXPENSE_CATEGORIES = {
        "Food", "Travel", "Shopping", "Bills", "Entertainment",
        "Healthcare", "Education", "Utilities", "Other"
    };
    
    /**
     * Constructor
     */
    public FinanceManager() {
        this.monthlyBudgetLimit = 50000;  // Default budget limit
    }
    
    /**
     * Set current user
     */
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }
    
    /**
     * Get current user
     */
    public User getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Get all expense categories
     */
    public String[] getExpenseCategories() {
        return EXPENSE_CATEGORIES;
    }
    
    /**
     * Add income to current user
     */
    public void addIncome(double amount, String source, String description) throws Exception {
        if (currentUser == null) {
            throw new Exception("No user logged in!");
        }
        if (amount <= 0) {
            throw new Exception("Income amount must be positive!");
        }
        
        Income income = new Income(amount, source, LocalDate.now(), description);
        currentUser.getIncomes().add(income);
        currentUser.setTotalIncome(currentUser.getTotalIncome() + amount);
        FileHandler.saveIncome(currentUser.getUsername(), income);
    }
    
    /**
     * Add expense to current user with category
     */
    public void addExpense(double amount, String category, String description) throws Exception {
        if (currentUser == null) {
            throw new Exception("No user logged in!");
        }
        if (amount <= 0) {
            throw new Exception("Expense amount must be positive!");
        }
        if (!isValidCategory(category)) {
            throw new Exception("Invalid category! Please select a valid category.");
        }
        
        Expense expense = new Expense(amount, category, LocalDate.now(), description);
        
        // Check if expense exceeds budget limit
        double monthlyExpense = getMonthlyExpense(YearMonth.now());
        if ((monthlyExpense + amount) > monthlyBudgetLimit) {
            expense.setBudgetLimit("Yes");
        }
        
        currentUser.getExpenses().add(expense);
        currentUser.setTotalExpense(currentUser.getTotalExpense() + amount);
        FileHandler.saveExpense(currentUser.getUsername(), expense);
    }
    
    /**
     * Validate if category exists
     */
    private boolean isValidCategory(String category) {
        for (String cat : EXPENSE_CATEGORIES) {
            if (cat.equalsIgnoreCase(category)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Get total balance for current user
     */
    public double getBalance() {
        if (currentUser == null) {
            return 0;
        }
        return currentUser.getBalance();
    }
    
    /**
     * Get current month expenses
     */
    public double getMonthlyExpense(YearMonth month) {
        if (currentUser == null) {
            return 0;
        }
        
        return currentUser.getExpenses().stream()
                .filter(e -> YearMonth.from(e.getDate()).equals(month))
                .mapToDouble(Expense::getAmount)
                .sum();
    }
    
    /**
     * Get current month income
     */
    public double getMonthlyIncome(YearMonth month) {
        if (currentUser == null) {
            return 0;
        }
        
        return currentUser.getIncomes().stream()
                .filter(i -> YearMonth.from(i.getDate()).equals(month))
                .mapToDouble(Income::getAmount)
                .sum();
    }
    
    /**
     * Get expenses for a specific month
     */
    public List<Expense> getMonthlyExpenses(YearMonth month) {
        if (currentUser == null) {
            return new ArrayList<>();
        }
        
        return currentUser.getExpenses().stream()
                .filter(e -> YearMonth.from(e.getDate()).equals(month))
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * Search expenses by category
     */
    public List<Expense> searchByCategory(String category) {
        if (currentUser == null) {
            return new ArrayList<>();
        }
        
        return currentUser.getExpenses().stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * Search expenses by date
     */
    public List<Expense> searchByDate(LocalDate date) {
        if (currentUser == null) {
            return new ArrayList<>();
        }
        
        return currentUser.getExpenses().stream()
                .filter(e -> e.getDate().equals(date))
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * Search expenses by date range
     */
    public List<Expense> searchByDateRange(LocalDate startDate, LocalDate endDate) {
        if (currentUser == null) {
            return new ArrayList<>();
        }
        
        return currentUser.getExpenses().stream()
                .filter(e -> !e.getDate().isBefore(startDate) && !e.getDate().isAfter(endDate))
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * Get all expense history for current user
     */
    public List<Expense> getExpenseHistory() {
        if (currentUser == null) {
            return new ArrayList<>();
        }
        
        return new ArrayList<>(currentUser.getExpenses()).stream()
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * Get all income history for current user
     */
    public List<Income> getIncomeHistory() {
        if (currentUser == null) {
            return new ArrayList<>();
        }
        
        return new ArrayList<>(currentUser.getIncomes()).stream()
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * Edit an expense
     */
    public void editExpense(int expenseId, double newAmount, String newCategory, String newDescription) throws Exception {
        if (currentUser == null) {
            throw new Exception("No user logged in!");
        }
        
        for (Expense expense : currentUser.getExpenses()) {
            if (expense.getExpenseId() == expenseId) {
                double oldAmount = expense.getAmount();
                expense.setAmount(newAmount);
                expense.setCategory(newCategory);
                expense.setDescription(newDescription);
                
                // Update total expense
                currentUser.setTotalExpense(currentUser.getTotalExpense() - oldAmount + newAmount);
                return;
            }
        }
        throw new Exception("Expense not found!");
    }
    
    /**
     * Delete an expense
     */
    public void deleteExpense(int expenseId) throws Exception {
        if (currentUser == null) {
            throw new Exception("No user logged in!");
        }
        
        for (Expense expense : currentUser.getExpenses()) {
            if (expense.getExpenseId() == expenseId) {
                currentUser.setTotalExpense(currentUser.getTotalExpense() - expense.getAmount());
                currentUser.getExpenses().remove(expense);
                return;
            }
        }
        throw new Exception("Expense not found!");
    }
    
    /**
     * Set savings goal for current user
     */
    public void setSavingsGoal(double goal) throws Exception {
        if (currentUser == null) {
            throw new Exception("No user logged in!");
        }
        if (goal < 0) {
            throw new Exception("Savings goal cannot be negative!");
        }
        currentUser.setSavingsGoal(goal);
    }
    
    /**
     * Get savings progress
     */
    public double getSavingsProgress() {
        if (currentUser == null) {
            return 0;
        }
        double balance = getBalance();
        return balance >= 0 ? balance : 0;
    }
    
    /**
     * Check if savings goal is achieved
     */
    public boolean isSavingsGoalAchieved() {
        if (currentUser == null) {
            return false;
        }
        return getSavingsProgress() >= currentUser.getSavingsGoal();
    }
    
    /**
     * Get category-wise expense breakdown
     */
    public Map<String, Double> getCategoryWiseBreakdown() {
        if (currentUser == null) {
            return new HashMap<>();
        }
        
        Map<String, Double> breakdown = new HashMap<>();
        for (String category : EXPENSE_CATEGORIES) {
            double total = currentUser.getExpenses().stream()
                    .filter(e -> e.getCategory().equalsIgnoreCase(category))
                    .mapToDouble(Expense::getAmount)
                    .sum();
            if (total > 0) {
                breakdown.put(category, total);
            }
        }
        return breakdown;
    }
    
    /**
     * Set monthly budget limit
     */
    public void setMonthlyBudgetLimit(double limit) throws Exception {
        if (limit <= 0) {
            throw new Exception("Budget limit must be positive!");
        }
        this.monthlyBudgetLimit = limit;
    }
    
    /**
     * Get monthly budget limit
     */
    public double getMonthlyBudgetLimit() {
        return monthlyBudgetLimit;
    }
    
    /**
     * Check if monthly budget is exceeded
     */
    public boolean isMonthlyBudgetExceeded() {
        return getMonthlyExpense(YearMonth.now()) > monthlyBudgetLimit;
    }
    
    /**
     * Get remaining budget for current month
     */
    public double getRemainingBudget() {
        return monthlyBudgetLimit - getMonthlyExpense(YearMonth.now());
    }
    
    /**
     * Generate monthly report
     */
    public String generateMonthlyReport(YearMonth month) {
        if (currentUser == null) {
            return "No user logged in!";
        }
        
        StringBuilder report = new StringBuilder();
        report.append("\n========== MONTHLY REPORT FOR ").append(month).append(" ==========\n");
        report.append(String.format("User: %s\n", currentUser.getUsername()));
        report.append(String.format("Total Income: ₹%.2f\n", getMonthlyIncome(month)));
        report.append(String.format("Total Expense: ₹%.2f\n", getMonthlyExpense(month)));
        report.append(String.format("Net Balance: ₹%.2f\n", getMonthlyIncome(month) - getMonthlyExpense(month)));
        report.append(String.format("Budget Limit: ₹%.2f\n", monthlyBudgetLimit));
        report.append(String.format("Remaining Budget: ₹%.2f\n", monthlyBudgetLimit - getMonthlyExpense(month)));
        
        report.append("\n--- Category Wise Breakdown ---\n");
        Map<String, Double> breakdown = getCategoryWiseBreakdown();
        if (breakdown.isEmpty()) {
            report.append("No expenses recorded!\n");
        } else {
            breakdown.forEach((category, amount) -> 
                report.append(String.format("%s: ₹%.2f\n", category, amount))
            );
        }
        
        report.append("\n=====================================\n");
        return report.toString();
    }
}
