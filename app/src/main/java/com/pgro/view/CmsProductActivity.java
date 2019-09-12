package com.pgro.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;

import java.util.regex.Pattern;

public class CmsProductActivity extends BaseActivity {


    private WebView mWvCmsDisplay;
    private ImageView ivBack, ivHelp;
    private TextView mTvTitle;
    private String mTitle = "";
    private String description = "";
    private String mAnalyticsTitle = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_cms_product);

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title");
            description = bundle.getString("data");
            mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);
        }
        initView();
    }

    private void initView() {

        setData();


        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        mTvTitle = (TextView) findViewById(R.id.cmspa_tvTitle);
        ivHelp = (ImageView) findViewById(R.id.cmspa_ivHelp);
        mWvCmsDisplay = (WebView) findViewById(R.id.cmspa_wvContent);

        mTvTitle.setText(mTitle.toUpperCase());
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        ivHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(CmsProductActivity.this, HelpActivity.class);

                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });


        final WebSettings webSettings = mWvCmsDisplay.getSettings();
        float fontSize = getResources().getDimension(R.dimen.drawer_subtext_size);
        webSettings.setDefaultFontSize((int) fontSize);

        webSettings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        webSettings.setCacheMode(WebSettings.LOAD_NO_CACHE);
        webSettings.setAppCacheEnabled(false);
        webSettings.setLoadsImagesAutomatically(true);
        webSettings.setGeolocationEnabled(false);
        webSettings.setNeedInitialFocus(false);
        webSettings.setSaveFormData(false);

        mWvCmsDisplay.getSettings().setJavaScriptEnabled(true);
        mWvCmsDisplay.getSettings().setLoadsImagesAutomatically(true);
        mWvCmsDisplay.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);


        mWvCmsDisplay.loadDataWithBaseURL(null, description, "text/html", "UTF-8", null);

        mWvCmsDisplay.setWebViewClient(new WebViewClient() {
            // Override URL
            public boolean shouldOverrideUrlLoading(WebView view, String url) {

                if (Pattern.compile(Pattern.quote(Constants.CALCULATOR_LINK), Pattern.CASE_INSENSITIVE).matcher(url).find()) {
                    Intent intent = new Intent(CmsProductActivity.this, CalculatorActivity.class);
                    startActivity(intent);
                }
                return true;
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    private void setData() {

        if (description != null) {
            description = description.replaceAll("(\r\n)", "");
            description = description.replaceAll("(\t)", "");
            description = description.replaceAll("(\')", "");
        } else {
            description = "";
        }

    }


    @Override
    protected void onResume() {
        super.onResume();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, mAnalyticsTitle.replace(" ", "") + "_" + mTitle.replace(" ", ""), null);

    }

}
