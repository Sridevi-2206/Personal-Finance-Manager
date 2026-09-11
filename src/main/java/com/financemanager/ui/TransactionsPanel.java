package com.financemanager.ui;

import com.financemanager.model.Transaction;
import com.financemanager.model.TransactionType;
import com.financemanager.service.TransactionService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TransactionsPanel extends JPanel {

    private final TransactionService transactionService;
    private final Runnable onDataChanged; // callback to refresh dashboard/budgets after a change

    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JComboBox<TransactionType> typeBox;
    private final JTextField categoryField;
    private final JTextField amountField;
    private final JTextField dateField;
    private final JTextField noteField;

    public TransactionsPanel(TransactionService transactionService, Runnable onDataChanged) {
        this.transactionService = transactionService;
        this.onDataChanged = onDataChanged;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tableModel = new DefaultTableModel(new Object[]{"ID", "Type", "Category", "Amount", "Date", "Note"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        typeBox = new JComboBox<>(TransactionType.values());
        categoryField = new JTextField(10);
        amountField = new JTextField(8);
        dateField = new JTextField(LocalDate.now().toString(), 10);
        noteField = new JTextField(15);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        formPanel.add(new JLabel("Type:"));
        formPanel.add(typeBox);
        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);
        formPanel.add(new JLabel("Amount:"));
        formPanel.add(amountField);
        formPanel.add(new JLabel("Date (yyyy-MM-dd):"));
        formPanel.add(dateField);
        formPanel.add(new JLabel("Note:"));
        formPanel.add(noteField);

        JButton addButton = new JButton("Add Transaction");
        addButton.addActionListener(e -> handleAdd());
        formPanel.add(addButton);

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(e -> handleDelete());
        formPanel.add(deleteButton);

        add(formPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void handleAdd() {
        String category = categoryField.getText().trim();
        String amountText = amountField.getText().trim();
        String dateText = dateField.getText().trim();
        String note = noteField.getText().trim();

        if (category.isEmpty() || amountText.isEmpty() || dateText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Category, amount, and date are required.", "Missing info", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a positive number.", "Invalid amount", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate date;
        try {
            date = LocalDate.parse(dateText);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date must be in yyyy-MM-dd format.", "Invalid date", JOptionPane.ERROR_MESSAGE);
            return;
        }

        TransactionType type = (TransactionType) typeBox.getSelectedItem();
        transactionService.addTransaction(type, category, amount, date, note);

        categoryField.setText("");
        amountField.setText("");
        noteField.setText("");

        refreshTable();
        onDataChanged.run();
    }

    private void handleDelete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a row to delete first.", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        transactionService.deleteTransaction(id);
        refreshTable();
        onDataChanged.run();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        List<Transaction> all = transactionService.getAllTransactions();
        for (Transaction t : all) {
            tableModel.addRow(new Object[]{
                    t.getId(), t.getType(), t.getCategory(),
                    String.format("%.2f", t.getAmount()), t.getDate(), t.getNote()
            });
        }
    }
}
