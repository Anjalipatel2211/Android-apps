package com.example.expensetracker.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "fixed_cost_table")
public class FixedCost {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public double amount;
    public String category;
    public int paymentDayOfMonth;
    public long lastPaymentDate;

    public FixedCost(String name, double amount, String category, int paymentDayOfMonth, long lastPaymentDate) {
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.paymentDayOfMonth = paymentDayOfMonth;
        this.lastPaymentDate = lastPaymentDate;
    }
}
