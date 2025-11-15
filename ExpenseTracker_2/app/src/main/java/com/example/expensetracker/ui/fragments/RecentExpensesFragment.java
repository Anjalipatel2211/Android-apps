package com.example.expensetracker.ui.fragments;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.expensetracker.R;
import com.example.expensetracker.data.model.Expense;
import com.example.expensetracker.ui.activities.AddExpenseActivity;
import com.example.expensetracker.ui.adapters.ExpenseAdapter;
import com.example.expensetracker.viewmodel.ExpenseViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.DateFormatSymbols;
import java.util.Calendar;

public class RecentExpensesFragment extends Fragment {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAddExpense;
    private ExpenseAdapter adapter;
    private ExpenseViewModel viewModel;
    private Button btnSelectMonth;
    private TextView tvSelectedMonth;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_recent_expenses, container, false);

        // Initialize views
        recyclerView = view.findViewById(R.id.recycler_expenses);
        fabAddExpense = view.findViewById(R.id.fab_add_expense);
        btnSelectMonth = view.findViewById(R.id.btn_select_month);
        tvSelectedMonth = view.findViewById(R.id.tv_selected_month);

        // RecyclerView setup
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ExpenseAdapter(getContext(), new ExpenseAdapter.OnExpenseClickListener() {
            @Override
            public void onEdit(Expense expense) {
                Intent intent = new Intent(getContext(), AddExpenseActivity.class);
                intent.putExtra("expense_id", expense.getId());
                startActivity(intent);
            }

            @Override
            public void onDelete(Expense expense) {
                viewModel.delete(expense);
                Toast.makeText(getContext(), "Expense deleted", Toast.LENGTH_SHORT).show();
            }
        });
        recyclerView.setAdapter(adapter);

        // ViewModel setup
        viewModel = new ViewModelProvider(this).get(ExpenseViewModel.class);

        // Observe all expenses initially
        viewModel.getAllExpenses().observe(getViewLifecycleOwner(), adapter::setExpenses);

        // Month selection button
        btnSelectMonth.setOnClickListener(v -> showMonthPicker());

        // FAB to add expense
        fabAddExpense.setOnClickListener(v ->
                startActivity(new Intent(getContext(), AddExpenseActivity.class))
        );

        return view;
    }

    private void showMonthPicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);

        DatePickerDialog picker = new DatePickerDialog(
                requireContext(),
                (view, year1, month1, dayOfMonth) -> {
                    // Set start of selected month
                    Calendar start = Calendar.getInstance();
                    start.set(year1, month1, 1, 0, 0, 0);
                    start.set(Calendar.MILLISECOND, 0);

                    // Set end of selected month
                    Calendar end = Calendar.getInstance();
                    end.set(year1, month1, start.getActualMaximum(Calendar.DAY_OF_MONTH), 23, 59, 59);
                    end.set(Calendar.MILLISECOND, 999);

                    long startDate = start.getTimeInMillis();
                    long endDate = end.getTimeInMillis();

                    observeExpensesByRange(startDate, endDate);

                    // Update selected month text
                    String monthName = new DateFormatSymbols().getMonths()[month1];
                    tvSelectedMonth.setText(monthName + " " + year1);

                    Toast.makeText(requireContext(),
                            "Showing expenses for " + monthName + " " + year1,
                            Toast.LENGTH_SHORT).show();
                },
                year, month, calendar.get(Calendar.DAY_OF_MONTH)
        );

        picker.setTitle("Select Month");
        picker.show();
    }

    private void observeExpensesByRange(long startDate, long endDate) {
        viewModel.getExpensesByDateRange(startDate, endDate)
                .observe(getViewLifecycleOwner(), adapter::setExpenses);
    }
}
