package com.example.expensetracker.ui.fragments;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import android.preference.PreferenceManager;

import com.example.expensetracker.R;
import com.example.expensetracker.data.model.FixedCost;
import com.example.expensetracker.ui.notifications.NotificationReceiver;
import com.example.expensetracker.ui.activities.ManageAccountActivity;
import com.example.expensetracker.ui.activities.SetupActivity;
import com.example.expensetracker.viewmodel.ExpenseViewModel;
import com.example.expensetracker.viewmodel.FixedCostViewModel;
import com.example.expensetracker.viewmodel.UserViewModel;

import java.util.Calendar;

public class AccountSettingsFragment extends Fragment {

    private Switch switchBudgetAlert, switchPaymentReminder;
    private ExpenseViewModel expenseViewModel;
    private FixedCostViewModel fixedCostViewModel;
    private UserViewModel userViewModel;
    private double monthlyBudget = 0.0;

    private static final String PREF_BUDGET_ALERT = "pref_budget_alert";
    private static final String PREF_PAYMENT_REMINDER = "pref_payment_reminder";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_account_settings, container, false);

        // Initialize switches and buttons
        switchBudgetAlert = view.findViewById(R.id.switch_budget_alert);
        switchPaymentReminder = view.findViewById(R.id.switch_payment_reminder);
        Button btnManageAccount = view.findViewById(R.id.btn_manage_account);
        Button btnManageFixedCost = view.findViewById(R.id.btn_manage_fixed_cost);

        // Initialize SharedPreferences
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(requireContext());

        // Restore switch states
        switchBudgetAlert.setChecked(prefs.getBoolean(PREF_BUDGET_ALERT, false));
        switchPaymentReminder.setChecked(prefs.getBoolean(PREF_PAYMENT_REMINDER, false));

        // ViewModels
        expenseViewModel = new ViewModelProvider(requireActivity()).get(ExpenseViewModel.class);
        fixedCostViewModel = new ViewModelProvider(requireActivity()).get(FixedCostViewModel.class);
        userViewModel = new ViewModelProvider(requireActivity()).get(UserViewModel.class);

        // Load monthly budget
        userViewModel.getCurrentUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                monthlyBudget = user.monthlyBudget;
            }
        });

        // Manage Account button
        btnManageAccount.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), ManageAccountActivity.class)));

        // Manage Fixed Cost button
        btnManageFixedCost.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), SetupActivity.class);
            intent.putExtra("from_settings", true);
            startActivity(intent);
        });

        // Budget Alert toggle
        switchBudgetAlert.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean(PREF_BUDGET_ALERT, isChecked).apply(); // save state
            if (isChecked) checkBudgetAlert();
            else Toast.makeText(getContext(), "Budget alerts turned off", Toast.LENGTH_SHORT).show();
        });

        // Payment Reminder toggle
        switchPaymentReminder.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean(PREF_PAYMENT_REMINDER, isChecked).apply(); // save state
            if (isChecked) schedulePaymentReminders();
            else Toast.makeText(getContext(), "Payment reminders turned off", Toast.LENGTH_SHORT).show();
        });

        return view;
    }

    // 🔔 Budget Alert: Notify when 80% of budget spent
    private void checkBudgetAlert() {
        expenseViewModel.getTotalSpent().observe(getViewLifecycleOwner(), total -> {
            if (total == null) total = 0.0;

            if (monthlyBudget == 0.0) {
                Toast.makeText(getContext(), "Please set your monthly budget first", Toast.LENGTH_SHORT).show();
                return;
            }

            if (total >= monthlyBudget * 0.8) {
                Toast.makeText(getContext(),
                        "⚠️ You've reached 80% of your monthly budget!",
                        Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getContext(),
                        "You're under 80% of your budget. Keep tracking wisely!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 💸 Payment Reminders: Notify before due date
    private void schedulePaymentReminders() {
        fixedCostViewModel.getAllFixedCosts().observe(getViewLifecycleOwner(), costs -> {
            if (costs == null || costs.isEmpty()) {
                Toast.makeText(getContext(), "No fixed costs found to schedule reminders", Toast.LENGTH_SHORT).show();
                return;
            }
            for (FixedCost cost : costs) {
                scheduleNotification(cost);
            }
            Toast.makeText(getContext(), "Payment reminders set for fixed costs", Toast.LENGTH_SHORT).show();
        });
    }

    private void scheduleNotification(FixedCost cost) {
        Context context = requireContext();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(cost.lastPaymentDate);

        // Reminder 1 day before due date
        calendar.add(Calendar.DAY_OF_MONTH, -1);

        Intent intent = new Intent(context, NotificationReceiver.class);
        intent.putExtra("title", "Payment Reminder");
        intent.putExtra("message", "Your fixed cost \"" + cost.name + "\" is due tomorrow.");

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                (int) cost.id,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        if (alarmManager != null) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    if (alarmManager.canScheduleExactAlarms()) {
                        alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
                    } else {
                        alarmManager.set(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
                        Toast.makeText(context, "Exact alarm permission not granted, using normal reminder", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
                }
            } catch (SecurityException e) {
                e.printStackTrace();
                Toast.makeText(context, "Unable to schedule reminder: permission denied", Toast.LENGTH_LONG).show();
            }
        }
    }
}
