package com.financemanager.ui;

import com.financemanager.service.BudgetService;
import com.financemanager.service.TransactionService;
import com.financemanager.storage.CsvStorage;

import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Personal Finance Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        CsvStorage storage = new CsvStorage();
        TransactionService transactionService = new TransactionService(storage);
        BudgetService budgetService = new BudgetService(storage);

        DashboardPanel dashboardPanel = new DashboardPanel(transactionService);
        BudgetsPanel budgetsPanel = new BudgetsPanel(budgetService, transactionService);

        // When a transaction is added/deleted, refresh both dashboard and budget "spent" figures.
        Runnable onDataChanged = () -> {
            dashboardPanel.refresh();
            budgetsPanel.refreshTable();
        };

        TransactionsPanel transactionsPanel = new TransactionsPanel(transactionService, onDataChanged);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Dashboard", dashboardPanel);
        tabs.addTab("Transactions", transactionsPanel);
        tabs.addTab("Budgets", budgetsPanel);

        add(tabs);
    }
}
