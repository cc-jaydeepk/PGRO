package com.pgro.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.util.Utils;
import com.pgro.view.CreateReportActivity;
import com.pgro.view.FulImageSwipeActivity;
import com.pgro.view.HelpActivity;
import com.pgro.view.PestsAndDiseaseDetailActivity;

import java.util.ArrayList;
import java.util.Arrays;


public class PetsAndDiseaseDetailFragment extends Fragment {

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
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_prets_and_disease_detail, container, false);

        /*if (getActivity().getIntent().getExtras() != null) {
            Bundle bundle = getActivity().getIntent().getExtras();
            mTitle = bundle.getString("title");
            description = bundle.getString("data");
            imageUrls = bundle.getString("urls");
            cropType = bundle.getString("cropType");
            pestOrDisease = bundle.getString("pestOrDisease");
            mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);

        }*/

        Bundle bundle = getArguments();
        if (bundle != null) {
            /*categoryId = bundle.getInt("categoryId", -1); // Default value is -1 if the key doesn't exist
            categoryName = bundle.getString("title", "");*/

            mTitle = bundle.getString("title");
            description = bundle.getString("data");
            imageUrls = bundle.getString("urls");
            cropType = bundle.getString("cropType");
            pestOrDisease = bundle.getString("pestOrDisease");
            mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);
        }

        //Log.e(TAG, "onCreateView: "+ mTitle );

        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {
        options = new DisplayImageOptions.Builder()
                .showImageForEmptyUri(R.drawable.ic_pgro_small)
                .showImageOnFail(R.drawable.ic_pgro_small)
                .cacheInMemory(true)
                .cacheOnDisk(true)
                .imageScaleType(ImageScaleType.EXACTLY_STRETCHED)
                .considerExifParams(true)
                .build();

        setData();

        ivBack = (ImageView) rootView.findViewById(R.id.ahl_ivBack);
        ivHelp = (ImageView) rootView.findViewById(R.id.pdda_ivHelp);
        mTvTitle = (TextView) rootView.findViewById(R.id.pdda_tvTitle);
        mWvCmsDisplay = (WebView) rootView.findViewById(R.id.pdda_wvContent);
        ivPestImage = (ImageView) rootView.findViewById(R.id.pdda_ivPestImage);
        ivGallery = (ImageView) rootView.findViewById(R.id.pdda_ivGallery);
        mTvCreateReport = (TextView) rootView.findViewById(R.id.pdda_tvCreateReport);

        mTvTitle.setText(mTitle.toUpperCase());
       /* ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               // finish();
                //overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });*/

        ivGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (imageList != null && imageList.size() > 0) {
                    Intent intent = new Intent(getActivity(), FulImageSwipeActivity.class);
                    intent.putStringArrayListExtra("urls", imageList);
                    startActivity(intent);
                    getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                } else {
                    Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.no_image), false, Constants.DLG_NO_ACTION, true);
                }

            }
        });

        ivHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(getActivity(), HelpActivity.class);
                startActivity(helpIntent);
                getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        mTvCreateReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), CreateReportActivity.class);
                intent.putExtra("title", mTitle);
                intent.putExtra("cropType", cropType);
                intent.putExtra("pestOrDisease", pestOrDisease);
                startActivity(intent);
                getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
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

        if (imageList != null && imageList.size() > 0)
            ImageLoader.getInstance().displayImage(imageList.get(0), ivPestImage, options);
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
}