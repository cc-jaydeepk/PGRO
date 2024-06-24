package com.pgro.fragment;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.customview.CustomTextView;
import com.pgro.util.Utils;
import com.pgro.view.CalculatorActivity;
import com.pgro.view.CmsProductActivity;
import com.pgro.view.HelpActivity;

import java.util.regex.Pattern;

public class CmsProductFragment extends Fragment {

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private WebView mWvCmsDisplay;
    private ImageView ivBack, ivHelp, ivPestImage;
    private TextView mTvTitle;
    private String mTitle = "";
    private String storedCategoryNam = "";
    private String description = "";
    private String imageUrl = "";
    private String mAnalyticsTitle = "";
    public CustomTextView tvTitle1, tvCategoryName, mTxtPGROMonitor;
    public  TextView mTctCreateReport;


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
            mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);
        }

        storedCategoryNam = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_CATEGORY_NAME, "");
        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {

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
        /*ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });*/

        /*ivHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(CmsProductActivity.this, HelpActivity.class);

                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });*/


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
                    Intent intent = new Intent(getActivity(), CalculatorActivity.class);
                    startActivity(intent);
                }
                return true;
            }
        });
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
}