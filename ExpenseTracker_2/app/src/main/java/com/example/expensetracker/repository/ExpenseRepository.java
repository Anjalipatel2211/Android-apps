package com.example.expensetracker.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.expensetracker.data.ExpenseDatabase;
import com.example.expensetracker.data.local.ExpenseDao;
import com.example.expensetracker.data.model.Expense;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExpenseRepository {

    private final ExpenseDao expenseDao;
    private final LiveData<List<Expense>> allExpenses;
    private final ExecutorService executorService;

    public ExpenseRepository(Application application) {
        ExpenseDatabase database = ExpenseDatabase.getInstance(application);
        expenseDao = database.expenseDao();
        allExpenses = expenseDao.getAllExpenses();
        executorService = Executors.newSingleThreadExecutor();
    }

    // Insert
    public void insert(Expense expense) {
        executorService.execute(() -> expenseDao.insert(expense));
    }

    // Update
    public void update(Expense expense) {
        executorService.execute(() -> expenseDao.update(expense));
    }

    // Delete
    public void delete(Expense expense) {
        executorService.execute(() -> expenseDao.delete(expense));
    }

    // Delete all
    public void deleteAll() {
        executorService.execute(expenseDao::deleteAll);
    }

    // Get all expenses
    public LiveData<List<Expense>> getAllExpenses() {
        return allExpenses;
    }

    // Get expense by ID
    public LiveData<Expense> getExpenseById(int expenseId) {
        return expenseDao.getExpenseById(expenseId);
    }

    // Get expenses within a specific date range
    public LiveData<List<Expense>> getExpensesByDateRange(long startDate, long endDate) {
        return expenseDao.getExpensesByDateRange(startDate, endDate);
    }

    public LiveData<List<Expense>> getExpensesBetweenDates(long startDate, long endDate) {
        return expenseDao.getExpensesBetweenDates(startDate, endDate);
    }

    public LiveData<Double> getTotalSpent() {
        return expenseDao.getTotalSpent();
    }


}
