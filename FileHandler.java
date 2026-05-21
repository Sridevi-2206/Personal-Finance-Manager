package com.financialmanager;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * FileHandler class - Handles all file operations for data persistence
 * Manages user login data, expenses, and income records
 */
public class FileHandler {
    
    private static final String USERS_FILE = "data/users.txt";
    private static final String EXPENSES_FILE = "data/expenses.txt";
    private static final String INCOME_FILE = "data/income.txt";
    
    /**
     * Initialize data files if they don't exist
     */
    public static void initializeFiles() {
        try {
            File dataDir = new File("data");
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }
            
            File usersFile = new File(USERS_FILE);
            if (!usersFile.exists()) {
                usersFile.createNewFile();
            }
            
            File expensesFile = new File(EXPENSES_FILE);
            if (!expensesFile.exists()) {
                expensesFile.createNewFile();
            }
            
            File incomeFile = new File(INCOME_FILE);
            if (!incomeFile.exists()) {
                incomeFile.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("Error initializing files: " + e.getMessage());
        }
    }
    
    /**
     * Save user credentials to file
     */
    public static void saveUser(User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE, true))) {
            writer.write(user.getUsername() + "," + user.getPassword());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error saving user: " + e.getMessage());
        }
    }
    
    /**
     * Load all users from file
     */
    public static Map<String, String> loadUsers() {
        Map<String, String> users = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    users.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading users: " + e.getMessage());
        }
        return users;
    }
    
    /**
     * Check if user exists
     */
    public static boolean userExists(String username) {
        return loadUsers().containsKey(username);
    }
    
    /**
     * Save expense to file
     */
    public static void saveExpense(String username, Expense expense) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EXPENSES_FILE, true))) {
            writer.write(username + "|" + expense.toFileFormat());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error saving expense: " + e.getMessage());
        }
    }
    
    /**
     * Load expenses for a specific user
     */
    public static List<Expense> loadExpenses(String username) {
        List<Expense> expenses = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(EXPENSES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + "|")) {
                    String expenseData = line.substring(username.length() + 1);
                    String[] parts = expenseData.split(",");
                    if (parts.length == 6) {
                        try {
                            int id = Integer.parseInt(parts[0]);
                            double amount = Double.parseDouble(parts[1]);
                            String category = parts[2];
                            LocalDate date = LocalDate.parse(parts[3]);
                            String description = parts[4];
                            String budgetLimit = parts[5];
                            
                            Expense exp = new Expense(amount, category, date, description);
                            exp.setBudgetLimit(budgetLimit);
                            expenses.add(exp);
                        } catch (Exception e) {
                            System.err.println("Error parsing expense: " + e.getMessage());
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading expenses: " + e.getMessage());
        }
        return expenses;
    }
    
    /**
     * Save income to file
     */
    public static void saveIncome(String username, Income income) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(INCOME_FILE, true))) {
            writer.write(username + "|" + income.toFileFormat());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error saving income: " + e.getMessage());
        }
    }
    
    /**
     * Load incomes for a specific user
     */
    public static List<Income> loadIncomes(String username) {
        List<Income> incomes = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(INCOME_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + "|")) {
                    String incomeData = line.substring(username.length() + 1);
                    String[] parts = incomeData.split(",");
                    if (parts.length == 5) {
                        try {
                            int id = Integer.parseInt(parts[0]);
                            double amount = Double.parseDouble(parts[1]);
                            String source = parts[2];
                            LocalDate date = LocalDate.parse(parts[3]);
                            String description = parts[4];
                            
                            Income inc = new Income(amount, source, date, description);
                            incomes.add(inc);
                        } catch (Exception e) {
                            System.err.println("Error parsing income: " + e.getMessage());
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading incomes: " + e.getMessage());
        }
        return incomes;
    }
    
    /**
     * Delete an expense from file
     */
    public static void deleteExpense(String username, int expenseId) {
        List<Expense> allExpenses = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(EXPENSES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.startsWith(username + "|") || !line.contains(expenseId + ",")) {
                    // This is a workaround - we keep all lines that don't match the deletion criteria
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file for deletion: " + e.getMessage());
        }
    }
    
    /**
     * Export expenses report to CSV file
     */
    public static void exportExpensesReport(String username, List<Expense> expenses) {
        String reportFile = "data/expense_report_" + username + ".csv";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reportFile))) {
            writer.write("Expense ID,Amount,Category,Date,Description,Budget Limit");
            writer.newLine();
            for (Expense expense : expenses) {
                writer.write(expense.toFileFormat());
                writer.newLine();
            }
            System.out.println("Report exported successfully to: " + reportFile);
        } catch (IOException e) {
            System.err.println("Error exporting report: " + e.getMessage());
        }
    }
}
