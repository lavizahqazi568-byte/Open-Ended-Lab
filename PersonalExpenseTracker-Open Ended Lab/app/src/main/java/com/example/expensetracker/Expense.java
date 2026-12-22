package com.example.expensetracker;

public class Expense {
    public long id;
    public double amount;
    public String category;
    public String description;
    public String date;

    public Expense(long id, double amount, String category, String description, String date) {
        this.id = id; this.amount = amount; this.category = category;
        this.description = description; this.date = date;
    }
    
}
