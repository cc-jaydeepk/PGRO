package com.pgro.fragment;


import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.view.GrowthStageDetailActivity;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class GrowthStageLookupFragment extends Fragment {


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
//        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_GROWTH_STAGE_LOOKUP, null);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, "GrowthStageLookup");
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_growth_stage_lookup, container, false);

        initView(rootView);

        return rootView;


    }


    private void initView(View rootView) {

        mLvCategories = (ListView) rootView.findViewById(R.id.gslf_lvCategories);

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

        mCategoryList = categoryDao.getChildCategories(Constants.GROWTH_STAGE_CATEGORY_ID);

    }


    private void openScreen(int position) {

        Intent intent = new Intent(getActivity(), GrowthStageDetailActivity.class);
        intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
        intent.putExtra("data", mCategoryList.get(position).getmDiscription());
        getActivity().startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
    }



}
