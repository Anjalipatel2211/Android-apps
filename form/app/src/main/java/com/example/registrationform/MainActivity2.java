package com.example.registrationform;


import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    EditText etName, etNumber, etEmail, etPassword;
    RadioGroup rgGender;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        etName = findViewById(R.id.etName);
        etNumber = findViewById(R.id.etNumber);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String number = etNumber.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();


            if (name.isEmpty() || number.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity2.this, "Fill the Fields", Toast.LENGTH_SHORT).show();
            }
            else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(MainActivity2.this, "Enter a valid Email", Toast.LENGTH_SHORT).show();
            }
            else {
                // Save info to static variables
                MainActivity.regName = name;
                MainActivity.regNumber = number;
                MainActivity.regEmail = email;
                MainActivity.regPassword = password;


                Toast.makeText(MainActivity2.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                finish(); // go back to MainActivity
            }
        });
    }
}
