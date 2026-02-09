package com.pgro.fragment;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.pgro.app.R;
import com.pgro.app.Constants;
import com.pgro.customview.CustomTextView;
import com.pgro.util.Utils;
import com.pgro.view.CalculatorActivity;
import com.pgro.view.CmsProductActivity;
import com.pgro.view.FulImageSwipeActivity;
import com.pgro.view.HelpActivity;
import com.pgro.view.PestsAndDiseaseDetailActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;

public class CmsProductFragment extends Fragment {

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private WebView mWvCmsDisplay;
    private ImageView ivBack, ivHelp, ivPestImage;
    private RelativeLayout tvCreateReport;
    private TextView mTvTitle;
    private String mTitle = "";
    private String storedCategoryNam = "";
    private String description = "";
    private String imageUrl = "";
    private String mAnalyticsTitle = "";
    public CustomTextView tvTitle1, tvCategoryName, mTxtPGROMonitor;
    public  TextView mTctCreateReport;
    public ImageView ivGallery;
    private ArrayList<String> imageList;
    private String imageArray[];
    private DisplayImageOptions options;
    FirebaseAnalytics mFirebaseAnalytics;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_cms_product, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        Bundle bundle = getArguments();
        if (bundle != null) {
            mTitle = bundle.getString("title");
            description = bundle.getString("data");
            imageUrl = bundle.getString("imageurl");
            //mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);

            //Denisha
            mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
            bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, mTitle);
            mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
        }

        storedCategoryNam = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_CATEGORY_NAME, "");
        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {

        options = new DisplayImageOptions.Builder()
                .showImageForEmptyUri(R.drawable.iv_default_img)
                .showImageOnFail(R.drawable.iv_default_img)
                .cacheInMemory(true)
                .cacheOnDisk(true)
                .imageScaleType(ImageScaleType.EXACTLY_STRETCHED)
                .considerExifParams(true)
                .build();

        setData();


        // ivBack = (ImageView) rootView.findViewById(R.id.ahl_ivBack);
        mTvTitle = (TextView) rootView.findViewById(R.id.cmspa_tvTitle);
        ivPestImage = (ImageView) rootView.findViewById(R.id.pdda_ivPestImage);
        // ivHelp = (ImageView) rootView.findViewById(R.id.cmspa_ivHelp);
        mWvCmsDisplay = (WebView) rootView.findViewById(R.id.cmspa_wvContent);
        tvTitle1 = (CustomTextView) rootView.findViewById(R.id.pdda_tvTitle1);
        tvCategoryName = (CustomTextView) rootView.findViewById(R.id.pdda_tvCategoryName);
        mTxtPGROMonitor = (CustomTextView) rootView.findViewById(R.id.txtPGROMonitor);
        mTctCreateReport = (TextView) rootView.findViewById(R.id.tctCreateReport);
        ivGallery = (ImageView) rootView.findViewById(R.id.pdda_ivGallery);
        tvCreateReport = rootView.findViewById(R.id.pdda_tvCreateReport);

        mTxtPGROMonitor.setTypeface(face);
        tvCategoryName.setTypeface(face);
        tvTitle1.setTypeface(face);
        mTctCreateReport.setTypeface(face);

        tvTitle1.setText(mTitle);
        tvCategoryName.setText(storedCategoryNam);

        Glide.with(getActivity())
                .load(imageUrl)
                .error(R.drawable.iv_default_img)
                .into(ivPestImage);

        mTvTitle.setText(mTitle.toUpperCase());

        tvCreateReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment = new CreateReportFragment();
                //fragment.setArguments(bundle);
                changeFragment(fragment);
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
           // ImageLoader.getInstance().displayImage(imageList.get(0), ivPestImage, options);
            //ImageLoader Change
            Glide.with(getActivity())
                    .load(imageList.get(0))
                    .error(R.drawable.iv_default_img)
                    .into(ivPestImage);

        mWvCmsDisplay.setWebViewClient(new WebViewClient() {
            // Override URL
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (Pattern.compile(Pattern.quote(Constants.CALCULATOR_LINK), Pattern.CASE_INSENSITIVE).matcher(url).find()) {
                    Intent intent = new Intent(getActivity(), CalculatorActivity.class);
                    startActivity(intent);
                }
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                view.loadUrl(
                        "javascript:document.body.style.setProperty(\"color\", \"#005e9e\");"
                );
            }
        });

        /*mWvCmsDisplay.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                // Inject JavaScript to change text color
                *//*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    mWvCmsDisplay.evaluateJavascript("document.getElementById('text').style.color = 'blue';", null);
                }*//*
                view.loadUrl(
                        "javascript:document.body.style.setProperty(\"color\", \"#005e9e\");"
                );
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
    }

    private void setData() {
       // imageUrl
        if (imageUrl != null && !imageUrl.isEmpty()) {
            imageList = new ArrayList<>();
            imageArray = imageUrl.split(",");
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

    /*public void bottomMenuFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

            fragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);

            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            if (fragment instanceof HomeUpdateFragment) {
                fragmentTransaction.addToBackStack("Home" + fragmentManager.getBackStackEntryCount());
            } else {
                fragmentTransaction.addToBackStack("" + fragmentManager.getBackStackEntryCount());
            }

            fragmentTransaction.commit();

        }
    }*/

    private void changeFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            fragmentTransaction.addToBackStack("" + fragmentManager.getBackStackEntryCount());
            fragmentTransaction.commit();

        }
    }
}