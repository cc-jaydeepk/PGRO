package com.pgro.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.ExpandableListAdapter;
import com.pgro.adapter.ViningExpandableListAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.customview.AnimatedExpandableListView;
import com.pgro.dataBean.ProductDetailVo;
import com.pgro.dataBean.ViningPeasVo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class ViningPeasProductActivity extends BaseActivity {

    private Context mContext;
    private ArrayList<ViningPeasVo> fieldBeansVos;
    private ImageView mIvBack, ivHelp;
    private TextView mTvTitle;
    private String mTitle = "";
    private String mParentTitle = "";

    private ViningExpandableListAdapter viningExpandableListAdapter;
    private ExpandableListAdapter expandableListAdapter;
    private AnimatedExpandableListView expListView;
    private List<String> listDataHeader;
    private List<ProductDetailVo> ItemChildList;
    private HashMap<String, List<ProductDetailVo>> listDataChild;
    private boolean isFromSearch = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vining_peas_product);

        mContext = ViningPeasProductActivity.this;

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title");
            mParentTitle = bundle.getString("parentTitle");
            isFromSearch = bundle.getBoolean("isSearch");
            fieldBeansVos = (ArrayList<ViningPeasVo>) getIntent().getSerializableExtra("viningPeasList");

        }


        initView();
    }


    private void initView() {

        mIvBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivHelp = (ImageView) findViewById(R.id.vppa_ivHelp);
        mTvTitle = (TextView) findViewById(R.id.vppa_tvTitle);

        if (!isFromSearch) {
            mTvTitle.setText(mParentTitle.toUpperCase() + " (" + mTitle.toUpperCase() + ")");
        }
        else
        {
            mTvTitle.setText(mTitle.toUpperCase());
        }
        mIvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        ivHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(ViningPeasProductActivity.this, HelpActivity.class);
                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        prepareListData();

        // get the listview
        expListView = (AnimatedExpandableListView) findViewById(R.id.vppa_lvVarieties);

        expListView.setGroupIndicator(null);
        // preparing list data

        if (fieldBeansVos != null && fieldBeansVos.size() > 0) {

            if (fieldBeansVos.get(0).getmProductParentID() == Constants.PETIT_POIS_CATEGORY_ID) {
                expandableListAdapter = new ExpandableListAdapter(this, listDataHeader, listDataChild, true);
                expListView.setAdapter(expandableListAdapter);
            } else {

                viningExpandableListAdapter = new ViningExpandableListAdapter(this, listDataHeader, listDataChild);
                expListView.setAdapter(viningExpandableListAdapter);
            }
        }

        // setting list adapter


        expListView.setOnGroupClickListener(new ExpandableListView.OnGroupClickListener() {

            @Override
            public boolean onGroupClick(ExpandableListView parent, View v, int groupPosition, long id) {
                if (expListView.isGroupExpanded(groupPosition)) {
                    expListView.collapseGroup(groupPosition);

                } else {
                    expListView.expandGroup(groupPosition);

                }
                return true;
            }

        });


        expListView.setOnGroupExpandListener(new AnimatedExpandableListView.OnGroupExpandListener() {
            int previousGroup = -1;

            @Override
            public void onGroupExpand(int groupPosition) {
                if (groupPosition != previousGroup)
                    expListView.collapseGroup(previousGroup);
                previousGroup = groupPosition;
            }
        });

        if (isFromSearch) {
            expListView.expandGroup(0);
        }


    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    /**
     * Preparing the list data
     */
    private void prepareListData() {
        listDataHeader = new ArrayList<>();
        listDataChild = new HashMap<>();


        // Adding child data
        // values logic will be a for loop with size of data rows from table
        // and arraylist of ViningPeasVo type and vo.get(i).getProperty() in following
        //.setmValue() method

        for (int i = 0; i < fieldBeansVos.size(); i++) {

            listDataHeader.add(fieldBeansVos.get(i).getmProductName());

            ItemChildList = new ArrayList<>();

            ProductDetailVo productDetailVo0 = new ProductDetailVo();
            ItemChildList.add(productDetailVo0);

            ProductDetailVo productDetailVo21 = new ProductDetailVo();
            productDetailVo21.setmTitle("TRIAL LOCATION");
            productDetailVo21.setmValue("TH/NOC");
            productDetailVo21.setmHolValue("HOL");
            productDetailVo21.setHeader(true);
            ItemChildList.add(productDetailVo21);

            ProductDetailVo productDetailVo22 = new ProductDetailVo();
            ItemChildList.add(productDetailVo22);

            ProductDetailVo productDetailVo1 = new ProductDetailVo();
            productDetailVo1.setmTitle("Number of Trials");
            productDetailVo1.setmValue(fieldBeansVos.get(i).getmNumberofTrials_noc());
            productDetailVo1.setmHolValue(fieldBeansVos.get(i).getmNumberofTrials_hol());
            ItemChildList.add(productDetailVo1);

            ProductDetailVo productDetailVo2 = new ProductDetailVo();
            ItemChildList.add(productDetailVo2);


            ProductDetailVo productDetailVo4 = new ProductDetailVo();
            productDetailVo4.setmTitle("Breeder (UK Source)");
            productDetailVo4.setmValue(fieldBeansVos.get(i).getmBreeder_noc());
            productDetailVo4.setmHolValue(fieldBeansVos.get(i).getmBreeder_hol());
            ItemChildList.add(productDetailVo4);

            ProductDetailVo productDetailVo16 = new ProductDetailVo();
            ItemChildList.add(productDetailVo16);

            ProductDetailVo productDetailVo10 = new ProductDetailVo();
            productDetailVo10.setmTitle("TSW g");
            productDetailVo10.setmValue(fieldBeansVos.get(i).getmTSW_g_noc());
            productDetailVo10.setmHolValue(fieldBeansVos.get(i).getmTSW_g_hol());
            ItemChildList.add(productDetailVo10);

            ProductDetailVo productDetailVo28 = new ProductDetailVo();
            ItemChildList.add(productDetailVo28);

            ProductDetailVo productDetailVo5 = new ProductDetailVo();
            productDetailVo5.setmTitle("(@) TR 100");
            productDetailVo5.setHeader(true);
            ItemChildList.add(productDetailVo5);

            ProductDetailVo productDetailVo6 = new ProductDetailVo();
            if (fieldBeansVos.get(i).getmProductParentID() == Constants.PETIT_POIS_CATEGORY_ID) {
                productDetailVo6.setmTitle("Maturity to Waverex +/- days");
            } else {
                productDetailVo6.setmTitle("Maturity to Avola +/- days");
            }

            if (fieldBeansVos.get(i).getmTR100MaturityAvola_noc() != -100) {

                if (fieldBeansVos.get(i).getmTR100MaturityAvola_noc() > 0) {
                    productDetailVo6.setmValue("+" + String.valueOf(fieldBeansVos.get(i).getmTR100MaturityAvola_noc()));
                } else {
                    productDetailVo6.setmValue(String.valueOf(fieldBeansVos.get(i).getmTR100MaturityAvola_noc()));
                }
            } else {
                productDetailVo6.setmValue("");
            }

            if (fieldBeansVos.get(i).getmTR100MaturityAvola_hol() != -100) {
                if (fieldBeansVos.get(i).getmTR100MaturityAvola_hol() > 0) {
                    productDetailVo6.setmHolValue("+" + String.valueOf(fieldBeansVos.get(i).getmTR100MaturityAvola_hol()));
                } else {
                    productDetailVo6.setmHolValue(String.valueOf(fieldBeansVos.get(i).getmTR100MaturityAvola_hol()));
                }
            } else {
                productDetailVo6.setmHolValue("");
            }
            ItemChildList.add(productDetailVo6);

            ProductDetailVo productDetailVo7 = new ProductDetailVo();
            if (fieldBeansVos.get(i).getmProductParentID() == Constants.PETIT_POIS_CATEGORY_ID) {
                productDetailVo7.setmTitle("Yield % of Waverex");
            } else {
                productDetailVo7.setmTitle("Yield % of Oasis");
            }
            productDetailVo7.setmValue(fieldBeansVos.get(i).getmTR100YieldpercentOasis_noc());
            productDetailVo7.setmHolValue(fieldBeansVos.get(i).getmTR100YieldpercentOasis_hol());
            ItemChildList.add(productDetailVo7);

            ProductDetailVo productDetailVo8 = new ProductDetailVo();
            productDetailVo8.setmTitle("% in Size grade (Large)");
            productDetailVo8.setmValue(fieldBeansVos.get(i).getmTR100PercentSizeLarge_noc());
            productDetailVo8.setmHolValue(fieldBeansVos.get(i).getmTR100PercentSizeLarge_hol());
            ItemChildList.add(productDetailVo8);

            ProductDetailVo productDetailVo17 = new ProductDetailVo();
            productDetailVo17.setmTitle("% in Size grade (Medium)");
            productDetailVo17.setmValue(fieldBeansVos.get(i).getmTR100PercentSizeMedium_noc());
            productDetailVo17.setmHolValue(fieldBeansVos.get(i).getmTR100PercentSizeMedium_hol());
            ItemChildList.add(productDetailVo17);

            ProductDetailVo productDetailVo11 = new ProductDetailVo();
            productDetailVo11.setmTitle("% in Size grade (Small)");
            productDetailVo11.setmValue(fieldBeansVos.get(i).getmTR100PercentSizeSmall_noc());
            productDetailVo11.setmHolValue(fieldBeansVos.get(i).getmTR100PercentSizeSmall_hol());
            ItemChildList.add(productDetailVo11);

            ProductDetailVo productDetailVo18 = new ProductDetailVo();
            productDetailVo18.setmTitle("% in Size grade (Very Small)");
            productDetailVo18.setmValue(fieldBeansVos.get(i).getmTR100PercentSizeVerySmall_noc());
            productDetailVo18.setmHolValue(fieldBeansVos.get(i).getmTR100PercentSizeVerySmall_hol());
            ItemChildList.add(productDetailVo18);

            ProductDetailVo productDetailVo24 = new ProductDetailVo();
            ItemChildList.add(productDetailVo24);

            ProductDetailVo productDetailVo12 = new ProductDetailVo();
            productDetailVo12.setmTitle("(@) TR 120");
            productDetailVo12.setHeader(true);
            ItemChildList.add(productDetailVo12);

            ProductDetailVo productDetailVo13 = new ProductDetailVo();
            if (fieldBeansVos.get(i).getmProductParentID() == Constants.PETIT_POIS_CATEGORY_ID) {
                productDetailVo13.setmTitle("Yield % of Waverex");
            } else {
                productDetailVo13.setmTitle("Yield % of Oasis");
            }
            productDetailVo13.setmValue(fieldBeansVos.get(i).getmTR120YieldpercentOasis_noc());
            productDetailVo13.setmHolValue(fieldBeansVos.get(i).getmTR120YieldpercentOasis_hol());
            ItemChildList.add(productDetailVo13);

            ProductDetailVo productDetailVo25 = new ProductDetailVo();
            ItemChildList.add(productDetailVo25);

            ProductDetailVo productDetailVo14 = new ProductDetailVo();
            productDetailVo14.setmTitle("Haulm length cm");
            productDetailVo14.setmValue(fieldBeansVos.get(i).getmHaulmLength_cm_noc());
            productDetailVo14.setmHolValue(fieldBeansVos.get(i).getmHaulmLength_cm_hol());
            ItemChildList.add(productDetailVo14);

            ProductDetailVo productDetailVo19 = new ProductDetailVo();
            ItemChildList.add(productDetailVo19);

            ProductDetailVo productDetailVo26 = new ProductDetailVo();
            productDetailVo26.setmTitle("Disease");
            productDetailVo26.setHeader(true);
            ItemChildList.add(productDetailVo26);

            ProductDetailVo productDetailVo15 = new ProductDetailVo();
            productDetailVo15.setmTitle("Downy Mildew");
            productDetailVo15.setmValue(fieldBeansVos.get(i).getmDisease_Downymildew_noc());
            productDetailVo15.setmHolValue(fieldBeansVos.get(i).getmDisease_Downymildew_hol());
            productDetailVo15.setHeader(false);
            ItemChildList.add(productDetailVo15);

            ProductDetailVo productDetailVo27 = new ProductDetailVo();
            productDetailVo27.setmTitle("Powdery Mildew");
            productDetailVo27.setmValue(fieldBeansVos.get(i).getmDisease_Powderymildew_noc());
            productDetailVo27.setmHolValue(fieldBeansVos.get(i).getmDisease_Powderymildew_hol());
            productDetailVo27.setHeader(false);
            ItemChildList.add(productDetailVo27);


            ProductDetailVo productDetailVo20 = new ProductDetailVo();
            ItemChildList.add(productDetailVo20);

            listDataChild.put(listDataHeader.get(i), ItemChildList);
        }


    }

    @Override
    protected void onResume() {

        super.onResume();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, "ViningPeas" + "_" + mParentTitle.replace(" ", "") + "_" + mTitle.replace(" ", ""), null);

    }


}

