package com.financialmanager;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Income class - Represents an income transaction
 * Contains details about income amount, source, and date
 */
public class Income implements Serializable, Comparable<Income> {
    private static final long serialVersionUID = 1L;
    private static int incomeCounter = 2000;
    
    private int incomeId;
    private double amount;
    private String source;
    private LocalDate date;
    private String description;
    
    /**
     * Constructor to create a new income entry
     */
    public Income(double amount, String source, LocalDate date, String description) {
        this.incomeId = ++incomeCounter;
        this.amount = amount;
        this.source = source;
        this.date = date;
        this.description = description;
    }
    
    // Getters and Setters
    public int getIncomeId() {
        return incomeId;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public String getSource() {
        return source;
    }
    
    public void setSource(String source) {
        this.source = source;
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
    
    /**
     * Compare incomes by date (most recent first)
     */
    @Override
    public int compareTo(Income other) {
        return other.date.compareTo(this.date);
    }
    
    /**
     * String representation of income
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return String.format("ID: %d | Amount: ₹%.2f | Source: %s | Date: %s | Description: %s",
                incomeId, amount, source, date.format(formatter), description);
    }
    
    /**
     * Format income for file storage (CSV format)
     */
    public String toFileFormat() {
        return String.format("%d,%f,%s,%s,%s",
                incomeId, amount, source, date.toString(), description);
    }
}
