package com.pgro.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.dao.ViningPeasDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.ViningPeasVo;

import java.util.ArrayList;

public class ViningPeasMaturityActivity extends BaseActivity {


    private Context mContext;
    private ProductCategoryAdapter mCategoryListAdapter;
    private ListView mLvVarieties;
    private ArrayList<CategoryVo> maturityList;
    private ArrayList<ViningPeasVo> viningPeasVos;
    private ArrayList<ViningPeasVo> filteredViningPeasVos;
    private ViningPeasDao viningPeasDao;
    private ImageView ivBack, ivHelp;
    private TextView mTvTitle;
    private String mTitle;
    private int categoryId = 0;
    private int firstCount = 0;
    private int secondCount = 0;
    private int thirdCount = 0;
    private int fourthCount = 0;
    private int fifthCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vining_peas_maturity);

        mContext = ViningPeasMaturityActivity.this;
        viningPeasDao = new ViningPeasDao(mContext);

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title");
            categoryId = bundle.getInt("categoryId");
        }


        initView();
    }


    private void initView() {

        mLvVarieties = (ListView) findViewById(R.id.vpma_lvVarieties);
        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivHelp = (ImageView) findViewById(R.id.vpma_ivHelp);
        mTvTitle = (TextView) findViewById(R.id.vpma_tvTitle);

        if (categoryId == Constants.PETIT_POIS_CATEGORY_ID) {
            mTvTitle.setText(getString(R.string.maturity_to_waverex));
        }


        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        ivHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(ViningPeasMaturityActivity.this, HelpActivity.class);
                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        setData();

        mCategoryListAdapter = new ProductCategoryAdapter(mContext, maturityList);
        mLvVarieties.setAdapter(mCategoryListAdapter);

        mLvVarieties.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                openScreen(position);
            }
        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }

    private void setData() {

        viningPeasVos = new ArrayList<>();
        viningPeasVos = viningPeasDao.getAllViningPeas();

        countItems();

    }


    private void countItems() {
        for (ViningPeasVo d : viningPeasVos) {

            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() <= 1 && d.getmTR100MaturityAvola_hol() > -100)) {
                firstCount++;
            }
            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() <= 1 && d.getmTR100MaturityAvola_noc() > -100)) {
                firstCount++;
            }


            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 2 && d.getmTR100MaturityAvola_hol() <= 5)) {
                secondCount++;
            }
            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 2 && d.getmTR100MaturityAvola_noc() <= 5)) {
                secondCount++;
            }


            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 6 && d.getmTR100MaturityAvola_hol() <= 10)) {
                thirdCount++;
            }
            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 6 && d.getmTR100MaturityAvola_noc() <= 10)) {
                thirdCount++;
            }


            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 11 && d.getmTR100MaturityAvola_hol() <= 15)) {
                fourthCount++;
            }
            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 11 && d.getmTR100MaturityAvola_noc() <= 15)) {
                fourthCount++;
            }

            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && d.getmTR100MaturityAvola_hol() >= 16) {
                fifthCount++;
            }
            if (d.getmProductName() != null && d.getmProductParentID() == categoryId && d.getmTR100MaturityAvola_noc() >= 16) {
                fifthCount++;
            }


        }

        Log.d("Maturity", "first = " + firstCount + " second = " + secondCount + " third = " + thirdCount + " fourth = " + fourthCount + " fifth = " + fifthCount);

        maturityList = new ArrayList<>();

        if (firstCount > 0) {
            CategoryVo viningPeasVo1 = new CategoryVo();
            viningPeasVo1.setmCategoryName("+1 or less");
            maturityList.add(viningPeasVo1);
        }

        if (secondCount > 0) {
            CategoryVo viningPeasVo2 = new CategoryVo();
            viningPeasVo2.setmCategoryName("+2 to +5");
            maturityList.add(viningPeasVo2);
        }

        if (thirdCount > 0) {
            CategoryVo viningPeasVo3 = new CategoryVo();
            viningPeasVo3.setmCategoryName("+6 to +10");
            maturityList.add(viningPeasVo3);
        }

        if (fourthCount > 0) {
            CategoryVo viningPeasVo4 = new CategoryVo();
            viningPeasVo4.setmCategoryName("+11 to +15");
            maturityList.add(viningPeasVo4);
        }

        if (fifthCount > 0) {
            CategoryVo viningPeasVo5 = new CategoryVo();
            viningPeasVo5.setmCategoryName("+16 or more");
            maturityList.add(viningPeasVo5);
        }


    }

    private void openScreen(int position) {

        Intent intent = new Intent(ViningPeasMaturityActivity.this, ViningPeasProductActivity.class);
        filteredViningPeasVos = new ArrayList<>();

        if (maturityList.get(position).getmCategoryName().equalsIgnoreCase("+1 or less")) {

            for (ViningPeasVo d : viningPeasVos) {

                ViningPeasVo viningPeasVo = new ViningPeasVo();

                viningPeasVo.setmProductName(d.getmProductName());
                viningPeasVo.setmProductID(d.getmProductID());
                viningPeasVo.setmProductParentID(d.getmProductParentID());

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() <= 1 && d.getmTR100MaturityAvola_hol() > -100)) {

                    viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                    viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                    viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                    viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                    viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                    viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                    viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                    viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                    viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                    viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                    viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                    viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                    viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                }

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() <= 1 && d.getmTR100MaturityAvola_noc() > -100)) {

                    viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                    viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                    viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                    viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                    viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                    viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                    viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                    viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                    viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                    viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                    viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                    viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                    viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                }

                Log.d("ViningMatur", "categoryId = " + viningPeasVo.getmProductParentID() + " maturity_hol = " + viningPeasVo.getmTR100MaturityAvola_hol() + " maturity_noc = " + viningPeasVo.getmTR100MaturityAvola_noc());

                if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                    filteredViningPeasVos.add(viningPeasVo);

            }
        } else if (maturityList.get(position).getmCategoryName().equalsIgnoreCase("+2 to +5")) {
            for (ViningPeasVo d : viningPeasVos) {

                ViningPeasVo viningPeasVo = new ViningPeasVo();

                viningPeasVo.setmProductName(d.getmProductName());
                viningPeasVo.setmProductID(d.getmProductID());
                viningPeasVo.setmProductParentID(d.getmProductParentID());

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 2 && d.getmTR100MaturityAvola_hol() <= 5)) {

                    viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                    viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                    viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                    viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                    viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                    viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                    viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                    viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                    viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                    viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                    viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                    viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                    viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                }

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 2 && d.getmTR100MaturityAvola_noc() <= 5)) {

                    viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                    viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                    viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                    viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                    viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                    viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                    viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                    viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                    viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                    viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                    viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                    viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                    viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                }


                if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                    filteredViningPeasVos.add(viningPeasVo);

            }
        } else if (maturityList.get(position).getmCategoryName().equalsIgnoreCase("+6 to +10")) {

            for (ViningPeasVo d : viningPeasVos) {

                ViningPeasVo viningPeasVo = new ViningPeasVo();

                viningPeasVo.setmProductName(d.getmProductName());
                viningPeasVo.setmProductID(d.getmProductID());
                viningPeasVo.setmProductParentID(d.getmProductParentID());

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 6 && d.getmTR100MaturityAvola_hol() <= 10)) {

                    viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                    viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                    viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                    viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                    viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                    viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                    viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                    viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                    viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                    viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                    viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                    viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                    viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                }

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 6 && d.getmTR100MaturityAvola_noc() <= 10)) {

                    viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                    viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                    viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                    viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                    viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                    viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                    viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                    viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                    viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                    viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                    viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                    viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                    viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                }


                if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                    filteredViningPeasVos.add(viningPeasVo);

            }

        } else if (maturityList.get(position).getmCategoryName().equalsIgnoreCase("+11 to +15")) {

            for (ViningPeasVo d : viningPeasVos) {

                ViningPeasVo viningPeasVo = new ViningPeasVo();

                viningPeasVo.setmProductName(d.getmProductName());
                viningPeasVo.setmProductID(d.getmProductID());
                viningPeasVo.setmProductParentID(d.getmProductParentID());

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 11 && d.getmTR100MaturityAvola_hol() <= 15)) {

                    viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                    viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                    viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                    viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                    viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                    viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                    viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                    viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                    viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                    viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                    viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                    viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                    viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                }

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 11 && d.getmTR100MaturityAvola_noc() <= 15)) {

                    viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                    viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                    viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                    viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                    viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                    viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                    viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                    viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                    viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                    viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                    viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                    viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                    viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                }


                if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                    filteredViningPeasVos.add(viningPeasVo);

            }

        } else if (maturityList.get(position).getmCategoryName().equalsIgnoreCase("+16 or more")) {

            for (ViningPeasVo d : viningPeasVos) {

                ViningPeasVo viningPeasVo = new ViningPeasVo();

                viningPeasVo.setmProductName(d.getmProductName());
                viningPeasVo.setmProductID(d.getmProductID());
                viningPeasVo.setmProductParentID(d.getmProductParentID());

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && d.getmTR100MaturityAvola_hol() >= 16) {

                    viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                    viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                    viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                    viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                    viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                    viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                    viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                    viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                    viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                    viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                    viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                    viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                    viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                }

                if (d.getmProductName() != null && d.getmProductParentID() == categoryId && d.getmTR100MaturityAvola_noc() >= 16) {

                    viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                    viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                    viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                    viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                    viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                    viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                    viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                    viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                    viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                    viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                    viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                    viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                    viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                }


                if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                    filteredViningPeasVos.add(viningPeasVo);

            }
        }



        /*switch (position) {

            case 0:

                for (ViningPeasVo d : viningPeasVos) {

                    ViningPeasVo viningPeasVo = new ViningPeasVo();

                    viningPeasVo.setmProductName(d.getmProductName());
                    viningPeasVo.setmProductID(d.getmProductID());
                    viningPeasVo.setmProductParentID(d.getmProductParentID());

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() <= 1 && d.getmTR100MaturityAvola_hol() > -100)) {

                        viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                        viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                        viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                        viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                        viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                        viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                        viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                        viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                        viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                        viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                        viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                        viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                        viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                    }

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() <= 1 && d.getmTR100MaturityAvola_noc() > -100)) {

                        viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                        viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                        viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                        viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                        viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                        viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                        viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                        viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                        viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                        viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                        viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                        viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                        viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                    }

                    Log.d("ViningMatur", "categoryId = " + viningPeasVo.getmProductParentID() + " maturity_hol = " + viningPeasVo.getmTR100MaturityAvola_hol() + " maturity_noc = " + viningPeasVo.getmTR100MaturityAvola_noc());

                    if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                        filteredViningPeasVos.add(viningPeasVo);

                }

                break;


            case 1:

                for (ViningPeasVo d : viningPeasVos) {

                    ViningPeasVo viningPeasVo = new ViningPeasVo();

                    viningPeasVo.setmProductName(d.getmProductName());
                    viningPeasVo.setmProductID(d.getmProductID());
                    viningPeasVo.setmProductParentID(d.getmProductParentID());

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 2 && d.getmTR100MaturityAvola_hol() <= 5)) {

                        viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                        viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                        viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                        viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                        viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                        viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                        viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                        viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                        viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                        viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                        viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                        viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                        viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                    }

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 2 && d.getmTR100MaturityAvola_noc() <= 5)) {

                        viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                        viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                        viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                        viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                        viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                        viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                        viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                        viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                        viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                        viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                        viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                        viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                        viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                    }


                    if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                        filteredViningPeasVos.add(viningPeasVo);

                }

                break;

            case 2:

                for (ViningPeasVo d : viningPeasVos) {

                    ViningPeasVo viningPeasVo = new ViningPeasVo();

                    viningPeasVo.setmProductName(d.getmProductName());
                    viningPeasVo.setmProductID(d.getmProductID());
                    viningPeasVo.setmProductParentID(d.getmProductParentID());

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 6 && d.getmTR100MaturityAvola_hol() <= 10)) {

                        viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                        viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                        viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                        viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                        viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                        viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                        viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                        viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                        viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                        viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                        viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                        viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                        viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                    }

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 6 && d.getmTR100MaturityAvola_noc() <= 10)) {

                        viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                        viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                        viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                        viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                        viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                        viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                        viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                        viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                        viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                        viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                        viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                        viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                        viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                    }


                    if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                        filteredViningPeasVos.add(viningPeasVo);

                }

                break;


            case 3:

                for (ViningPeasVo d : viningPeasVos) {

                    ViningPeasVo viningPeasVo = new ViningPeasVo();

                    viningPeasVo.setmProductName(d.getmProductName());
                    viningPeasVo.setmProductID(d.getmProductID());
                    viningPeasVo.setmProductParentID(d.getmProductParentID());

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_hol() >= 11 && d.getmTR100MaturityAvola_hol() <= 15)) {

                        viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                        viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                        viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                        viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                        viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                        viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                        viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                        viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                        viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                        viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                        viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                        viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                        viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                    }

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && (d.getmTR100MaturityAvola_noc() >= 11 && d.getmTR100MaturityAvola_noc() <= 15)) {

                        viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                        viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                        viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                        viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                        viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                        viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                        viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                        viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                        viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                        viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                        viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                        viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                        viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                    }


                    if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                        filteredViningPeasVos.add(viningPeasVo);

                }

                break;


            case 4:

                for (ViningPeasVo d : viningPeasVos) {

                    ViningPeasVo viningPeasVo = new ViningPeasVo();

                    viningPeasVo.setmProductName(d.getmProductName());
                    viningPeasVo.setmProductID(d.getmProductID());
                    viningPeasVo.setmProductParentID(d.getmProductParentID());

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && d.getmTR100MaturityAvola_hol() >= 16) {

                        viningPeasVo.setmNumberofTrials_hol(d.getmNumberofTrials_hol());
                        viningPeasVo.setmBreeder_hol(d.getmBreeder_hol());
                        viningPeasVo.setmTSW_g_hol(d.getmTSW_g_hol());
                        viningPeasVo.setmTR100MaturityAvola_hol(d.getmTR100MaturityAvola_hol());
                        viningPeasVo.setmTR100YieldpercentOasis_hol(d.getmTR100YieldpercentOasis_hol());
                        viningPeasVo.setmTR100PercentSizeLarge_hol(d.getmTR100PercentSizeLarge_hol());
                        viningPeasVo.setmTR100PercentSizeMedium_hol(d.getmTR100PercentSizeMedium_hol());
                        viningPeasVo.setmTR100PercentSizeSmall_hol(d.getmTR100PercentSizeSmall_hol());
                        viningPeasVo.setmTR100PercentSizeVerySmall_hol(d.getmTR100PercentSizeVerySmall_hol());
                        viningPeasVo.setmTR120YieldpercentOasis_hol(d.getmTR120YieldpercentOasis_hol());
                        viningPeasVo.setmHaulmLength_cm_hol(d.getmHaulmLength_cm_hol());
                        viningPeasVo.setmDisease_Downymildew_hol(d.getmDisease_Downymildew_hol());
                        viningPeasVo.setmDisease_Powderymildew_hol(d.getmDisease_Powderymildew_hol());

                    }

                    if (d.getmProductName() != null && d.getmProductParentID() == categoryId && d.getmTR100MaturityAvola_noc() >= 16) {

                        viningPeasVo.setmNumberofTrials_noc(d.getmNumberofTrials_noc());
                        viningPeasVo.setmBreeder_noc(d.getmBreeder_noc());
                        viningPeasVo.setmTSW_g_noc(d.getmTSW_g_noc());
                        viningPeasVo.setmTR100MaturityAvola_noc(d.getmTR100MaturityAvola_noc());
                        viningPeasVo.setmTR100YieldpercentOasis_noc(d.getmTR100YieldpercentOasis_noc());
                        viningPeasVo.setmTR100PercentSizeLarge_noc(d.getmTR100PercentSizeLarge_noc());
                        viningPeasVo.setmTR100PercentSizeMedium_noc(d.getmTR100PercentSizeMedium_noc());
                        viningPeasVo.setmTR100PercentSizeSmall_noc(d.getmTR100PercentSizeSmall_noc());
                        viningPeasVo.setmTR100PercentSizeVerySmall_noc(d.getmTR100PercentSizeVerySmall_noc());
                        viningPeasVo.setmTR120YieldpercentOasis_noc(d.getmTR120YieldpercentOasis_noc());
                        viningPeasVo.setmHaulmLength_cm_noc(d.getmHaulmLength_cm_noc());
                        viningPeasVo.setmDisease_Downymildew_noc(d.getmDisease_Downymildew_noc());
                        viningPeasVo.setmDisease_Powderymildew_noc(d.getmDisease_Powderymildew_noc());
                    }


                    if (viningPeasVo.getmProductParentID() == categoryId && (viningPeasVo.getmTR100MaturityAvola_hol() != -100 || viningPeasVo.getmTR100MaturityAvola_noc() != -100))
                        filteredViningPeasVos.add(viningPeasVo);

                }

                break;


        }
*/

        intent.putExtra("viningPeasList", filteredViningPeasVos);
        intent.putExtra("title", maturityList.get(position).getmCategoryName());
        intent.putExtra("parentTitle", mTitle);
        startActivity(intent);
        overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);

    }

    @Override
    protected void onResume() {

        super.onResume();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, Constants.ANALYTICS_VINING_PEAS_MATURITY, null);

    }

}
