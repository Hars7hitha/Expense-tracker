# 💸 Expense Tracker CLI

A lightweight command-line expense tracker built in Java. Tracks your spending by category, persists data locally via CSV, and gives you a quick monthly summary — no database, no dependencies, just Java.

## Features

- Add expenses with description, amount, and category
- View all expenses with running total
- Filter by current month
- Category-wise spending summary
- Delete entries by ID
- Data persists between runs (`expenses.csv`)

## Project Structure

```
src/com/expensetracker/
├── Main.java               # Entry point
├── model/
│   ├── Transaction.java    # Expense model (id, amount, desc, category, date)
│   └── Category.java       # Enum: FOOD, TRANSPORT, HEALTH, etc.
├── service/
│   └── ExpenseService.java # Business logic (add, delete, summarize)
├── storage/
│   └── FileStorage.java    # CSV read/write for persistence
└── cli/
    └── CLI.java            # Interactive command-line interface
```

## Getting Started

**Requirements:** Java 17+

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/expense-tracker.git
cd expense-tracker

# Compile
javac -d out -sourcepath src src/com/expensetracker/Main.java

# Run
java -cp out com.expensetracker.Main
```

## Usage

```
╔════════════════════════════════╗
║     💸  Expense Tracker CLI    ║
╚════════════════════════════════╝

Choose:
 1. Add Expense
 2. List All Expenses
 3. Delete Expense
 4. Category Summary
 5. This Month's Expenses
 6. Exit
```

### Example

```
Choose: 1
Description: Lunch at office
Amount (INR): 180
Category (default OTHER): FOOD

  ✅  Added: [#1] Lunch at office      |   180.00 INR | FOOD            | 2025-05-18
```

## Design Decisions

- **Layered architecture** (model → service → storage → CLI) to keep concerns separate
- **Enum for categories** instead of raw strings to prevent invalid inputs
- **CSV persistence** — no external libraries needed, keeps it portable
- **`Collections.unmodifiableList`** on public reads to prevent accidental mutation

## Possible Extensions

- [ ] Budget limit alerts per category
- [ ] Export to PDF/Excel
- [ ] Monthly comparison reports
- [ ] Unit tests with JUnit 5

## Tech Stack

- Java 17
- No external dependencies
