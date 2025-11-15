package com.example.expensetracker.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.expensetracker.data.model.Expense;
import com.example.expensetracker.repository.ExpenseRepository;

import java.util.List;

public class ExpenseViewModel extends AndroidViewModel {

    private final ExpenseRepository repository;
    private final LiveData<List<Expense>> allExpenses;

    public ExpenseViewModel(@NonNull Application application) {
        super(application);
        repository = new ExpenseRepository(application);
        allExpenses = repository.getAllExpenses();
    }

    // Insert
    public void insert(Expense expense) {
        repository.insert(expense);
    }

    // Update
    public void update(Expense expense) {
        repository.update(expense);
    }

    // Delete
    public void delete(Expense expense) {
        repository.delete(expense);
    }

    // Delete all
    public void deleteAll() {
        repository.deleteAll();
    }

    // Get all expenses
    public LiveData<List<Expense>> getAllExpenses() {
        return allExpenses;
    }

    // Get a single expense by ID
    public LiveData<Expense> getExpenseById(int expenseId) {
        return repository.getExpenseById(expenseId);
    }

    // Get expenses within a date range
    public LiveData<List<Expense>> getExpensesByDateRange(long startDate, long endDate) {
        return repository.getExpensesByDateRange(startDate, endDate);
    }

    public LiveData<List<Expense>> getExpensesBetweenDates(long startDate, long endDate) {
        return repository.getExpensesBetweenDates(startDate, endDate);
    }

    public LiveData<Double> getTotalSpent() {
        return repository.getTotalSpent();  // assumes repository has a query for total sum
    }

}
