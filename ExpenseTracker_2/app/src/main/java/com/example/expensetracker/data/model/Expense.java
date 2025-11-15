package com.example.expensetracker.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "expenses_table")
public class Expense {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public double amount;
    public String category;
    public long date;
    public String notes;

    public  Expense(String title, double amount, String category, long date, String notes) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.notes = notes;
    }
    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public long getDate() { return date; }
    public String getNotes() { return notes; }

    // Optional Setter (if needed)
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setCategory(String category) { this.category = category; }
    public void setDate(long date) { this.date = date; }
    public void setNotes(String notes) { this.notes = notes; }

}
