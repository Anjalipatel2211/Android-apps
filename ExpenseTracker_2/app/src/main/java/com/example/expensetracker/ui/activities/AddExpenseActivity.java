package com.example.expensetracker.ui.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.expensetracker.R;
import com.example.expensetracker.data.model.Expense;
import com.example.expensetracker.viewmodel.ExpenseViewModel;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {

    private EditText inputTitle, inputAmount, inputNotes;
    private Spinner spinnerCategory;
    private Button btnSave, btnSelectDate;
    private TextView tvSelectedDate;
    private ExpenseViewModel viewModel;

    private int expenseId = -1;
    private long selectedDateMillis; // store chosen date

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_expense);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        inputTitle = findViewById(R.id.input_title);
        inputAmount = findViewById(R.id.input_amount);
        inputNotes = findViewById(R.id.input_notes);
        spinnerCategory = findViewById(R.id.spinner_category);
        btnSave = findViewById(R.id.btn_save_expense);
        btnSelectDate = findViewById(R.id.btn_select_date);
        tvSelectedDate = findViewById(R.id.tv_selected_date);

        // Spinner setup
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.categories_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // ViewModel
        viewModel = new ViewModelProvider(this).get(ExpenseViewModel.class);

        // Default date = today
        selectedDateMillis = System.currentTimeMillis();
        updateDateText(selectedDateMillis);

        // Date picker
        btnSelectDate.setOnClickListener(v -> showDatePickerDialog());

        // Check edit mode
        expenseId = getIntent().getIntExtra("expense_id", -1);
        if (expenseId != -1) {
            viewModel.getExpenseById(expenseId).observe(this, expense -> {
                if (expense != null) {
                    inputTitle.setText(expense.getTitle());
                    inputAmount.setText(String.valueOf(expense.getAmount()));
                    inputNotes.setText(expense.getNotes());
                    updateDateText(expense.getDate());
                    selectedDateMillis = expense.getDate();

                    // Set category spinner
                    ArrayAdapter<CharSequence> spinAdapter = (ArrayAdapter<CharSequence>) spinnerCategory.getAdapter();
                    int position = spinAdapter.getPosition(expense.getCategory());
                    spinnerCategory.setSelection(position);

                    btnSave.setText("Update Expense");
                }
            });
        }

        // Save or update
        btnSave.setOnClickListener(v -> saveOrUpdateExpense());
    }

    private void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(selectedDateMillis);

        DatePickerDialog datePicker = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    Calendar selected = Calendar.getInstance();
                    selected.set(year, month, dayOfMonth, 0, 0, 0);
                    selected.set(Calendar.MILLISECOND, 0);

                    selectedDateMillis = selected.getTimeInMillis();
                    updateDateText(selectedDateMillis);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        datePicker.show();
    }

    private void updateDateText(long millis) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        String formattedDate = sdf.format(millis);
        tvSelectedDate.setText("Date: " + formattedDate);
    }

    private void saveOrUpdateExpense() {
        String title = inputTitle.getText().toString().trim();
        String amountStr = inputAmount.getText().toString().trim();
        String category = spinnerCategory.getSelectedItem().toString();
        String notes = inputNotes.getText().toString().trim();

        if (title.isEmpty() || amountStr.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        Expense expense = new Expense(title, amount, category, selectedDateMillis, notes);

        if (expenseId == -1) {
            viewModel.insert(expense);
            Toast.makeText(this, "Expense added", Toast.LENGTH_SHORT).show();
        } else {
            expense.setId(expenseId);
            viewModel.update(expense);
            Toast.makeText(this, "Expense updated", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
