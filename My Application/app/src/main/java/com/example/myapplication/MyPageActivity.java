package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.webkit.WebView;
import android.util.Log;
import java.io.InputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MyPageActivity extends AppCompatActivity {

    private WebView webView;
    private static final String TAG = "MyPageActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_page);

        webView = findViewById(R.id.webViewLocal);

        // Enable JavaScript for the local page
        webView.getSettings().setJavaScriptEnabled(true);

        // 1. Read the HTML content from the raw resource file
        String htmlContent = readRawResource(R.raw.my_creative_page);

        // 2. Load the HTML content into the WebView
        if (htmlContent != null) {
            // loadDataWithBaseURL is used to allow the WebView to correctly resolve relative paths
            // for resources like CSS or images (if we were using them).
            webView.loadDataWithBaseURL("file:///android_res/raw/", htmlContent, "text/html", "UTF-8", null);
        } else {
            Log.e(TAG, "Failed to load local HTML content.");
            webView.loadData("<h1>Error Loading Content</h1><p>Could not find the local HTML file.</p>", "text/html", "UTF-8");
        }
    }

    /**
     * Helper method to read the content of a raw resource file into a String.
     * @param resourceId The ID of the raw resource (e.g., R.raw.my_creative_page).
     * @return The content of the file as a String, or null if an error occurred.
     */
    private String readRawResource(int resourceId) {
        try (InputStream inputStream = getResources().openRawResource(resourceId)) {
            // Get the size of the file
            byte[] buffer = new byte[inputStream.available()];
            // Read the entire file content into the buffer
            inputStream.read(buffer);
            // Convert the byte array to a String using UTF-8 encoding
            return new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException e) {
            Log.e(TAG, "Error reading raw resource file: " + e.getMessage());
            return null;
        }
    }
}
