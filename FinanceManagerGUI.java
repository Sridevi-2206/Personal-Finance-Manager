package com.financialmanager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;

/**
 * GUI class for Personal Finance Manager
 * Provides graphical user interface using Java Swing
 */
public class FinanceManagerGUI extends JFrame {
    
    private FinanceManager financeManager;
    private Map<String, String> registeredUsers;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    // GUI Components
    private JLabel userLabel;
    private JLabel balanceLabel;
    private JLabel budgetLabel;
    
    public FinanceManagerGUI() {
        // Initialize components
        FileHandler.initializeFiles();
        financeManager = new FinanceManager();
        registeredUsers = FileHandler.loadUsers();
        
        // Load sample data if needed
        if (registeredUsers.isEmpty()) {
            loadSampleData();
        }
        
        // Setup frame
        setTitle("Personal Finance Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Create card layout for switching between screens
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Add screens
        mainPanel.add(createLoginPanel(), "login");
        mainPanel.add(createDashboardPanel(), "dashboard");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "login");
        
        setVisible(true);
    }
    
    /**
     * Create login panel
     */
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Title
        JLabel titleLabel = new JLabel("Personal Finance Manager");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(usernameLabel, gbc);
        
        JTextField usernameField = new JTextField(20);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(usernameField, gbc);
        
        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(passwordLabel, gbc);
        
        JPasswordField passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(passwordField, gbc);
        
        // Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        panel.add(loginButton, gbc);
        
        // Register Button
        JButton registerButton = new JButton("Register");
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setBackground(new Color(34, 139, 34));
        registerButton.setForeground(Color.WHITE);
        registerButton.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 1;
        panel.add(registerButton, gbc);
        
        // Info Label
        JLabel infoLabel = new JLabel("<html>Demo: demo / demo123</html>");
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        infoLabel.setForeground(new Color(100, 100, 100));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(infoLabel, gbc);
        
        // Login Button Action
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Please enter username and password!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (registeredUsers.containsKey(username)) {
                if (registeredUsers.get(username).equals(password)) {
                    // Load user
                    User user = new User(username, password);
                    user.setExpenses(FileHandler.loadExpenses(username));
                    user.setIncomes(FileHandler.loadIncomes(username));
                    
                    double totalIncome = user.getIncomes().stream().mapToDouble(Income::getAmount).sum();
                    double totalExpense = user.getExpenses().stream().mapToDouble(Expense::getAmount).sum();
                    user.setTotalIncome(totalIncome);
                    user.setTotalExpense(totalExpense);
                    
                    financeManager.setCurrentUser(user);
                    refreshDashboard();
                    cardLayout.show(mainPanel, "dashboard");
                } else {
                    JOptionPane.showMessageDialog(panel, "Incorrect password!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Username not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Register Button Action
        registerButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Please enter username and password!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (registeredUsers.containsKey(username)) {
                JOptionPane.showMessageDialog(panel, "Username already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (password.length() < 4) {
                JOptionPane.showMessageDialog(panel, "Password must be at least 4 characters!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            User newUser = new User(username, password);
            FileHandler.saveUser(newUser);
            registeredUsers.put(username, password);
            financeManager.setCurrentUser(newUser);
            
            usernameField.setText("");
            passwordField.setText("");
            JOptionPane.showMessageDialog(panel, "Registration successful! You are logged in.", "Success", JOptionPane.INFORMATION_MESSAGE);
            cardLayout.show(mainPanel, "dashboard");
        });
        
        return panel;
    }
    
    /**
     * Create dashboard panel
     */
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Top panel with user info
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(70, 130, 180));
        
        userLabel = new JLabel("Welcome, User");
        userLabel.setFont(new Font("Arial", Font.BOLD, 16));
        userLabel.setForeground(Color.WHITE);
        topPanel.add(userLabel);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            financeManager.setCurrentUser(null);
            cardLayout.show(mainPanel, "login");
        });
        topPanel.add(Box.createHorizontalGlue());
        topPanel.add(logoutButton);
        
        panel.add(topPanel, BorderLayout.NORTH);
        
        // Main content with tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        
        tabbedPane.addTab("Dashboard", createDashboardTab());
        tabbedPane.addTab("Add Transaction", createAddTransactionTab());
        tabbedPane.addTab("Transactions", createTransactionsTab());
        tabbedPane.addTab("Reports", createReportsTab());
        tabbedPane.addTab("Budget", createBudgetTab());
        
