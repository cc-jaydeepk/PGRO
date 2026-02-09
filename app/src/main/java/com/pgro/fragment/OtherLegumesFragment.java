package com.pgro.fragment;


import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.view.CalculatorActivity;

import java.util.regex.Pattern;

/**
 * A simple {@link Fragment} subclass.
 */
public class OtherLegumesFragment extends Fragment {

    private View rootView;
    private WebView mWvCmsDisplay;
    private String description = "";
    private CategoryVo categoryVo;
    private CategoryDao categoryDao;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_OTHER_LEGUMES, null);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_other_legumes, container, false);

        categoryDao = new CategoryDao(getActivity());
        categoryVo = categoryDao.getCategoryVo(Constants.OTHER_LEGUMES_CATEGORY_ID);

        if (categoryVo != null)
            description = categoryVo.getmDiscription();

        initView(rootView);

        return rootView;
    }

    private void initView(View view) {

        setData();

        mWvCmsDisplay = (WebView) view.findViewById(R.id.olf_wvContent);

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

        description = description.replaceAll("(\r\n)", "");
        description = description.replaceAll("(\t)", "");
        description = description.replaceAll("(\')", "");

    }

}
