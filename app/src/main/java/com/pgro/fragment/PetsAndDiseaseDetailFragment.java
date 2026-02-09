package com.pgro.fragment;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.pgro.app.R;
import com.pgro.app.Constants;
import com.pgro.util.Utils;
import com.pgro.view.CreateReportActivity;
import com.pgro.view.FulImageSwipeActivity;
import com.pgro.view.HelpActivity;
import com.pgro.view.PestsAndDiseaseDetailActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;


public class PetsAndDiseaseDetailFragment extends Fragment {
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;


    private WebView mWvCmsDisplay;
    private ImageView ivBack, ivPestImage, ivGallery;
    private TextView mTvTitle, mtvCategoryName, mtvCreateReport;
    public TextView mTxtPgroMonitor;
    public RelativeLayout mTvCreateReport;
    private String mTitle = "";
    private String description = "";
    private String imageUrls = "";
    private ArrayList<String> imageList;
    private String imageArray[];
    private DisplayImageOptions options;
    private String cropType = "";
    private String pestOrDisease = "";
    private String mAnalyticsTitle = "";
    String storedCategoryNam;
    int userId;
    FirebaseAnalytics mFirebaseAnalytics;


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

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        storedCategoryNam = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_CATEGORY_NAME, "");

        userId = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_ID, 0);
        Bundle bundle = getArguments();
        if (bundle != null) {
            /*categoryId = bundle.getInt("categoryId", -1); // Default value is -1 if the key doesn't exist
            categoryName = bundle.getString("title", "");*/

            mTitle = bundle.getString("title");
            description = bundle.getString("data");
            imageUrls = bundle.getString("urls");
            cropType = bundle.getString("cropType");
            pestOrDisease = bundle.getString("pestOrDisease");
            //mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);

            Bundle analyticsBundle = new Bundle();
            mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
            analyticsBundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, pestOrDisease+ " " +mTitle);
            mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, analyticsBundle);

        }

        Log.e("cropType", "onCreateView: " + cropType);

        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {
        options = new DisplayImageOptions.Builder()
                .showImageForEmptyUri(R.drawable.iv_default_img)
                .showImageOnFail(R.drawable.iv_default_img)
                .cacheInMemory(true)
                .cacheOnDisk(true)
                .imageScaleType(ImageScaleType.IN_SAMPLE_INT)
                .considerExifParams(true)
                .build();

        setData();

        mTxtPgroMonitor = rootView.findViewById(R.id.txtPGROMonitor);
        ivBack = (ImageView) rootView.findViewById(R.id.ahl_ivBack);
        mTvTitle = (TextView) rootView.findViewById(R.id.pdda_tvTitle1);
        mtvCategoryName = (TextView) rootView.findViewById(R.id.pdda_tvCategoryName);
        mWvCmsDisplay = (WebView) rootView.findViewById(R.id.pdda_wvContent);
        ivPestImage = (ImageView) rootView.findViewById(R.id.pdda_ivPestImage);
        ivGallery = (ImageView) rootView.findViewById(R.id.pdda_ivGallery);
        mTvCreateReport = (RelativeLayout) rootView.findViewById(R.id.pdda_tvCreateReport);
        mtvCreateReport = rootView.findViewById(R.id.tctCreateReport);

        mTvTitle.setTypeface(face);
        mtvCategoryName.setTypeface(face);
        mtvCreateReport.setTypeface(faceBold);
        mTxtPgroMonitor.setTypeface(face);

        mTvTitle.setText(mTitle.toUpperCase());
        mtvCategoryName.setText(storedCategoryNam.toUpperCase());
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



        mTvCreateReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               /* Intent intent = new Intent(getActivity(), CreateReportActivity.class);
                intent.putExtra("title", mTitle);
                intent.putExtra("cropType", cropType);
                intent.putExtra("pestOrDisease", pestOrDisease);
                startActivity(intent);
                getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/

                if (userId == 0) {
                    Toast.makeText(getActivity(), "You need to login first.", Toast.LENGTH_LONG).show();
                } else {
                    /*Fragment fragment = new CreateReportFragment();
                    changeFragment(fragment);*/
                    Bundle bundle = new Bundle();
                    bundle.putString("title", mTitle);
                    bundle.putString("cropType", cropType);
                    bundle.putString("pestOrDisease", pestOrDisease);

                    Fragment fragment = new CreateReportFragment();
                    fragment.setArguments(bundle);
                    changeFragment(fragment);
                }



            }
        });

        final WebSettings webSettings = mWvCmsDisplay.getSettings();
        float fontSize = getResources().getDimension(R.dimen.cms_drawer_subtext_size);
        webSettings.setDefaultFontSize((int) fontSize);
        // webSettings.setDefaultFontSize(60);

        /*final WebSettings webSettings = mWvCmsDisplay.getSettings();
        int fontSize = getResources().getInteger(R.integer.font_size);
        webSettings.setDefaultFontSize(fontSize);*/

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

        mWvCmsDisplay.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                // Inject JavaScript to change text color
                /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    mWvCmsDisplay.evaluateJavascript("document.getElementById('text').style.color = 'blue';", null);
                }*/
                view.loadUrl(
                        "javascript:document.body.style.setProperty(\"color\", \"#005e9e\" + );"
                );
                /*view.loadUrl("javascript:(function() { " +
                        "var style = document.createElement('style'); " +
                        "style.innerHTML = 'body { font-size: 10%; }'; " +
                        "document.head.appendChild(style); " +
                        "})()");*/
            }
        });


        mWvCmsDisplay.loadDataWithBaseURL(null, description, "text/html", "UTF-8", null);

        if (imageList != null && imageList.size() > 0)
            //ImageLoader.getInstance().displayImage(imageList.get(0), ivPestImage, options);
            //ImageLoader Change
            Glide.with(getActivity())
                    .load(imageList.get(0))
                    .error(R.drawable.iv_default_img)
                    .into(ivPestImage);
    }

    private void changeFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            fragmentTransaction.addToBackStack("" + fragmentManager.getBackStackEntryCount());
            // getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            fragmentTransaction.commit();

        }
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