        panel.add(tabbedPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create dashboard tab
     */
    private JPanel createDashboardTab() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        
        // Balance Card
        balanceLabel = new JLabel("Balance: ₹0.00");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 24));
        balanceLabel.setForeground(new Color(34, 139, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(balanceLabel, gbc);
        
        // Income
        JLabel incomeLabel = new JLabel("Total Income: ₹0.00");
        incomeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(incomeLabel, gbc);
        
        // Expense
        JLabel expenseLabel = new JLabel("Total Expense: ₹0.00");
        expenseLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridx = 1;
        panel.add(expenseLabel, gbc);
        
        // Budget
        budgetLabel = new JLabel("Monthly Budget: ₹50000.00");
        budgetLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(budgetLabel, gbc);
        
        // Refresh button
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshDashboard());
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(refreshButton, gbc);
        
        // Update labels
        if (financeManager.getCurrentUser() != null) {
            User user = financeManager.getCurrentUser();
            incomeLabel.setText(String.format("Total Income: ₹%.2f", user.getTotalIncome()));
            expenseLabel.setText(String.format("Total Expense: ₹%.2f", user.getTotalExpense()));
            balanceLabel.setText(String.format("Balance: ₹%.2f", financeManager.getBalance()));
            budgetLabel.setText(String.format("Monthly Budget: ₹%.2f", financeManager.getMonthlyBudgetLimit()));
        }
        
        return panel;
    }
    
    /**
     * Create add transaction tab
     */
    private JPanel createAddTransactionTab() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Tabs for income/expense
        JTabbedPane typeTabs = new JTabbedPane();
        
        // Income Tab
        JPanel incomePanel = new JPanel(new GridBagLayout());
        GridBagConstraints igbc = new GridBagConstraints();
        igbc.insets = new Insets(10, 10, 10, 10);
        
        igbc.gridx = 0;
        igbc.gridy = 0;
        incomePanel.add(new JLabel("Amount:"), igbc);
        JTextField incomeAmountField = new JTextField(15);
        igbc.gridx = 1;
        incomePanel.add(incomeAmountField, igbc);
        
        igbc.gridx = 0;
        igbc.gridy = 1;
        incomePanel.add(new JLabel("Source:"), igbc);
        JTextField incomeSourceField = new JTextField(15);
        igbc.gridx = 1;
        incomePanel.add(incomeSourceField, igbc);
        
        igbc.gridx = 0;
        igbc.gridy = 2;
        incomePanel.add(new JLabel("Description:"), igbc);
        JTextField incomeDescField = new JTextField(15);
        igbc.gridx = 1;
        incomePanel.add(incomeDescField, igbc);
        
        JButton addIncomeBtn = new JButton("Add Income");
        igbc.gridx = 0;
        igbc.gridy = 3;
        igbc.gridwidth = 2;
        incomePanel.add(addIncomeBtn, igbc);
        
        addIncomeBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(incomeAmountField.getText());
                String source = incomeSourceField.getText().trim();
                String desc = incomeDescField.getText().trim();
                
                financeManager.addIncome(amount, source, desc);
                JOptionPane.showMessageDialog(incomePanel, "Income added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                incomeAmountField.setText("");
                incomeSourceField.setText("");
                incomeDescField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(incomePanel, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        typeTabs.addTab("Add Income", incomePanel);
        
        // Expense Tab
        JPanel expensePanel = new JPanel(new GridBagLayout());
        GridBagConstraints egbc = new GridBagConstraints();
        egbc.insets = new Insets(10, 10, 10, 10);
        
        egbc.gridx = 0;
        egbc.gridy = 0;
        expensePanel.add(new JLabel("Amount:"), egbc);
        JTextField expenseAmountField = new JTextField(15);
        egbc.gridx = 1;
        expensePanel.add(expenseAmountField, egbc);
        
        egbc.gridx = 0;
        egbc.gridy = 1;
        expensePanel.add(new JLabel("Category:"), egbc);
        JComboBox<String> categoryCombo = new JComboBox<>(financeManager.getExpenseCategories());
        egbc.gridx = 1;
        expensePanel.add(categoryCombo, egbc);
        
        egbc.gridx = 0;
        egbc.gridy = 2;
        expensePanel.add(new JLabel("Description:"), egbc);
        JTextField expenseDescField = new JTextField(15);
        egbc.gridx = 1;
        expensePanel.add(expenseDescField, egbc);
        
        JButton addExpenseBtn = new JButton("Add Expense");
        egbc.gridx = 0;
        egbc.gridy = 3;
        egbc.gridwidth = 2;
        expensePanel.add(addExpenseBtn, egbc);
        
        addExpenseBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(expenseAmountField.getText());
                String category = (String) categoryCombo.getSelectedItem();
                String desc = expenseDescField.getText().trim();
                
                financeManager.addExpense(amount, category, desc);
                JOptionPane.showMessageDialog(expensePanel, "Expense added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                expenseAmountField.setText("");
                expenseDescField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(expensePanel, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        typeTabs.addTab("Add Expense", expensePanel);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(typeTabs, gbc);
        
        return panel;
    }
    
    /**
     * Create transactions tab
     */
    private JPanel createTransactionsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columnNames = {"ID", "Type", "Amount", "Category/Source", "Date", "Description"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        
        if (financeManager.getCurrentUser() != null) {
            for (Expense exp : financeManager.getExpenseHistory()) {
                model.addRow(new Object[]{exp.getExpenseId(), "Expense", String.format("₹%.2f", exp.getAmount()), exp.getCategory(), exp.getDate(), exp.getDescription()});
            }
            for (Income inc : financeManager.getIncomeHistory()) {
                model.addRow(new Object[]{inc.getIncomeId(), "Income", String.format("₹%.2f", inc.getAmount()), inc.getSource(), inc.getDate(), inc.getDescription()});
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create reports tab
     */
    private JPanel createReportsTab() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JTextArea reportArea = new JTextArea(15, 50);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JButton generateButton = new JButton("Generate Monthly Report");
        generateButton.addActionListener(e -> {
            String report = financeManager.generateMonthlyReport(YearMonth.now());
            reportArea.setText(report);
        });
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(generateButton, gbc);
        
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        panel.add(new JScrollPane(reportArea), gbc);
        
        return panel;
    }
    
    /**
     * Create budget tab
     */
    private JPanel createBudgetTab() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Monthly Budget Limit:"), gbc);
        
        JTextField budgetField = new JTextField(15);
        budgetField.setText("50000");
        gbc.gridx = 1;
        panel.add(budgetField, gbc);
        
        JButton setBudgetBtn = new JButton("Set Budget");
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(setBudgetBtn, gbc);
        
        JLabel statusLabel = new JLabel();
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(statusLabel, gbc);
        
        setBudgetBtn.addActionListener(e -> {
            try {
                double limit = Double.parseDouble(budgetField.getText());
                financeManager.setMonthlyBudgetLimit(limit);
                JOptionPane.showMessageDialog(panel, "Budget limit set successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Update status
        if (financeManager.getCurrentUser() != null) {
            double spent = financeManager.getMonthlyExpense(YearMonth.now());
            double limit = financeManager.getMonthlyBudgetLimit();
            double remaining = limit - spent;
            statusLabel.setText(String.format("Spent: ₹%.2f / Limit: ₹%.2f (Remaining: ₹%.2f)", spent, limit, remaining));
        }
        
        return panel;
    }
    
    /**
     * Refresh dashboard
     */
    private void refreshDashboard() {
        if (financeManager.getCurrentUser() != null) {
            User user = financeManager.getCurrentUser();
            userLabel.setText("Welcome, " + user.getUsername());
            balanceLabel.setText(String.format("Balance: ₹%.2f", financeManager.getBalance()));
            budgetLabel.setText(String.format("Monthly Budget: ₹%.2f", financeManager.getMonthlyBudgetLimit()));
        }
    }
    
    /**
     * Load sample data
     */
    private void loadSampleData() {
        User sampleUser = new User("demo", "demo123");
        FileHandler.saveUser(sampleUser);
        registeredUsers.put("demo", "demo123");
        
        financeManager.setCurrentUser(sampleUser);
        
        try {
            financeManager.setMonthlyBudgetLimit(50000);
            financeManager.addIncome(50000, "Salary", "Monthly Salary");
            financeManager.addIncome(5000, "Freelance", "Web Development Project");
            financeManager.addExpense(800, "Food", "Grocery Shopping");
            financeManager.addExpense(1200, "Travel", "Uber and Bus Fare");
            financeManager.addExpense(3000, "Bills", "Electricity and Internet");
            financeManager.addExpense(2000, "Shopping", "Clothes and Shoes");
            financeManager.addExpense(500, "Entertainment", "Movie Tickets");
            financeManager.addExpense(1500, "Healthcare", "Doctor Consultation");
            financeManager.setSavingsGoal(100000);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        financeManager.setCurrentUser(null);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FinanceManagerGUI());
    }
}
