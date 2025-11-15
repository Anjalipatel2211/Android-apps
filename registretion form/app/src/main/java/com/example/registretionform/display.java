package com.example.registretionform;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.net.Uri;
import android.widget.*;

public class display extends AppCompatActivity {

    ImageView imgPhotoPreview;
    TextView tvName, tvEmail, tvPhone, tvGender, tvDOB, tvCourse, tvInterests,
            tvAddress, tvHostel, tvMarks, tvRating;
    Button btnBack;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imgPhotoPreview = findViewById(R.id.imgPhotoPreview);
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        tvGender = findViewById(R.id.tvGender);
        tvDOB = findViewById(R.id.tvDOB);
        tvCourse = findViewById(R.id.tvCourse);
        tvInterests = findViewById(R.id.tvInterests);
        tvAddress = findViewById(R.id.tvAddress);
        tvHostel = findViewById(R.id.tvHostel);
        tvMarks = findViewById(R.id.tvMarks);
        tvRating = findViewById(R.id.tvRating);
        btnBack = findViewById(R.id.btnBack);

        // Read extras from intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("name", "");
            String email = extras.getString("email", "");
            String phone = extras.getString("phone", "");
            String gender = extras.getString("gender", "");
            String dob = extras.getString("dob", "");
            String course = extras.getString("course", "");
            String interests = extras.getString("interests", "");
            String address = extras.getString("address", "");
            boolean hostel = extras.getBoolean("hostel", false);
            int marks = extras.getInt("marks", 0);
            float rating = extras.getFloat("rating", 0f);
            String imageUriString = extras.getString("imageUri", null);

            tvName.setText("Name: " + name);
            tvEmail.setText("Email: " + email);
            tvPhone.setText("Phone: " + phone);
            tvGender.setText("Gender: " + gender);
            tvDOB.setText("DOB: " + dob);
            tvCourse.setText("Course: " + course);
            tvInterests.setText("Interests: " + interests);
            tvAddress.setText("Address: " + address);
            tvHostel.setText("Hostel Required: " + (hostel ? "Yes" : "No"));
            tvMarks.setText("Marks: " + marks + "%");
            tvRating.setText("Rating: " + rating + " / 5");

            if (imageUriString != null) {
                try {
                    Uri imageUri = Uri.parse(imageUriString);
                    imgPhotoPreview.setImageURI(imageUri);
                } catch (Exception e) {
                    // fallback if image can't be loaded
                    imgPhotoPreview.setImageResource(android.R.drawable.ic_menu_report_image);
                }
            } else {
                imgPhotoPreview.setImageResource(android.R.drawable.ic_menu_report_image);
            }
        }
        btnBack.setOnClickListener(v -> finish());
    }
}