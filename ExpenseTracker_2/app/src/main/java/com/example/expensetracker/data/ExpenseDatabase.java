package com.example.expensetracker.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.expensetracker.data.local.ExpenseDao;
import com.example.expensetracker.data.model.Expense;
import com.example.expensetracker.data.local.FixedCostDao;
import com.example.expensetracker.data.local.UserDao;
import com.example.expensetracker.data.model.FixedCost;
import com.example.expensetracker.data.model.User;

// FIX: Added exportSchema = false and retained the correct version and entities.
@Database(entities = {Expense.class, User.class, FixedCost.class}, version = 3, exportSchema = false)
public abstract class ExpenseDatabase extends RoomDatabase{

    private static ExpenseDatabase instance;

    // Abstract DAO methods
    public abstract UserDao userDao();
    public abstract FixedCostDao fixedCostDao();
    public abstract ExpenseDao expenseDao();

    public static synchronized ExpenseDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            ExpenseDatabase.class, "expense_database")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
