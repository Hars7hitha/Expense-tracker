package com.expensetracker.model;

import java.time.LocalDate;

public class Transaction {
    private final int id;
    private final double amount;
    private final String description;
    private final Category category;
    private final LocalDate date;

    public Transaction(int id, double amount, String description, Category category, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.date = date;
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public LocalDate getDate() { return date; }

    // CSV format: id,amount,description,category,date
    public String toCsv() {
        return id + "," + amount + "," + description + "," + category + "," + date;
    }

    public static Transaction fromCsv(String line) {
        String[] parts = line.split(",", 5);
        return new Transaction(
            Integer.parseInt(parts[0]),
            Double.parseDouble(parts[1]),
            parts[2],
            Category.fromString(parts[3]),
            LocalDate.parse(parts[4])
        );
    }

    @Override
    public String toString() {
        return String.format("[#%d] %-20s | %8.2f INR | %-15s | %s",
            id, description, amount, category, date);
    }
}
