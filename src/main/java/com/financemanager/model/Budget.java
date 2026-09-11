package com.financemanager.model;

public class Budget {

    private String category;
    private String month;   // format: yyyy-MM
    private double limitAmount;

    public Budget(String category, String month, double limitAmount) {
        this.category = category;
        this.month = month;
        this.limitAmount = limitAmount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public double getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(double limitAmount) {
        this.limitAmount = limitAmount;
    }

    private String sanitize(String value) {
        if (value == null) return "";
        return value.replace(",", ";").replace("\n", " ").trim();
    }

    public String toCsvLine() {
        return sanitize(category) + "," + month + "," + limitAmount;
    }

    public static Budget fromCsvLine(String line) {
        String[] parts = line.split(",", -1);
        String category = parts[0];
        String month = parts[1];
        double limit = Double.parseDouble(parts[2]);
        return new Budget(category, month, limit);
    }

    @Override
    public String toString() {
        return category + " | " + month + " | limit: " + limitAmount;
    }
}
