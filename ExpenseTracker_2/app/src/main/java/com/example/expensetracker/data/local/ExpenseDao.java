package com.example.expensetracker.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.expensetracker.data.model.Expense;

import java.util.List;

@Dao
public interface ExpenseDao {

    // Insert a new expense
    @Insert
    void insert(Expense expense);

    // Update an existing expense
    @Update
    void update(Expense expense);

    // Delete a specific expense
    @Delete
    void delete(Expense expense);

    // Delete all expenses
    @Query("DELETE FROM expenses_table")
    void deleteAll();

    // Fetch all expenses
    @Query("SELECT * FROM expenses_table ORDER BY id DESC")
    LiveData<List<Expense>> getAllExpenses();

    // Fetch expenses between two timestamps (for filtering)
    @Query("SELECT * FROM expenses_table WHERE date >= :startDate AND date < :endDate ORDER BY date DESC")
    LiveData<List<Expense>> getExpensesByDateRange(long startDate, long endDate);

    // Fetch single expense by ID (for editing)
    @Query("SELECT * FROM expenses_table WHERE id = :expenseId LIMIT 1")
    LiveData<Expense> getExpenseById(int expenseId);

    @Query("SELECT * FROM expenses_table WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    LiveData<List<Expense>> getExpensesBetweenDates(long startDate, long endDate);

    @Query("SELECT SUM(amount) FROM expenses_table")
    LiveData<Double> getTotalSpent();


}
