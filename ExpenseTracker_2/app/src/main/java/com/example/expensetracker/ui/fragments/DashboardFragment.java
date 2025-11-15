package com.example.expensetracker.ui.fragments;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProvider;

import com.example.expensetracker.R;
import com.example.expensetracker.data.model.Expense;
import com.example.expensetracker.data.model.User;
import com.example.expensetracker.ui.activities.AddExpenseActivity;
import com.example.expensetracker.viewmodel.ExpenseViewModel;
import com.example.expensetracker.viewmodel.FixedCostViewModel;
import com.example.expensetracker.viewmodel.UserViewModel;


import java.util.List;


public class DashboardFragment extends Fragment {

    private TextView textTotalBudget, textFixedCost, textAvailableIncome, textTotalSpent, textRemaining;
    private Button btnAddExpense;

    private ExpenseViewModel expenseViewModel;
    private UserViewModel userViewModel;
    private FixedCostViewModel fixedCostViewModel;



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        textTotalBudget = view.findViewById(R.id.text_total_budget);
        textFixedCost = view.findViewById(R.id.text_total_fixed_cost);
        textAvailableIncome = view.findViewById(R.id.text_available_income);
        textTotalSpent = view.findViewById(R.id.text_total_spent);
        textRemaining = view.findViewById(R.id.text_remaining);
        btnAddExpense = view.findViewById(R.id.btn_add_expense);


        expenseViewModel = new ViewModelProvider(this).get(ExpenseViewModel.class);
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        fixedCostViewModel = new ViewModelProvider(this).get(FixedCostViewModel.class);

        setupDataObservation();

        btnAddExpense.setOnClickListener(v ->
                startActivity(new Intent(getContext(), AddExpenseActivity.class))
        );

        return view;
    }

    private void setupDataObservation() {

        LiveData<List<Expense>> expenseLiveData = expenseViewModel.getAllExpenses();
        LiveData<User> userLiveData = userViewModel.getCurrentUser();
        LiveData<Double> fixedCostLiveData = fixedCostViewModel.getTotalFixedCostsAmount();

        MediatorLiveData<Object> combinedLiveData = new MediatorLiveData<>();
        combinedLiveData.addSource(expenseLiveData, combinedLiveData::setValue);
        combinedLiveData.addSource(userLiveData, combinedLiveData::setValue);
        combinedLiveData.addSource(fixedCostLiveData, combinedLiveData::setValue);

        combinedLiveData.observe(getViewLifecycleOwner(), unused -> {
            User user = userLiveData.getValue();
            List<Expense> expenses = expenseLiveData.getValue();
            Double totalFixedCosts = fixedCostLiveData.getValue();

            if (user == null || expenses == null) return;

            double actualFixedCosts = totalFixedCosts != null ? totalFixedCosts : 0.0;

            String currency = user.currency;
            double totalBudget = user.monthlyBudget;
            double availableIncome = totalBudget - actualFixedCosts;

            double totalSpent = 0;
            for (Expense expense : expenses) totalSpent += expense.amount;

            double remainingBalance = availableIncome - totalSpent;

            textTotalBudget.setText(currency + " " + String.format("%.2f", totalBudget));
            textFixedCost.setText(currency + " " + String.format("%.2f", actualFixedCosts));
            textAvailableIncome.setText(currency + " " + String.format("%.2f", availableIncome));
            textTotalSpent.setText(currency + " " + String.format("%.2f", totalSpent));
            textRemaining.setText(currency + " " + String.format("%.2f", remainingBalance));


        });
    }



}
