package com.example.registretionform;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.widget.*;
import java.io.IOException;
import java.util.Calendar;


public class RegistrationActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etAddress;
    RadioGroup radioGender;
    Button btnDOB, btnUploadPhoto, btnSubmit;
    TextView tvDOB, tvMarks;
    Spinner spinnerCourse;
    CheckBox cbSports, cbMusic, cbArt;
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    Switch switchHostel;
    SeekBar seekMarks;
    RatingBar ratingBar;
    ImageView imgPhoto;
    String selectedDOB = "";
    Bitmap selectedImage;
    final int PICK_IMAGE = 1;

    Uri selectedImageUri = null;    // add this


    /** @noinspection deprecation*/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.registration);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        radioGender = findViewById(R.id.radioGender);
        btnDOB = findViewById(R.id.btnDOB);
        tvDOB = findViewById(R.id.tvDOB);
        spinnerCourse = findViewById(R.id.spinnerCourse);
        cbSports = findViewById(R.id.cbSports);
        cbMusic = findViewById(R.id.cbMusic);
        cbArt = findViewById(R.id.cbArt);
        btnUploadPhoto = findViewById(R.id.btnUploadPhoto);
        imgPhoto = findViewById(R.id.imgPhoto);
        switchHostel = findViewById(R.id.switchHostel);
        tvMarks = findViewById(R.id.tvMarks);
        seekMarks = findViewById(R.id.seekMarks);
        ratingBar = findViewById(R.id.ratingBar);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Spinner data
        String[] courses = {"BCA", "BBA", "B.Tech", "MBA", "MCA"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, courses);
        spinnerCourse.setAdapter(adapter);

        // Date Picker
        btnDOB.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            @SuppressLint("SetTextI18n") DatePickerDialog dpd = new DatePickerDialog(RegistrationActivity.this,
                    (view, year1, month1, dayOfMonth) -> {
                        selectedDOB = dayOfMonth + "/" + (month1+1) + "/" + year1;
                        tvDOB.setText("DOB: " + selectedDOB);
                    }, year, month, day);
            dpd.show();
        });

        // Upload Photo
        btnUploadPhoto.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE);
        });


        seekMarks.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvMarks.setText("Marks: " + progress + "%");
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Submit button
        btnSubmit.setOnClickListener(v -> validateForm());
    }

    private void validateForm() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        int selectedGenderId = radioGender.getCheckedRadioButtonId();

        if (name.isEmpty()) { etName.setError("Enter Name"); return; }
        if (email.isEmpty()) { etEmail.setError("Enter Email"); return; }
        if (phone.length() != 10) { etPhone.setError("Enter valid 10-digit phone"); return; }
        if (selectedGenderId == -1) { Toast.makeText(this, "Select Gender", Toast.LENGTH_SHORT).show(); return; }
        if (selectedDOB.isEmpty()) { Toast.makeText(this, "Select DOB", Toast.LENGTH_SHORT).show(); return; }
        if (address.isEmpty()) { etAddress.setError("Enter Address"); return; }

        RadioButton selectedGenderButton = findViewById(selectedGenderId);
        String gender = selectedGenderButton.getText().toString();

        String course = spinnerCourse.getSelectedItem().toString();

        // build interests string
        StringBuilder interestsBuilder = new StringBuilder();
        if (cbSports.isChecked()) interestsBuilder.append("Sports, ");
        if (cbMusic.isChecked()) interestsBuilder.append("Music, ");
        if (cbArt.isChecked()) interestsBuilder.append("Art, ");
        String interests = interestsBuilder.length() > 0 ?
                interestsBuilder.substring(0, interestsBuilder.length() - 2) : "None";

        boolean hostel = switchHostel.isChecked();
        int marks = seekMarks.getProgress();
        float rating = ratingBar.getRating();

        // Create intent and pass data
        Intent intent = new Intent(RegistrationActivity.this, display.class);
        intent.putExtra("name", name);
        intent.putExtra("email", email);
        intent.putExtra("phone", phone);
        intent.putExtra("gender", gender);
        intent.putExtra("dob", selectedDOB);
        intent.putExtra("course", course);
        intent.putExtra("interests", interests);
        intent.putExtra("address", address);
        intent.putExtra("hostel", hostel);
        intent.putExtra("marks", marks);
        intent.putExtra("rating", rating);

        if (selectedImageUri != null) {
            intent.putExtra("imageUri", selectedImageUri.toString());
        }

        startActivity(intent);
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            selectedImageUri = imageUri;  // store Uri
            try {
                selectedImage = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                imgPhoto.setImageBitmap(selectedImage);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}