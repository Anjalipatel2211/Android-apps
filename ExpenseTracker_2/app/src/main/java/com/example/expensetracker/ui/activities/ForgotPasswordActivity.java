package com.example.expensetracker.ui.activities;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.expensetracker.R;
import androidx.lifecycle.ViewModelProvider;
import com.example.expensetracker.viewmodel.UserViewModel;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText inputEmail, inputNewPassword;
    private Button btnVerifyEmail, btnResetPassword;
    private UserViewModel userViewModel;
    private boolean verified = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        inputEmail = findViewById(R.id.input_email);
        inputNewPassword = findViewById(R.id.input_new_password);
        btnVerifyEmail = findViewById(R.id.btn_verify_email);
        btnResetPassword = findViewById(R.id.btn_reset_password);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        btnVerifyEmail.setOnClickListener(v -> verifyEmail());
        btnResetPassword.setOnClickListener(v -> resetPassword());
    }

    private void verifyEmail() {
        String email = inputEmail.getText().toString().trim();
        new Thread(() -> {
            boolean exists = userViewModel.getUserByEmail(email) != null;
            runOnUiThread(() -> {
                if (exists) {
                    verified = true;
                    Toast.makeText(this, "Verification email sent (mock)", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Email not found", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void resetPassword() {
        if (!verified) {
            Toast.makeText(this, "Please verify your email first", Toast.LENGTH_SHORT).show();
            return;
        }

        String email = inputEmail.getText().toString().trim();
        String newPassword = inputNewPassword.getText().toString().trim();

        new Thread(() -> {
            userViewModel.updatePassword(email, newPassword);
            runOnUiThread(() -> {
                Toast.makeText(this, "Password updated!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}
