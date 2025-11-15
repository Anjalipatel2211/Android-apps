package com.example.expensetracker.ui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Patterns;
import android.widget.*;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.expensetracker.R;
import com.example.expensetracker.data.model.User;
import com.example.expensetracker.viewmodel.UserViewModel;

public class LoginActivity extends AppCompatActivity {

    private EditText inputEmail, inputPassword;
    private Button btnLogin, btnRegister;
    private TextView tvForgotPassword;
    private CheckBox checkboxShowPassword;
    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        inputEmail = findViewById(R.id.input_login_email);
        inputPassword = findViewById(R.id.input_login_password);
        btnLogin = findViewById(R.id.btn_login);
        btnRegister = findViewById(R.id.btn_register);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
        checkboxShowPassword = findViewById(R.id.checkbox_show_password);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        checkboxShowPassword.setOnCheckedChangeListener((buttonView, isChecked) -> {
            inputPassword.setInputType(isChecked ?
                    InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD :
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            inputPassword.setSelection(inputPassword.getText().length());
        });

        btnLogin.setOnClickListener(v -> loginUser());
        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
        tvForgotPassword.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }

    private void loginUser() {
        String email = inputEmail.getText().toString().trim();
        String password = inputPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Invalid email", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            User user = userViewModel.loginUser(email, password);
            runOnUiThread(() -> {
                if (user != null) {
                    // ✅ Mark as logged in locally
                    user.isLoggedIn = true;
                    userViewModel.update(user);

                    Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

                    // ✅ Go to SetupActivity after login
                    Intent intent = new Intent(this, SetupActivity.class);
                    intent.putExtra("from_settings", false);
                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }
}
