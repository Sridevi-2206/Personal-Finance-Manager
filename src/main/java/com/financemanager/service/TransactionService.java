package com.financemanager.service;

import com.financemanager.model.Transaction;
import com.financemanager.model.TransactionType;
import com.financemanager.storage.CsvStorage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionService {

    private final CsvStorage storage;
    private final List<Transaction> transactions;
    private int nextId;

    public TransactionService(CsvStorage storage) {
        this.storage = storage;
        this.transactions = new ArrayList<>(storage.loadTransactions());
        this.nextId = transactions.stream().mapToInt(Transaction::getId).max().orElse(0) + 1;
        this.transactions.sort(Comparator.comparing(Transaction::getDate).reversed());
    }

    public Transaction addTransaction(TransactionType type, String category, double amount, LocalDate date, String note) {
        Transaction t = new Transaction(nextId++, type, category, amount, date, note);
        transactions.add(0, t);
        persist();
        return t;
    }

    public boolean deleteTransaction(int id) {
        boolean removed = transactions.removeIf(t -> t.getId() == id);
        if (removed) {
            persist();
        }
        return removed;
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

    public List<Transaction> getTransactionsForMonth(String yearMonth) {
        return transactions.stream()
                .filter(t -> t.getDate().toString().startsWith(yearMonth))
                .collect(Collectors.toList());
    }

    public double getTotalIncome(List<Transaction> list) {
        return list.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getTotalExpense(List<Transaction> list) {
        return list.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getBalance() {
        return getTotalIncome(transactions) - getTotalExpense(transactions);
    }

    public double getSpentInCategoryForMonth(String category, String yearMonth) {
        return transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .filter(t -> t.getCategory().equalsIgnoreCase(category))
                .filter(t -> t.getDate().toString().startsWith(yearMonth))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    private void persist() {
        storage.saveTransactions(transactions);
    }
}
