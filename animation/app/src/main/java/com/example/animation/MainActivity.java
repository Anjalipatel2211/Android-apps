package com.example.animation;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;


public class MainActivity extends AppCompatActivity {

    // UI Components
    private ImageView imageView;
    private Button btnZoomIn;
    private Button btnZoomOut;
    private Button btnRotate;

    // Constants for animation control
    private static final float ZOOM_FACTOR = 1.2f; // Image scales up or down by 20%
    private static final float ROTATION_ANGLE = 90f; // Rotates 90 degrees clockwise
    private static final int ANIMATION_DURATION = 300; // Duration in milliseconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize UI components by finding their IDs from the layout
        imageView = findViewById(R.id.imageView);
        btnZoomIn = findViewById(R.id.btnZoomIn);
        btnZoomOut = findViewById(R.id.btnZoomOut);
        btnRotate = findViewById(R.id.btnRotate);

        // 2. Set up click listeners for the buttons
        btnZoomIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                zoomInImage();
            }
        });

        btnZoomOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                zoomOutImage();
            }
        });

        btnRotate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rotateImage();
            }
        });
    }


    private void zoomInImage() {
        // Get current scale values
        float currentScaleX = imageView.getScaleX();
        float currentScaleY = imageView.getScaleY();

        // Calculate new scale values (increase by ZOOM_FACTOR)
        float newScaleX = currentScaleX * ZOOM_FACTOR;
        float newScaleY = currentScaleY * ZOOM_FACTOR;

        // Apply the new scale with smooth animation
        imageView.animate()
                .scaleX(newScaleX)
                .scaleY(newScaleY)
                .setDuration(ANIMATION_DURATION)
                .start();
    }


    private void zoomOutImage() {
        // Get current scale values
        float currentScaleX = imageView.getScaleX();
        float currentScaleY = imageView.getScaleY();

        // Calculate new scale values (decrease by ZOOM_FACTOR)
        float newScaleX = currentScaleX / ZOOM_FACTOR;
        float newScaleY = currentScaleY / ZOOM_FACTOR;

        // Apply the new scale with smooth animation
        imageView.animate()
                .scaleX(newScaleX)
                .scaleY(newScaleY)
                .setDuration(ANIMATION_DURATION)
                .start();
    }


    private void rotateImage() {
        // Get current rotation value and add the constant rotation angle
        float newRotation = imageView.getRotation() + ROTATION_ANGLE;

        // Apply the new rotation with smooth animation
        imageView.animate()
                .rotation(newRotation)
                .setDuration(ANIMATION_DURATION)
                .start();
    }
}
