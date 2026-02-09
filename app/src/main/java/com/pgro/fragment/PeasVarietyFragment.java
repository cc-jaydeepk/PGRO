package com.pgro.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dao.CombiningPeasDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.CombiningPeasVo;
import com.pgro.view.CmsProductActivity;
import com.pgro.view.PeasProductsActivity;
import com.pgro.view.PeasVarietyActivity;

import java.util.ArrayList;

public class PeasVarietyFragment extends Fragment {

    private Context mContext;
    private ProductCategoryAdapter mCategoryListAdapter;
    private ListView mLvVarieties;
    private ArrayList<CategoryVo> mCategoryList;
    private CategoryDao categoryDao;
    private ArrayList<CombiningPeasVo> combiningPeasVos;
    private ArrayList<CombiningPeasVo> filterdCombiningPeasVos;
    private CombiningPeasDao combiningPeasDao;
    private ImageView ivBack, ivHelp;
    private TextView tvTitle;
    private int categoryId = 0;
    private String title;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_peas_variety, container, false);

        //mContext = PeasVarietyActivity.this;
        categoryDao = new CategoryDao(mContext);
        combiningPeasDao = new CombiningPeasDao(mContext);

        /*if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            categoryId = bundle.getInt("categoryId");
            title = bundle.getString("title");

        }*/

        Bundle bundle = getArguments();
        if (bundle != null) {
            categoryId = bundle.getInt("categoryId");
            title = bundle.getString("title");
        }


        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {
        mLvVarieties = (ListView) rootView.findViewById(R.id.pva_lvVarieties);
        // ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        //ivHelp = (ImageView) findViewById(R.id.pva_ivHelp);
        tvTitle = (TextView) rootView.findViewById(R.id.pva_tvTitle);

        if (title != null && !title.equalsIgnoreCase("")) {
            tvTitle.setText(title.toUpperCase());
        }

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

    private void setData() {

        mCategoryList = new ArrayList<>();
        mCategoryList = categoryDao.getChildCategories(categoryId);

        combiningPeasVos = new ArrayList<>();
        combiningPeasVos = combiningPeasDao.getCombiningPeas();


    }

    private void openScreen(int position) {

        boolean hasChild = mCategoryList.get(position).ismHasChild() == 1;
        Intent intent;

        if (hasChild) {
            intent = new Intent(getActivity(), PeasProductsActivity.class);
            filterdCombiningPeasVos = new ArrayList<>();

            for (CombiningPeasVo d : combiningPeasVos) {
                if (d.getmProductName() != null && d.getmProductParentID() == mCategoryList.get(position).getmCategoryId()) {
                    filterdCombiningPeasVos.add(d);
                }

            }

            intent.putExtra("peasList", filterdCombiningPeasVos);
            intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
            intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Peas_" + title.replace(" ", ""));

        } else {

            intent = new Intent(getActivity(), CmsProductActivity.class);
            intent.putExtra("data", mCategoryList.get(position).getmDiscription());
            intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
            intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Peas_" + title.replace(" ", ""));
        }

        startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);

    }

    @Override
    public void onResume() {

        super.onResume();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), "Peas_" + title.replace(" ", ""), null);

    }
}