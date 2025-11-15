package com.example.registrationform;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    TextView textviewInfo;
    Button btnGoBack;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        textviewInfo = findViewById(R.id.textviewInfo);
        btnGoBack = findViewById(R.id.btnGoBack);

        String info = "Name: " + MainActivity.regName + "\n"
                + "Phone: " + MainActivity.regNumber + "\n"
                + "Email: " + MainActivity.regEmail;

        textviewInfo.setText(info);

        btnGoBack.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity3.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }
}
