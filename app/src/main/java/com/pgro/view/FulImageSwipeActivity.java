package com.pgro.view;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;

import com.pgro.R;
import com.pgro.adapter.FullScreenImageAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.util.Utils;

import java.util.ArrayList;

public class FulImageSwipeActivity extends BaseActivity {

    private ViewPager viewPager;
    private FullScreenImageAdapter fullScreenImageAdapter;
    private ArrayList<String> imageUrls;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ful_image_swipe);

        if (getIntent().getExtras() != null) {
            imageUrls = getIntent().getStringArrayListExtra("urls");
        }

        initView();
    }


    private void initView() {

        if (imageUrls != null) {
            viewPager = (ViewPager) findViewById(R.id.pager);
            fullScreenImageAdapter = new FullScreenImageAdapter(FulImageSwipeActivity.this, imageUrls);
            viewPager.setAdapter(fullScreenImageAdapter);
        } else {
            Utils.showDialog(FulImageSwipeActivity.this, getString(R.string.app_name), "No image available.", false, Constants.DLG_NO_ACTION, true);
        }

    }


}
