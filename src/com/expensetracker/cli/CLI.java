package com.expensetracker.cli;

import com.expensetracker.model.Category;
import com.expensetracker.model.Transaction;
import com.expensetracker.service.ExpenseService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CLI {
    private final ExpenseService service;
    private final Scanner scanner;

    public CLI() {
        this.service = new ExpenseService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        printBanner();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addExpense();
                case "2" -> listExpenses();
                case "3" -> deleteExpense();
                case "4" -> viewSummary();
                case "5" -> viewThisMonth();
                case "6" -> { System.out.println("\nBye! Stay on budget. 👋"); running = false; }
                default  -> System.out.println("  ⚠  Invalid option. Try again.");
            }
        }
    }

    private void printBanner() {
        System.out.println("""
            ╔════════════════════════════════╗
            ║     💸  Expense Tracker CLI    ║
            ╚════════════════════════════════╝
            """);
    }

    private void printMenu() {
        System.out.println("""
            ─────────────────────────────────
             1. Add Expense
             2. List All Expenses
             3. Delete Expense
             4. Category Summary
             5. This Month's Expenses
             6. Exit
            ─────────────────────────────────
            > """);
        System.out.print("Choose: ");
    }

    private void addExpense() {
        System.out.print("Description: ");
        String desc = scanner.nextLine().trim();
        if (desc.isBlank()) { System.out.println("  ⚠  Description can't be empty."); return; }

        double amount;
        try {
            System.out.print("Amount (INR): ");
            amount = Double.parseDouble(scanner.nextLine().trim());
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("  ⚠  Enter a valid positive amount.");
            return;
        }

        System.out.println("Category options: " + java.util.Arrays.toString(Category.values()));
        System.out.print("Category (default OTHER): ");
        Category cat = Category.fromString(scanner.nextLine().trim());

        Transaction t = service.addExpense(amount, desc, cat);
        System.out.println("\n  ✅  Added: " + t);
    }

    private void listExpenses() {
        List<Transaction> all = service.getAllExpenses();
        if (all.isEmpty()) { System.out.println("\n  No expenses recorded yet."); return; }

        System.out.println("\n── All Expenses ──────────────────────────────────────");
        all.forEach(System.out::println);
        System.out.printf("──────────────────────────────── Total: %.2f INR%n%n", service.getTotalSpent());
    }

    private void deleteExpense() {
        System.out.print("Enter expense ID to delete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean deleted = service.deleteExpense(id);
            System.out.println(deleted ? "  ✅  Deleted #" + id : "  ⚠  ID not found.");
        } catch (NumberFormatException e) {
            System.out.println("  ⚠  Invalid ID.");
        }
    }

    private void viewSummary() {
        Map<Category, Double> summary = service.getSummaryByCategory();
        System.out.println("\n── Spending by Category ──────────────────────────────");
        summary.forEach((cat, total) -> {
            if (total > 0) System.out.printf("  %-15s : %10.2f INR%n", cat, total);
        });
        System.out.printf("  %-15s : %10.2f INR%n%n", "TOTAL", service.getTotalSpent());
    }

    private void viewThisMonth() {
        List<Transaction> monthly = service.getThisMonth();
        if (monthly.isEmpty()) { System.out.println("\n  No expenses this month."); return; }

        System.out.println("\n── This Month ────────────────────────────────────────");
        monthly.forEach(System.out::println);
        double total = monthly.stream().mapToDouble(Transaction::getAmount).sum();
        System.out.printf("────────────────────────────── Month total: %.2f INR%n%n", total);
    }
}
