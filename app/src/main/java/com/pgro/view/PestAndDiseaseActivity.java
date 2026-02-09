package com.pgro.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.pgro.app.R;
import com.pgro.adapter.PestAndDiseasListAdapter;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;

import java.util.ArrayList;

public class PestAndDiseaseActivity extends BaseActivity {


    private Context mContext;
    private ArrayList<CategoryVo> mHeaderItemsList;
    private ArrayList<CategoryVo> mChildItemsList;
    private ArrayList<CategoryVo> mMergedList;
    private CategoryDao categoryDao;
    private ImageView ivBack, ivHelp;
    private TextView mTvTitle;
    private PestAndDiseasListAdapter mCategoryListAdapter;
    private ListView mLvVarieties;
    private String mTitle;
    private int categoryId = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pest_and_disease);

        mContext = PestAndDiseaseActivity.this;
        categoryDao = new CategoryDao(mContext);

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title");
            categoryId = bundle.getInt("categoryId");
        }

        initView();
    }


    private void initView() {

       // setData();

        mLvVarieties = (ListView) findViewById(R.id.pda_lvVarieties);
        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivHelp = (ImageView) findViewById(R.id.pda_ivHelp);
        mTvTitle = (TextView) findViewById(R.id.pda_tvTitle);

        mTvTitle.setText(mTitle.toUpperCase());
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

                Intent helpIntent = new Intent(PestAndDiseaseActivity.this, HelpActivity.class);
                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });


        setData();

        mCategoryListAdapter = new PestAndDiseasListAdapter(mContext, mMergedList);
        mLvVarieties.setAdapter(mCategoryListAdapter);

        mLvVarieties.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                if (!mMergedList.get(position).ismIsHeader())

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

        mHeaderItemsList = new ArrayList<>();
        mHeaderItemsList = categoryDao.getChildCategories(categoryId);

        mMergedList = new ArrayList<>();

        for (int i = 0; i < mHeaderItemsList.size(); i++) {

            mHeaderItemsList.get(i).setmIsHeader(true);
            mMergedList.add(mHeaderItemsList.get(i));

            mChildItemsList = new ArrayList<>();
            mChildItemsList = categoryDao.getChildCategories(mHeaderItemsList.get(i).getmCategoryId());

            if (mChildItemsList.size() > 1) {
                mChildItemsList.get(0).setmIsFirstChild(true);
                mChildItemsList.get(mChildItemsList.size() - 1).setmIsLastChild(true);
                mMergedList.addAll(mChildItemsList);
            } else if (mChildItemsList.size() == 1) {
                mChildItemsList.get(0).setmIsFirstChild(true);
                mChildItemsList.get(0).setmIsLastChild(true);
                mMergedList.addAll(mChildItemsList);
            }

        }

    }

    private void openScreen(int position) {

        Intent intent = new Intent(PestAndDiseaseActivity.this, PestsAndDiseaseDetailActivity.class);
        intent.putExtra("data", mMergedList.get(position).getmDiscription());
        intent.putExtra("urls", mMergedList.get(position).getImageUrls());
        intent.putExtra("title", mMergedList.get(position).getmCategoryName());
        intent.putExtra("pestOrDisease", mMergedList.get(position).getPestOrDiseases());
        intent.putExtra("cropType", mMergedList.get(position).getmCropType());
        intent.putExtra(Constants.KEY_ANALYTICS_TITLE, Constants.ANALYTICS_PEST_AND_DISEASE + "_" + mTitle.replace(" ", ""));

        startActivity(intent);
        overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
    }

    @Override
    protected void onResume() {

        super.onResume();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, Constants.ANALYTICS_PEST_AND_DISEASE + "_" + mTitle.replace(" ", ""), null);

    }
}
