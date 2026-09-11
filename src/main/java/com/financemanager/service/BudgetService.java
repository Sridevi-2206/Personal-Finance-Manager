package com.financemanager.service;

import com.financemanager.model.Budget;
import com.financemanager.storage.CsvStorage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BudgetService {

    private final CsvStorage storage;
    private final List<Budget> budgets;

    public BudgetService(CsvStorage storage) {
        this.storage = storage;
        this.budgets = new ArrayList<>(storage.loadBudgets());
    }

    public Budget setBudget(String category, String month, double limitAmount) {
        Optional<Budget> existing = findBudget(category, month);
        if (existing.isPresent()) {
            existing.get().setLimitAmount(limitAmount);
        } else {
            budgets.add(new Budget(category, month, limitAmount));
        }
        persist();
        return findBudget(category, month).orElseThrow();
    }

    public boolean deleteBudget(String category, String month) {
        boolean removed = budgets.removeIf(b -> b.getCategory().equalsIgnoreCase(category) && b.getMonth().equals(month));
        if (removed) {
            persist();
        }
        return removed;
    }

    public Optional<Budget> findBudget(String category, String month) {
        return budgets.stream()
                .filter(b -> b.getCategory().equalsIgnoreCase(category) && b.getMonth().equals(month))
                .findFirst();
    }

    public List<Budget> getBudgetsForMonth(String month) {
        List<Budget> result = new ArrayList<>();
        for (Budget b : budgets) {
            if (b.getMonth().equals(month)) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Budget> getAllBudgets() {
        return new ArrayList<>(budgets);
    }

    private void persist() {
        storage.saveBudgets(budgets);
    }
}
