package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class WebViewActivity extends AppCompatActivity {

    private WebView webView;
    private static final String EXTERNAL_URL = "https://www.google.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        webView = findViewById(R.id.webViewExternal);

        // Configure WebView settings
        webView.getSettings().setJavaScriptEnabled(true);

        // Set a WebViewClient to prevent the system from opening the default browser
        webView.setWebViewClient(new WebViewClient() {
            // Deprecated in API 24, but used for broad compatibility
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true; // Return true to keep the URL loading inside the WebView
            }

            // Required for API 24+
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, android.webkit.WebResourceRequest request) {
                view.loadUrl(request.getUrl().toString());
                return true;
            }
        });

        // Load the external URL
        webView.loadUrl(EXTERNAL_URL);
    }

    // Handle back button press to navigate back within the WebView history
    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
