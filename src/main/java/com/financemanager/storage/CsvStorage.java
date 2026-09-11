package com.financemanager.storage;

import com.financemanager.model.Budget;
import com.financemanager.model.Transaction;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles reading and writing Transactions and Budgets to plain CSV files
 * stored in the /data folder next to the application. No database setup
 * required, which keeps the project simple to run right after cloning.
 */
public class CsvStorage {

    private static final String DATA_DIR = "data";
    private static final String TRANSACTIONS_FILE = DATA_DIR + File.separator + "transactions.csv";
    private static final String BUDGETS_FILE = DATA_DIR + File.separator + "budgets.csv";

    private static final String TRANSACTIONS_HEADER = "id,type,category,amount,date,note";
    private static final String BUDGETS_HEADER = "category,month,limitAmount";

    public CsvStorage() {
        ensureDataFilesExist();
    }

    private void ensureDataFilesExist() {
        try {
            Path dir = Paths.get(DATA_DIR);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }
            createIfMissing(TRANSACTIONS_FILE, TRANSACTIONS_HEADER);
            createIfMissing(BUDGETS_FILE, BUDGETS_HEADER);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize data folder: " + e.getMessage(), e);
        }
    }

    private void createIfMissing(String path, String header) throws IOException {
        Path p = Paths.get(path);
        if (!Files.exists(p)) {
            Files.write(p, (header + System.lineSeparator()).getBytes(StandardCharsets.UTF_8));
        }
    }

    public List<Transaction> loadTransactions() {
        List<Transaction> result = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(TRANSACTIONS_FILE), StandardCharsets.UTF_8))) {
            String line = reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    result.add(Transaction.fromCsvLine(line));
                } catch (Exception parseError) {
                    System.err.println("Skipping malformed transaction line: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read transactions file: " + e.getMessage());
        }
        return result;
    }

    public void saveTransactions(List<Transaction> transactions) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(TRANSACTIONS_FILE), StandardCharsets.UTF_8))) {
            writer.write(TRANSACTIONS_HEADER);
            writer.newLine();
            for (Transaction t : transactions) {
                writer.write(t.toCsvLine());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not save transactions: " + e.getMessage(), e);
        }
    }

    public List<Budget> loadBudgets() {
        List<Budget> result = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(BUDGETS_FILE), StandardCharsets.UTF_8))) {
            String line = reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    result.add(Budget.fromCsvLine(line));
                } catch (Exception parseError) {
                    System.err.println("Skipping malformed budget line: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read budgets file: " + e.getMessage());
        }
        return result;
    }

    public void saveBudgets(List<Budget> budgets) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(BUDGETS_FILE), StandardCharsets.UTF_8))) {
            writer.write(BUDGETS_HEADER);
            writer.newLine();
            for (Budget b : budgets) {
                writer.write(b.toCsvLine());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not save budgets: " + e.getMessage(), e);
        }
    }
}
