package com.example.intent_two;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity2 extends AppCompatActivity {

    ImageView emojiDisplay, iconCall, iconWeb, iconMap;
    String phone, web, location, emoji, name;
    Button btnCreateContact;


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

        emojiDisplay = findViewById(R.id.emojiDisplay);
        iconCall = findViewById(R.id.iconCall);
        iconWeb = findViewById(R.id.iconWeb);
        iconMap = findViewById(R.id.iconMap);

        Intent intent = getIntent();
        phone = intent.getStringExtra("phone");
        web = intent.getStringExtra("web");
        location = intent.getStringExtra("location");
        emoji = intent.getStringExtra("emoji");

        switch (emoji) {
            case "happy": emojiDisplay.setImageResource(R.drawable.emoji_happy); break;
            case "neutral": emojiDisplay.setImageResource(R.drawable.emoji_normal); break;
            case "sad": emojiDisplay.setImageResource(R.drawable.emogi_sad); break;
        }

        iconCall.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
            startActivity(callIntent);
        });

        iconWeb.setOnClickListener(v -> {
            Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://" + web));
            startActivity(webIntent);
        });

        iconMap.setOnClickListener(v -> {
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });

        btnCreateContact = findViewById(R.id.btnCreateContact);
        name = intent.getStringExtra("name");


        btnCreateContact.setOnClickListener(v -> {
            Intent contactIntent = new Intent(ContactsContract.Intents.Insert.ACTION);
            contactIntent.setType(ContactsContract.RawContacts.CONTENT_TYPE);

            contactIntent.putExtra(ContactsContract.Intents.Insert.NAME, name);
            contactIntent.putExtra(ContactsContract.Intents.Insert.PHONE, phone);

            startActivity(contactIntent);
      });



    }
}