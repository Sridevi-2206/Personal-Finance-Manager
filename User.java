package com.financialmanager;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * User class - Represents a user in the Personal Finance Manager
 * Contains user credentials and financial data
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String username;
    private String password;
    private double totalIncome;
    private double totalExpense;
    private double savingsGoal;
    private List<Expense> expenses;
    private List<Income> incomes;
    
    /**
     * Constructor to create a new user
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.totalIncome = 0.0;
        this.totalExpense = 0.0;
        this.savingsGoal = 0.0;
        this.expenses = new ArrayList<>();
        this.incomes = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public double getTotalIncome() {
        return totalIncome;
    }
    
    public void setTotalIncome(double totalIncome) {
        this.totalIncome = totalIncome;
    }
    
    public double getTotalExpense() {
        return totalExpense;
    }
    
    public void setTotalExpense(double totalExpense) {
        this.totalExpense = totalExpense;
    }
    
    public double getSavingsGoal() {
        return savingsGoal;
    }
    
    public void setSavingsGoal(double savingsGoal) {
        this.savingsGoal = savingsGoal;
    }
    
    public List<Expense> getExpenses() {
        return expenses;
    }
    
    public void setExpenses(List<Expense> expenses) {
        this.expenses = expenses;
    }
    
    public List<Income> getIncomes() {
        return incomes;
    }
    
    public void setIncomes(List<Income> incomes) {
        this.incomes = incomes;
    }
    
    /**
     * Calculate current balance
     */
    public double getBalance() {
        return totalIncome - totalExpense;
    }
    
    /**
     * String representation of user
     */
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", totalIncome=" + totalIncome +
                ", totalExpense=" + totalExpense +
                ", balance=" + getBalance() +
                ", savingsGoal=" + savingsGoal +
                '}';
    }
}
