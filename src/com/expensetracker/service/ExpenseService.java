package com.expensetracker.service;

import com.expensetracker.model.Category;
import com.expensetracker.model.Transaction;
import com.expensetracker.storage.FileStorage;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseService {
    private final FileStorage storage;
    private final List<Transaction> transactions;
    private int nextId;

    public ExpenseService() {
        this.storage = new FileStorage();
        this.transactions = storage.loadAll();
        this.nextId = transactions.stream()
            .mapToInt(Transaction::getId)
            .max()
            .orElse(0) + 1;
    }

    public Transaction addExpense(double amount, String description, Category category) {
        Transaction t = new Transaction(nextId++, amount, description, category, LocalDate.now());
        transactions.add(t);
        storage.saveAll(transactions);
        return t;
    }

    public boolean deleteExpense(int id) {
        boolean removed = transactions.removeIf(t -> t.getId() == id);
        if (removed) storage.saveAll(transactions);
        return removed;
    }

    public List<Transaction> getAllExpenses() {
        return Collections.unmodifiableList(transactions);
    }

    public List<Transaction> getByCategory(Category category) {
        return transactions.stream()
            .filter(t -> t.getCategory() == category)
            .collect(Collectors.toList());
    }

    public List<Transaction> getThisMonth() {
        LocalDate now = LocalDate.now();
        return transactions.stream()
            .filter(t -> t.getDate().getMonth() == now.getMonth()
                      && t.getDate().getYear() == now.getYear())
            .collect(Collectors.toList());
    }

    public double getTotalSpent() {
        return transactions.stream().mapToDouble(Transaction::getAmount).sum();
    }

    public Map<Category, Double> getSummaryByCategory() {
        Map<Category, Double> summary = new EnumMap<>(Category.class);
        for (Category c : Category.values()) summary.put(c, 0.0);
        for (Transaction t : transactions) {
            summary.merge(t.getCategory(), t.getAmount(), Double::sum);
        }
        return summary;
    }
}
