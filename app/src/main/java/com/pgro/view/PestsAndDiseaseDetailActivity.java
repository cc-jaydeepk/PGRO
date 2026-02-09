package com.pgro.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.pgro.app.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.util.Utils;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class PestsAndDiseaseDetailActivity extends BaseActivity {

    private WebView mWvCmsDisplay;
    private ImageView ivBack, ivPestImage, ivGallery, ivHelp;
    private TextView mTvTitle, mTvCreateReport;
    private String mTitle = "";
    private String description = "";
    private String imageUrls = "";
    private ArrayList<String> imageList;
    private String imageArray[];
    private DisplayImageOptions options;
    private String cropType = "";
    private String pestOrDisease = "";
    private String mAnalyticsTitle = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pests_and_diseas_detail);

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title");
            description = bundle.getString("data");
            imageUrls = bundle.getString("urls");
            cropType = bundle.getString("cropType");
            pestOrDisease = bundle.getString("pestOrDisease");
            mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);

        }

        initView();
    }

    private void initView() {
        options = new DisplayImageOptions.Builder()
                .showImageForEmptyUri(R.drawable.ic_pgro_small)
                .showImageOnFail(R.drawable.ic_pgro_small)
                .cacheInMemory(true)
                .cacheOnDisk(true)
                .imageScaleType(ImageScaleType.EXACTLY_STRETCHED)
                .considerExifParams(true)
                .build();

        setData();

        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivHelp = (ImageView) findViewById(R.id.pdda_ivHelp);
        mTvTitle = (TextView) findViewById(R.id.pdda_tvTitle);
        mWvCmsDisplay = (WebView) findViewById(R.id.pdda_wvContent);
        ivPestImage = (ImageView) findViewById(R.id.pdda_ivPestImage);
        ivGallery = (ImageView) findViewById(R.id.pdda_ivGallery);
        mTvCreateReport = (TextView) findViewById(R.id.pdda_tvCreateReport);

        mTvTitle.setText(mTitle.toUpperCase());
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        ivGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (imageList != null && imageList.size() > 0) {
                    Intent intent = new Intent(PestsAndDiseaseDetailActivity.this, FulImageSwipeActivity.class);
                    intent.putStringArrayListExtra("urls", imageList);
                    startActivity(intent);
                    overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                } else {
                    Utils.showDialog(PestsAndDiseaseDetailActivity.this, getString(R.string.app_name), getString(R.string.no_image), false, Constants.DLG_NO_ACTION, true);
                }

            }
        });

        ivHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(PestsAndDiseaseDetailActivity.this, HelpActivity.class);
                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        mTvCreateReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PestsAndDiseaseDetailActivity.this, CreateReportActivity.class);
                intent.putExtra("title", mTitle);
                intent.putExtra("cropType", cropType);
                intent.putExtra("pestOrDisease", pestOrDisease);
                startActivity(intent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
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

        if (imageList != null && imageList.size() > 0)
            ImageLoader.getInstance().displayImage(imageList.get(0), ivPestImage, options);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    private void setData() {

        if (imageUrls != null && !imageUrls.isEmpty()) {
            imageList = new ArrayList<>();
            imageArray = imageUrls.split(",");
            imageList = new ArrayList<>(Arrays.asList(imageArray));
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
        mFirebaseAnalytics.setCurrentScreen(this, mAnalyticsTitle + "_" + mTitle.replace(" ", ""), null);

    }
}
