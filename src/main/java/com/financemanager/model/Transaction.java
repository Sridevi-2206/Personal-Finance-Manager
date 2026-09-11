package com.financemanager.model;

import java.time.LocalDate;

public class Transaction {

    private int id;
    private TransactionType type;
    private String category;
    private double amount;
    private LocalDate date;
    private String note;

    public Transaction(int id, TransactionType type, String category, double amount, LocalDate date, String note) {
        this.id = id;
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.note = note;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    // Converts to a single CSV line. Commas in note/category are replaced to keep parsing simple.
    public String toCsvLine() {
        return id + "," + type + "," + sanitize(category) + "," + amount + "," + date + "," + sanitize(note);
    }

    private String sanitize(String value) {
        if (value == null) return "";
        return value.replace(",", ";").replace("\n", " ").trim();
    }

    public static Transaction fromCsvLine(String line) {
        String[] parts = line.split(",", -1);
        int id = Integer.parseInt(parts[0]);
        TransactionType type = TransactionType.valueOf(parts[1]);
        String category = parts[2];
        double amount = Double.parseDouble(parts[3]);
        LocalDate date = LocalDate.parse(parts[4]);
        String note = parts.length > 5 ? parts[5] : "";
        return new Transaction(id, type, category, amount, date, note);
    }

    @Override
    public String toString() {
        return String.format("[#%d] %s | %s | %.2f | %s | %s", id, type, category, amount, date, note);
    }
}
