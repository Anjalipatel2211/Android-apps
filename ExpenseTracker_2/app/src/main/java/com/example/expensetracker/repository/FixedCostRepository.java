package com.example.expensetracker.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.expensetracker.data.local.FixedCostDao;
import com.example.expensetracker.data.model.FixedCost;
import com.example.expensetracker.data.ExpenseDatabase;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedCostRepository {

    private final FixedCostDao fixedCostDao;
    private final LiveData<List<FixedCost>> allFixedCosts;
    private final LiveData<Double> totalFixedCostsAmount;
    private final ExecutorService executorService;

    public FixedCostRepository(Application application) {
        ExpenseDatabase database = ExpenseDatabase.getInstance(application);
        fixedCostDao = database.fixedCostDao();
        allFixedCosts = fixedCostDao.getAllFixedCosts();
        totalFixedCostsAmount = fixedCostDao.getTotalFixedCostsAmount();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void insert(FixedCost fixedCost) {
        executorService.execute(() -> fixedCostDao.insert(fixedCost));
    }

    public void update(FixedCost fixedCost) {
        executorService.execute(() -> fixedCostDao.update(fixedCost));
    }

    public void delete(FixedCost fixedCost) {
        executorService.execute(() -> fixedCostDao.delete(fixedCost));
    }

    public LiveData<List<FixedCost>> getAllFixedCosts() {
        return allFixedCosts;
    }

    public LiveData<Double> getTotalFixedCostsAmount() {
        return totalFixedCostsAmount;
    }

    public void deleteAll() {
        executorService.execute(fixedCostDao::deleteAll);
    }
}
