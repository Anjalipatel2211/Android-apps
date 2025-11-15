package com.example.expensetracker.ui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.expensetracker.R;
import com.example.expensetracker.data.model.User;
import com.example.expensetracker.viewmodel.UserViewModel;

public class ManageAccountActivity extends AppCompatActivity {

    private EditText inputUsername, inputEmail, inputPassword;
    private CheckBox checkboxShowPassword;
    private Button btnUpdate, btnLogout;
    private UserViewModel userViewModel;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_account);

        inputUsername = findViewById(R.id.input_username);
        inputEmail = findViewById(R.id.input_email);
        inputPassword = findViewById(R.id.input_password);
        checkboxShowPassword = findViewById(R.id.checkbox_show_password);
        btnUpdate = findViewById(R.id.btn_update_account);
        btnLogout = findViewById(R.id.btn_logout);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        userViewModel.getCurrentUser().observe(this, user -> {
            if (user != null) {
                currentUser = user;
                inputUsername.setText(user.name);
                inputEmail.setText(user.email);
                inputPassword.setText(user.password);
            }
        });

        // ✅ Show/hide password toggle
        checkboxShowPassword.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                inputPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                inputPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
            inputPassword.setSelection(inputPassword.getText().length());
        });

        // ✅ Update account
        btnUpdate.setOnClickListener(v -> {
            if (currentUser != null) {
                String newName = inputUsername.getText().toString().trim();
                String newEmail = inputEmail.getText().toString().trim();
                String newPassword = inputPassword.getText().toString().trim();

                if (newName.isEmpty() || newEmail.isEmpty() || newPassword.isEmpty()) {
                    Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                    return;
                }

                currentUser.name = newName;
                currentUser.email = newEmail;
                currentUser.password = newPassword;

                userViewModel.update(currentUser);
                Toast.makeText(this, "Account updated successfully", Toast.LENGTH_SHORT).show();
            }
        });

        // ✅ Logout
        btnLogout.setOnClickListener(v -> {
            if (currentUser != null) {
                currentUser.isLoggedIn = false;
                userViewModel.update(currentUser);
            }
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
