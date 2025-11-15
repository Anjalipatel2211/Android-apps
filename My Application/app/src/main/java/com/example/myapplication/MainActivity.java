package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Ensure you have a package name like 'com.example.webpage' and the layout is 'activity_main'
        setContentView(R.layout.activity_main);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button btnExternalWeb = findViewById(R.id.btn_external_web);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button btnLocalPage = findViewById(R.id.btn_local_page);

        // Click listener for "Web Page" (Google.com)
        btnExternalWeb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Launch the WebViewActivity
                Intent intent = new Intent(MainActivity.this, WebViewActivity.class);
                startActivity(intent);
            }
        });

        // Click listener for "My Page" (Local HTML)
        btnLocalPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Launch the MyPageActivity
                Intent intent = new Intent(MainActivity.this, MyPageActivity.class);
                startActivity(intent);
            }
        });
    }
}
