package com.example.expensetracker.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.expensetracker.data.model.FixedCost;
import java.util.List;

@Dao
public interface FixedCostDao {

    @Insert
    void insert(FixedCost fixedCost);

    @Update
    void update(FixedCost fixedCost);

    @Delete
    void delete(FixedCost fixedCost);

    @Query("SELECT * FROM fixed_cost_table ORDER BY paymentDayOfMonth ASC")
    LiveData<List<FixedCost>> getAllFixedCosts();

    @Query("SELECT SUM(amount) FROM fixed_cost_table")
    LiveData<Double> getTotalFixedCostsAmount();

    @Query("DELETE FROM fixed_cost_table")
    void deleteAll();
}
