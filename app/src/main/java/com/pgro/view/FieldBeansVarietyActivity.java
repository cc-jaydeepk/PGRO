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
import com.pgro.app.R;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dao.FieldBeansDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.FieldBeansVo;

import java.util.ArrayList;

public class FieldBeansVarietyActivity extends BaseActivity {


    private Context mContext;
    private ProductCategoryAdapter mCategoryListAdapter;
    private ListView mLvVarieties;
    private ArrayList<CategoryVo> mCategoryList;
    private CategoryDao categoryDao;
    private ArrayList<FieldBeansVo> combiningPeasVos;
    private ArrayList<FieldBeansVo> filteredCombiningPeasVos;
    private FieldBeansDao fieldBeansDao;
    private ImageView ivBack, mIvHelp;
    private TextView mTvTitle;
    private String mTitle, mAnalyticsTitle;
    private int categoryId = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_field_beans_variety);

        mContext = FieldBeansVarietyActivity.this;

        categoryDao = new CategoryDao(mContext);
        fieldBeansDao = new FieldBeansDao(mContext);

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            mTitle = bundle.getString("title");
            categoryId = bundle.getInt("categoryId");
            mAnalyticsTitle = bundle.getString(Constants.KEY_ANALYTICS_TITLE);
        }

        initView();
    }


    private void initView() {

        mLvVarieties = (ListView) findViewById(R.id.fbva_lvVarieties);
        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        mIvHelp = (ImageView) findViewById(R.id.fbva_ivHelp);
        mTvTitle = (TextView) findViewById(R.id.fbva_tvTitle);

        mTvTitle.setText(mTitle.toUpperCase());
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        mIvHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(FieldBeansVarietyActivity.this, HelpActivity.class);

                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });


        setData();

        mCategoryListAdapter = new ProductCategoryAdapter(mContext, mCategoryList);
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

        mCategoryList = new ArrayList<>();
        mCategoryList = categoryDao.getChildCategories(categoryId);

        combiningPeasVos = new ArrayList<>();
        combiningPeasVos = fieldBeansDao.getFieldBeans();

    }


    private void openScreen(int position) {

        boolean hasChild = mCategoryList.get(position).ismHasChild() == 1;
        Intent intent;

        if (hasChild) {
            intent = new Intent(FieldBeansVarietyActivity.this, FieldBeansProductActivity.class);
            filteredCombiningPeasVos = new ArrayList<>();

            for (FieldBeansVo d : combiningPeasVos) {
                if (d.getmProductName() != null && d.getmProductParentID() == mCategoryList.get(position).getmCategoryId()) {
                    filteredCombiningPeasVos.add(d);
                }

            }

            intent.putExtra("peasList", filteredCombiningPeasVos);
            intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
            intent.putExtra("parentTitle", mTitle);
            intent.putExtra("parentId", mCategoryList.get(position).getmCategoryParentID());
        } else {

            intent = new Intent(FieldBeansVarietyActivity.this, CmsProductActivity.class);
            intent.putExtra("data", mCategoryList.get(position).getmDiscription());
            intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
            intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans_" + mTitle);
        }

        startActivity(intent);
        overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);

    }

    @Override
    protected void onResume() {

        super.onResume();
        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, mAnalyticsTitle.replace(" ","") + "_" + mTitle.replace(" ",""), null);

    }
}
