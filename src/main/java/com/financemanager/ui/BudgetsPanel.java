package com.financemanager.ui;

import com.financemanager.model.Budget;
import com.financemanager.service.BudgetService;
import com.financemanager.service.TransactionService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.YearMonth;
import java.util.List;

public class BudgetsPanel extends JPanel {

    private final BudgetService budgetService;
    private final TransactionService transactionService;

    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField categoryField;
    private final JTextField limitField;
    private final JTextField monthField;

    public BudgetsPanel(BudgetService budgetService, TransactionService transactionService) {
        this.budgetService = budgetService;
        this.transactionService = transactionService;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tableModel = new DefaultTableModel(new Object[]{"Category", "Month", "Limit", "Spent", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        categoryField = new JTextField(10);
        limitField = new JTextField(8);
        monthField = new JTextField(YearMonth.now().toString(), 8);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);
        formPanel.add(new JLabel("Monthly Limit:"));
        formPanel.add(limitField);
        formPanel.add(new JLabel("Month (yyyy-MM):"));
        formPanel.add(monthField);

        JButton setButton = new JButton("Set Budget");
        setButton.addActionListener(e -> handleSet());
        formPanel.add(setButton);

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(e -> handleDelete());
        formPanel.add(deleteButton);

        add(formPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void handleSet() {
        String category = categoryField.getText().trim();
        String limitText = limitField.getText().trim();
        String month = monthField.getText().trim();

        if (category.isEmpty() || limitText.isEmpty() || month.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Missing info", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double limit;
        try {
            limit = Double.parseDouble(limitText);
            if (limit <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Limit must be a positive number.", "Invalid limit", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            YearMonth.parse(month);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Month must be in yyyy-MM format.", "Invalid month", JOptionPane.ERROR_MESSAGE);
            return;
        }

        budgetService.setBudget(category, month, limit);
        categoryField.setText("");
        limitField.setText("");
        refreshTable();
    }

    private void handleDelete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a row to delete first.", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String category = (String) tableModel.getValueAt(row, 0);
        String month = (String) tableModel.getValueAt(row, 1);
        budgetService.deleteBudget(category, month);
        refreshTable();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        List<Budget> all = budgetService.getAllBudgets();
        for (Budget b : all) {
            double spent = transactionService.getSpentInCategoryForMonth(b.getCategory(), b.getMonth());
            String status = spent > b.getLimitAmount() ? "OVER BUDGET" : "OK";
            tableModel.addRow(new Object[]{
                    b.getCategory(), b.getMonth(),
                    String.format("%.2f", b.getLimitAmount()),
                    String.format("%.2f", spent),
                    status
            });
        }
    }
}
