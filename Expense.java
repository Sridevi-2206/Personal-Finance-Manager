package com.financialmanager;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Expense class - Represents an expense transaction
 * Contains details about expense amount, category, date, and description
 */
public class Expense implements Serializable, Comparable<Expense> {
    private static final long serialVersionUID = 1L;
    private static int expenseCounter = 1000;
    
    private int expenseId;
    private double amount;
    private String category;
    private LocalDate date;
    private String description;
    private String budgetLimit;
    
    /**
     * Constructor to create a new expense
     */
    public Expense(double amount, String category, LocalDate date, String description) {
        this.expenseId = ++expenseCounter;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
        this.budgetLimit = "No";
    }
    
    // Getters and Setters
    public int getExpenseId() {
        return expenseId;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getBudgetLimit() {
        return budgetLimit;
    }
    
    public void setBudgetLimit(String budgetLimit) {
        this.budgetLimit = budgetLimit;
    }
    
    /**
     * Compare expenses by date (most recent first)
     */
    @Override
    public int compareTo(Expense other) {
        return other.date.compareTo(this.date);
    }
    
    /**
     * String representation of expense
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return String.format("ID: %d | Amount: ₹%.2f | Category: %s | Date: %s | Budget Limit: %s | Description: %s",
                expenseId, amount, category, date.format(formatter), budgetLimit, description);
    }
    
    /**
     * Format expense for file storage (CSV format)
     */
    public String toFileFormat() {
        return String.format("%d,%f,%s,%s,%s,%s",
                expenseId, amount, category, date.toString(), description, budgetLimit);
    }
}
