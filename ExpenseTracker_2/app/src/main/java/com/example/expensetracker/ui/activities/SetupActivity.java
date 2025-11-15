package com.example.expensetracker.ui.activities;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.expensetracker.R;
import com.example.expensetracker.data.model.FixedCost;
import com.example.expensetracker.data.model.User;
import com.example.expensetracker.viewmodel.FixedCostViewModel;
import com.example.expensetracker.viewmodel.UserViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class SetupActivity extends AppCompatActivity {

    private EditText inputMonthlyBudget;
    private Button btnSaveSetup, btnAddFixedCost;
    private LinearLayout fixedCostContainer;

    private UserViewModel userViewModel;
    private FixedCostViewModel fixedCostViewModel;

    private User currentUser;
    private boolean fromSettings = false;

    private final List<View> fixedCostViews = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setup);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        fixedCostViewModel = new ViewModelProvider(this).get(FixedCostViewModel.class);

        inputMonthlyBudget = findViewById(R.id.input_monthly_budget_setup);
        fixedCostContainer = findViewById(R.id.fixed_cost_container);
        btnAddFixedCost = findViewById(R.id.btn_add_fixed_cost);
        btnSaveSetup = findViewById(R.id.btn_save_setup);

        fromSettings = getIntent().getBooleanExtra("from_settings", false);

        userViewModel.getCurrentUser().observe(this, user -> {
            if (user != null) {
                currentUser = user;
                inputMonthlyBudget.setText(String.valueOf(user.monthlyBudget));

                // only auto-open dashboard if not from settings
                if (!fromSettings && user.isLoggedIn && user.monthlyBudget > 0.0) {
                    goToMainActivity();
                }
            }
        });

        fixedCostViewModel.getAllFixedCosts().observe(this, this::showFixedCosts);

        btnAddFixedCost.setOnClickListener(v -> addFixedCostInput(null));
        btnSaveSetup.setOnClickListener(v -> saveSetupAndContinue());

        if (fromSettings) {
            btnSaveSetup.setText("Update Fixed Costs");
        }
    }

    private void showFixedCosts(List<FixedCost> costs) {
        fixedCostContainer.removeAllViews();
        fixedCostViews.clear();

        if (costs == null || costs.isEmpty()) {
            addFixedCostInput(null);
        } else {
            for (FixedCost cost : costs) {
                addFixedCostInput(cost);
            }
        }
    }

    private void addFixedCostInput(FixedCost existingCost) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View view = inflater.inflate(R.layout.item_fixed_cost, fixedCostContainer, false);

        TextView tvNumber = view.findViewById(R.id.text_fixed_cost_number);
        EditText inputName = view.findViewById(R.id.input_fixed_cost_name);
        EditText inputAmount = view.findViewById(R.id.input_fixed_cost_amount);
        EditText inputDate = view.findViewById(R.id.input_last_payment_date);
        Button btnRemove = view.findViewById(R.id.btn_remove_cost);

        tvNumber.setText("Fixed Cost " + (fixedCostViews.size() + 1));
        inputDate.setFocusable(false);
        inputDate.setClickable(true);
        inputDate.setOnClickListener(v -> showDatePickerDialog(inputDate));

        btnRemove.setOnClickListener(v -> {
            fixedCostContainer.removeView(view);
            fixedCostViews.remove(view);
            refreshLabels();
        });

        if (existingCost != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            inputName.setText(existingCost.name);
            inputAmount.setText(String.valueOf(existingCost.amount));
            inputDate.setText(sdf.format(existingCost.lastPaymentDate));
            inputDate.setTag(existingCost.lastPaymentDate);
        }

        fixedCostContainer.addView(view);
        fixedCostViews.add(view);
    }

    private void refreshLabels() {
        for (int i = 0; i < fixedCostViews.size(); i++) {
            TextView tv = fixedCostViews.get(i).findViewById(R.id.text_fixed_cost_number);
            tv.setText("Fixed Cost " + (i + 1));
        }
    }

    private void showDatePickerDialog(EditText dateField) {
        Calendar c = Calendar.getInstance();
        Object tag = dateField.getTag();
        if (tag instanceof Long) c.setTimeInMillis((Long) tag);

        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog picker = new DatePickerDialog(this,
                (view, y, m, d) -> {
                    Calendar selected = Calendar.getInstance();
                    selected.set(y, m, d);
                    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
                    dateField.setText(sdf.format(selected.getTime()));
                    dateField.setTag(selected.getTimeInMillis());
                }, year, month, day);
        picker.show();
    }

    private void saveSetupAndContinue() {
        if (currentUser == null) {
            Toast.makeText(this, "User not loaded.", Toast.LENGTH_SHORT).show();
            return;
        }

        String budgetStr = inputMonthlyBudget.getText().toString().trim();
        if (budgetStr.isEmpty()) {
            Toast.makeText(this, "Please enter monthly income.", Toast.LENGTH_SHORT).show();
            return;
        }

        double monthlyBudget;
        try {
            monthlyBudget = Double.parseDouble(budgetStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid budget amount.", Toast.LENGTH_SHORT).show();
            return;
        }

        List<FixedCost> newFixedCosts = new ArrayList<>();

        for (View view : fixedCostViews) {
            EditText nameField = view.findViewById(R.id.input_fixed_cost_name);
            EditText amountField = view.findViewById(R.id.input_fixed_cost_amount);
            EditText dateField = view.findViewById(R.id.input_last_payment_date);

            String name = nameField.getText().toString().trim();
            String amtStr = amountField.getText().toString().trim();
            Object dateTag = dateField.getTag();

            if (name.isEmpty() && amtStr.isEmpty() && dateTag == null) continue;
            if (name.isEmpty() || amtStr.isEmpty() || dateTag == null) {
                Toast.makeText(this, "Please fill all fields for each fixed cost.", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double amount = Double.parseDouble(amtStr);
                long lastDate = (long) dateTag;
                newFixedCosts.add(new FixedCost(name, amount, "Fixed Cost", 1, lastDate));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid amount.", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        currentUser.monthlyBudget = monthlyBudget;
        currentUser.isLoggedIn = true;
        userViewModel.update(currentUser);

        fixedCostViewModel.deleteAll();
        for (FixedCost fc : newFixedCosts) fixedCostViewModel.insert(fc);

        Toast.makeText(this, fromSettings ? "Fixed costs updated!" : "Setup complete!", Toast.LENGTH_LONG).show();

        if (!fromSettings) {
            goToMainActivity();
        } else {
            finish();
        }
    }

    private void goToMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
