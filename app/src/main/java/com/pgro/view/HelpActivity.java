package com.pgro.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;

public class HelpActivity extends BaseActivity {

    private Context mContext;
    private WebView mWvCmsDisplay;
    private ImageView ivBack;
    private String description = "";
    private CategoryDao categoryDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        mContext = HelpActivity.this;
        categoryDao = new CategoryDao(mContext);

        initView();
    }

    private void initView() {

        setData();


        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        mWvCmsDisplay = (WebView) findViewById(R.id.ha_wvContent);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });


        final WebSettings webSettings = mWvCmsDisplay.getSettings();
        float fontSize = getResources().getDimension(R.dimen.drawer_subtext_size);
        webSettings.setDefaultFontSize((int) fontSize);

        webSettings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        webSettings.setCacheMode(WebSettings.LOAD_NO_CACHE);
//        webSettings.setAppCacheEnabled(false);
        webSettings.setLoadsImagesAutomatically(true);
        webSettings.setGeolocationEnabled(false);
        webSettings.setNeedInitialFocus(false);
        webSettings.setSaveFormData(false);

        mWvCmsDisplay.getSettings().setJavaScriptEnabled(true);
        mWvCmsDisplay.getSettings().setLoadsImagesAutomatically(true);
        mWvCmsDisplay.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);


        mWvCmsDisplay.loadDataWithBaseURL(null, description, "text/html", "UTF-8", null);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    private void setData() {

        CategoryVo categoryVo = categoryDao.getCategoryVo(Constants.HELP_CATEGORY_ID);

        if (categoryVo != null) {
            description = categoryVo.getmDiscription();
        }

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
        mFirebaseAnalytics.setCurrentScreen(this, Constants.ANALYTICS_HELP, null);

    }

}
