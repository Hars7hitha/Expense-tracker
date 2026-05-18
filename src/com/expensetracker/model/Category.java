package com.expensetracker.model;

public enum Category {
    FOOD,
    TRANSPORT,
    ENTERTAINMENT,
    UTILITIES,
    HEALTH,
    SHOPPING,
    OTHER;

    public static Category fromString(String input) {
        try {
            return Category.valueOf(input.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return OTHER;
        }
    }
}
