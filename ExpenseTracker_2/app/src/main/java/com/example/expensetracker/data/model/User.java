package com.example.expensetracker.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_table")
public class User {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String email;
    public String password;
    public String currency;
    public double monthlyBudget; // New: Total monthly budget
    public boolean isLoggedIn; // New: Simple local login status

    // For Room: Required public constructor
    public User(String name, String email, String password, String currency, double monthlyBudget, boolean isLoggedIn) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.currency = currency;
        this.monthlyBudget = monthlyBudget;
        this.isLoggedIn = isLoggedIn;
    }

}
