package com.example.intent;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    TextView txtMsg;
    Button btnCall , btnfriend , btnweb , btnmap , btnmsg ;

    @SuppressLint({"MissingInflatedId", "SetTextI18n", "QueryPermissionsNeeded"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtMsg = findViewById(R.id.txtMsg);
        String name = getIntent().getStringExtra("name");
        txtMsg.setText("Hello, " + name);
        btnCall = findViewById(R.id.btncall);
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException ignored) {

            }
        });

        btnfriend = findViewById(R.id.btnfriend);
        btnfriend.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:9662049927"));
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException ignored) {

            }
        });

        btnweb = findViewById(R.id.btnweb);
        btnweb.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.amazon.in"));
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException ignored) {

            }
        });


        btnmap = findViewById(R.id.btnmap);
        btnmap.setOnClickListener(v -> {
            Uri gmmIntentUri = Uri.parse("geo:0,0?q= vadodara");
            Intent intent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            intent.setPackage("com.google.android.apps.maps");
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException ignored) {

            }
        });


        btnmsg = findViewById(R.id.btnmsg);
        btnmsg.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.putExtra(Intent.EXTRA_TEXT, "Anjali");
            intent.setType("text/plain");
            startActivity(Intent.createChooser(intent, "Send via"));
            try {
                startActivity(intent);
            }
            catch (ActivityNotFoundException ignored){

            }
        });



    }
}