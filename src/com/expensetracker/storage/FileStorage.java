package com.expensetracker.storage;

import com.expensetracker.model.Transaction;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static final String DATA_FILE = "expenses.csv";

    public List<Transaction> loadAll() {
        List<Transaction> transactions = new ArrayList<>();
        Path path = Paths.get(DATA_FILE);

        if (!Files.exists(path)) return transactions;

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    transactions.add(Transaction.fromCsv(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not read data file. Starting fresh.");
        }

        return transactions;
    }

    public void saveAll(List<Transaction> transactions) {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(DATA_FILE))) {
            for (Transaction t : transactions) {
                writer.write(t.toCsv());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error: Could not save data. Changes may be lost.");
        }
    }
}
