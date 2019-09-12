package com.pgro.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.view.CmsProductActivity;
import com.pgro.view.PeasVarietyActivity;
import com.pgro.view.PestAndDiseaseActivity;

import java.util.ArrayList;

import static android.content.Context.LAYOUT_INFLATER_SERVICE;

public class PestsAndDiseaseFragment extends Fragment {

    private View rootView;
    private TextView mTvTitle;
    private ProductCategoryAdapter mCategoryListAdapter;
    private ListView mLvCategories;
    private ArrayList<CategoryVo> mCategoryList;
    private CategoryDao categoryDao;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        categoryDao = new CategoryDao(getActivity());

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_PEST_AND_DISEASE, null);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_pests_and_disease, container, false);

        initView(rootView);

        return rootView;


    }


    private void initView(View rootView) {

        mLvCategories = (ListView) rootView.findViewById(R.id.pdf_lvCategories);

        setData();

        mCategoryListAdapter = new ProductCategoryAdapter(getActivity(), mCategoryList);
        mLvCategories.setAdapter(mCategoryListAdapter);

        mLvCategories.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                openScreen(position);
            }
        });

    }


    private void setData() {

        mCategoryList = new ArrayList<>();

        mCategoryList = categoryDao.getChildCategories(Constants.PEST_DISEASE_CATEGORY_ID);

    }


    private void openScreen(int position) {

        int categoryId = mCategoryList.get(position).getmCategoryId();

        Intent intent = new Intent(getActivity(), PestAndDiseaseActivity.class);
        intent.putExtra("categoryId", categoryId);
        intent.putExtra("title", mCategoryList.get(position).getmCategoryName());

        getActivity().startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
    }


}
