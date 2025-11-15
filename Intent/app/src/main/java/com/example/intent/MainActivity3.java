package com.example.intent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class MainActivity3 extends AppCompatActivity {

    TextInputEditText edtSurname;
    Button back;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        edtSurname = findViewById(R.id.surname).findViewById(R.id.surname);
        back = findViewById(R.id.back);

       // Send result back to MainActivity
        back.setOnClickListener(v -> {
            String surname = Objects.requireNonNull(edtSurname.getText()).toString();
            Intent resultIntent = new Intent();
            resultIntent.putExtra("surname", surname);
            setResult(RESULT_OK, resultIntent);
            finish();
        });



    }
}