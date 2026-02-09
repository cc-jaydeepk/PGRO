package com.pgro.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.pgro.app.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.requestVo.CreateReportRequestVo;
import com.pgro.util.Utils;

public class ReportDetailActivity extends BaseActivity {

    private ImageView ivBack, ivPestImage;
    private TextView mTvDate, tvLocationTag, tvPostCode, tvLatLong, tvLocationName, tvPestDiseaseName, tvFarmName, tvFieldName, tvEmail, tvNotes;
    private CreateReportRequestVo reportResponseVo;
    private DisplayImageOptions options;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_detail);

        if (getIntent().getExtras() != null) {
            reportResponseVo = (CreateReportRequestVo) getIntent().getSerializableExtra("reportVo");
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


        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivPestImage = (ImageView) findViewById(R.id.rda_ivPestImage);
        mTvDate = (TextView) findViewById(R.id.rda_tvDate);
        tvLatLong = (TextView) findViewById(R.id.rda_tvLatLong);
        tvLocationName = (TextView) findViewById(R.id.rda_tvLocationName);
        tvLocationTag = (TextView) findViewById(R.id.rda_tvLocationTag);
        tvPostCode = (TextView) findViewById(R.id.rda_tvPostCode);
        tvPestDiseaseName = (TextView) findViewById(R.id.rda_tvPestDiseseName);
        tvFarmName = (TextView) findViewById(R.id.rda_tvFarmName);
        tvFieldName = (TextView) findViewById(R.id.rda_tvFieldName);
        tvEmail = (TextView) findViewById(R.id.rda_tvEmail);
        tvNotes = (TextView) findViewById(R.id.rda_tvNotes);


        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

       // ImageLoader.getInstance().displayImage(reportResponseVo.getImageUrl(), ivPestImage, options);
        ImageLoader.getInstance().displayImage(reportResponseVo.getImage(), ivPestImage, options);

        if (reportResponseVo != null) {

            mTvDate.setText(reportResponseVo.getDatetime());

            if (!reportResponseVo.getPostcode().trim().equalsIgnoreCase("")) {
                tvLocationTag.setText("Postcode:");
                tvLatLong.setVisibility(View.GONE);
                tvLocationName.setVisibility(View.GONE);
                tvPostCode.setVisibility(View.VISIBLE);
                tvPostCode.setText(reportResponseVo.getPostcode());
            } else {
                tvLatLong.setText(reportResponseVo.getLatitude() + ", " + reportResponseVo.getLongitude());
                String locality = Utils.getLocalitFromLatLong(ReportDetailActivity.this, reportResponseVo.getLatitude(), reportResponseVo.getLongitude());
                tvLocationName.setText(locality);
            }

            tvPestDiseaseName.setText(reportResponseVo.getPest_disease());
            tvFarmName.setText(reportResponseVo.getFarmName());
            tvFieldName.setText(reportResponseVo.getFieldName());
            tvEmail.setText(reportResponseVo.getEmail());
            tvNotes.setText(reportResponseVo.getNotes());
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    @Override
    protected void onResume() {

        super.onResume();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, Constants.ANALYTICS_REPORT_DETAIL, null);

    }
}
