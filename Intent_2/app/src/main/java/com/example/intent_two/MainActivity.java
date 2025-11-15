package com.example.intent_two;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editName, editPhone, editWeb, editLocation;
    ImageView emojiHappy, emojiNeutral, emojiSad;
//    String selectedEmoji = "happy"; // default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editName = findViewById(R.id.editName);
        editPhone = findViewById(R.id.editPhone);
        editWeb = findViewById(R.id.editWeb);
        editLocation = findViewById(R.id.editLocation);


        emojiHappy = findViewById(R.id.emojiHappy);
        emojiNeutral = findViewById(R.id.emojiNeutral);
        emojiSad = findViewById(R.id.emojiSad);

//        emojiHappy.setOnClickListener(v -> selectedEmoji = "happy");
//        emojiNeutral.setOnClickListener(v -> selectedEmoji = "neutral");
//        emojiSad.setOnClickListener(v -> selectedEmoji = "sad");

        // Set listeners on emojis
        emojiHappy.setOnClickListener(v -> handleEmojiClick("happy"));
        emojiNeutral.setOnClickListener(v -> handleEmojiClick("neutral"));
        emojiSad.setOnClickListener(v -> handleEmojiClick("sad"));
    }

    private void handleEmojiClick(String selectedEmoji) {
        String name = editName.getText().toString().trim();
        String phone = editPhone.getText().toString().trim();
        String web = editWeb.getText().toString().trim();
        String location = editLocation.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (phone.length() != 10 || !phone.matches("\\d{10}")) {
            Toast.makeText(this, "Phone number must be 10 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.WEB_URL.matcher(web).matches()) {
            Toast.makeText(this, "Invalid website URL", Toast.LENGTH_SHORT).show();
            return;
        }


//        findViewById(R.id.btnSubmit).setOnClickListener(v -> {
//            String name = editName.getText().toString().trim();
//            String phone = editPhone.getText().toString().trim();
//            String web = editWeb.getText().toString().trim();
//            String location = editLocation.getText().toString().trim();
//
//            if (name.isEmpty()) {
//                Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            if (phone.length() != 10 || !phone.matches("\\d{10}")) {
//                Toast.makeText(this, "Phone number must be 10 digits", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            if (!android.util.Patterns.WEB_URL.matcher(web).matches()) {
//                Toast.makeText(this, "Invalid website URL", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
        Intent intent = new Intent(this, Activity2.class);
        intent.putExtra("name", name);
        intent.putExtra("phone", phone);
        intent.putExtra("web", web);
        intent.putExtra("location", location);
        intent.putExtra("emoji", selectedEmoji);
        startActivity(intent);
//        });
    }
}
