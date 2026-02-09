package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.pgro.app.R;

public class TermsAndConditionActivity extends AppCompatActivity {

    public WebView mTermsWebview;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terms_and_condition);

        initView();
    }

    private void initView() {
        mTermsWebview = findViewById(R.id.terms_wvContent);
        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.VISIBLE);
        mTermsWebview.setVisibility(View.GONE);
        showProgressBarForFewSeconds(3000);

        WebSettings webSettings = mTermsWebview.getSettings();
        webSettings.setJavaScriptEnabled(true); // Enable JavaScript if needed
        webSettings.setUseWideViewPort(true);
        mTermsWebview.setWebViewClient(new WebViewClient());

        mTermsWebview.setWebViewClient(new WebViewClient() {
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                Toast.makeText(TermsAndConditionActivity.this, description, Toast.LENGTH_SHORT).show();
            }
        });

        // Load the URL
        //mTermsWebview.loadUrl("https://www.pgro.org/terms-conditions/");
        mTermsWebview.loadUrl("https://www.pgro.org/terms-conditions/");
    }

    private void showProgressBarForFewSeconds(int duration) {
        progressBar.setVisibility(View.VISIBLE);

        // Hide the ProgressBar after the specified duration
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.setVisibility(View.GONE);
                mTermsWebview.setVisibility(View.VISIBLE);
            }
        }, duration);
    }
}