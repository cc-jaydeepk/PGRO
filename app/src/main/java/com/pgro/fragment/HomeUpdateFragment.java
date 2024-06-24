package com.pgro.fragment;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.adapter.ProductCategoryUpdateAdapter;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dao.CategoryDataDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.util.Utils;
import com.pgro.view.CreateReportActivity;
import com.pgro.view.LoginActivity;
import com.pgro.view.PestAndDiseaseActivity;
import com.pgro.view.PestsAndDiseaseDetailActivity;

import java.util.ArrayList;

public class HomeUpdateFragment extends Fragment {

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    public TextView mTxtPgroMonitor, mTctCreateReport;
    //  public TextView mTxtCategoryMain, mTxtCategorySub;
    public ListView mLvCategoriesId;
    private CategoryDao categoryDao;
    public ArrayList<CategoryVo> mCategoryList;
    private ProductCategoryUpdateAdapter mCategoryListAdapter;
    public FrameLayout mFragmeLayout;
    public RelativeLayout mRlCreateReport;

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
        View rootView = inflater.inflate(R.layout.fragment_home_update, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {

        mTxtPgroMonitor = rootView.findViewById(R.id.txtPgroMonitor);
        mTctCreateReport = rootView.findViewById(R.id.tctCreateReport);
        // mTxtCategoryMain = rootView.findViewById(R.id.txtCategoryMain);
        //  mTxtCategorySub = rootView.findViewById(R.id.txtCategorySub);
        mLvCategoriesId = rootView.findViewById(R.id.lvCategories);
        mFragmeLayout = rootView.findViewById(R.id.frame_home_container_body);
        mRlCreateReport = rootView.findViewById(R.id.rlCreateReport);

        setData();

        mCategoryListAdapter = new ProductCategoryUpdateAdapter(getActivity(), mCategoryList);
        mLvCategoriesId.setAdapter(mCategoryListAdapter);

        mTxtPgroMonitor.setTypeface(face);
        mTctCreateReport.setTypeface(faceBold);
        mLvCategoriesId.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                openScreen(position);
            }
        });

        mRlCreateReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              /*  int categoryId = mCategoryList.get(position).getmCategoryId();
                int categoryParentId = mCategoryList.get(position).getmCategoryParentID();
                String categoryName = mCategoryList.get(position).getmCategoryName();
                Bundle bundle = new Bundle();
                bundle.putInt("myIntKey", categoryId);
                bundle.putString(Constants.CATEGORY_NAME, categoryName);*/

                /*Intent intent = new Intent(PestsAndDiseaseDetailActivity.this, CreateReportActivity.class);
                intent.putExtra("title", mTitle);
                intent.putExtra("cropType", cropType);
                intent.putExtra("pestOrDisease", pestOrDisease);
                startActivity(intent);*/

                Fragment fragment = new CreateReportFragment();
                //fragment.setArguments(bundle);
                changeFragment(fragment);
            }
        });
    }

    private void setData() {

        mCategoryList = new ArrayList<>();

        //mCategoryList = categoryDao.getCategoryParentIDVo(Constants.GROWTH_STAGE_CATEGORY_ID);
        //mCategoryList = categoryDao.getCryptoCategories(Constants.CRYPTO_CATEGORY_ID);
        mCategoryList = categoryDao.getAllCryptoCategories();

    }

    private void openScreen(int position) {

        int categoryId = mCategoryList.get(position).getmCategoryId();
        int categoryParentId = mCategoryList.get(position).getmCategoryParentID();
        String categoryName = mCategoryList.get(position).getmCategoryName();
        String pestAndDieses = mCategoryList.get(position).getPestOrDiseases();
        Bundle bundle = new Bundle();
        bundle.putInt("myIntKey", categoryId);
        bundle.putString(Constants.CATEGORY_NAME, categoryName);

        Utils.writeStringToSharedPref(getActivity(), Constants.KEY_CATEGORY_NAME, categoryName);

        Fragment fragment = new SubCategoryFragment();
        fragment.setArguments(bundle);
        changeFragment(fragment);

    }

    private void changeFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            fragmentTransaction.addToBackStack("" + fragmentManager.getBackStackEntryCount());
            // getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            fragmentTransaction.commit();

        }
    }


}