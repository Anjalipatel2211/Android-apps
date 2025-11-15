package com.example.expensetracker.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.expensetracker.data.model.FixedCost;
import com.example.expensetracker.repository.FixedCostRepository;
import java.util.List;

public class FixedCostViewModel extends AndroidViewModel {

    private final FixedCostRepository repository;
    private final LiveData<List<FixedCost>> allFixedCosts;
    private final LiveData<Double> totalFixedCostsAmount;

    public FixedCostViewModel(@NonNull Application application) {
        super(application);
        repository = new FixedCostRepository(application);
        allFixedCosts = repository.getAllFixedCosts();
        totalFixedCostsAmount = repository.getTotalFixedCostsAmount();
    }

    public void insert(FixedCost fixedCost) {
        repository.insert(fixedCost);
    }

    public void update(FixedCost fixedCost) {
        repository.update(fixedCost);
    }

    public void delete(FixedCost fixedCost) {
        repository.delete(fixedCost);
    }

    public LiveData<List<FixedCost>> getAllFixedCosts() {
        return allFixedCosts;
    }

    public LiveData<Double> getTotalFixedCostsAmount() {
        return totalFixedCostsAmount;
    }

    public void deleteAll() {
        repository.deleteAll();
    }
}
