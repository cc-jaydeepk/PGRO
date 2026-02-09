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
import com.pgro.app.Constants;
import com.pgro.util.Utils;

public class PrivacyPolicyActivity extends AppCompatActivity {
    public WebView mPrivacyWebview;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacy_policy);

        initView();
    }

    private void initView() {


        mPrivacyWebview = findViewById(R.id.privacy_wvContent);
        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.VISIBLE);
        mPrivacyWebview.setVisibility(View.GONE);
        showProgressBarForFewSeconds(3000);


        WebSettings webSettings = mPrivacyWebview.getSettings();
        webSettings.setJavaScriptEnabled(true); // Enable JavaScript if needed
        webSettings.setUseWideViewPort(true);
        webSettings.setLoadWithOverviewMode(true);
        mPrivacyWebview.setWebViewClient(new WebViewClient());

        mPrivacyWebview.setWebViewClient(new WebViewClient() {
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                Toast.makeText(PrivacyPolicyActivity.this, description, Toast.LENGTH_SHORT).show();
            }
        });

        /*if (Utils.isNetworkAvailable(PrivacyPolicyActivity.this)) {
            mPrivacyWebview.loadUrl("https://www.pgro.org/pgro-crop-monitor-privacy-policy/");
        } else {
            Utils.showDialog(PrivacyPolicyActivity.this, getString(R.string.app_name), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);
        }*/

        // Load the URL
        // mPrivacyWebview.loadUrl("https://www.pgro.org/privacy-policy/");
        mPrivacyWebview.loadUrl("https://www.pgro.org/pgro-crop-monitor-privacy-policy/");

    }

    private void showProgressBarForFewSeconds(int duration) {
        progressBar.setVisibility(View.VISIBLE);

        // Hide the ProgressBar after the specified duration
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.setVisibility(View.GONE);
                mPrivacyWebview.setVisibility(View.VISIBLE);
            }
        }, duration);
    }
}