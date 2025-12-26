package com.example.fuelconsumptioncalculator;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private WebView myWebView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myWebView = findViewById(R.id.webview);

        // Standard WebView settings
        WebSettings webSettings = myWebView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setAllowFileAccess(true);

        // Force links to stay inside the app
        myWebView.setWebViewClient(new WebViewClient());

        myWebView.loadUrl("file:///android_asset/index.html");

        // --- THE MODERN BACK BUTTON CODE ---
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // If the web page has a previous page, go back in history
                if (myWebView.canGoBack()) {
                    myWebView.goBack();
                } else {
                    // If no web history, disable this callback and let the system close the app
                    this.setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        };
        // Register the callback with the Dispatcher
        getOnBackPressedDispatcher().addCallback(this, callback);
    }
}