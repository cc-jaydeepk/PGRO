package com.pgro.fragment;

import android.content.Context;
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
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.adapter.PestAndDiseasCategoryAdapter;
import com.pgro.adapter.PestAndDiseasListAdapter;
import com.pgro.adapter.ProductCategoryAdapter;
import com.pgro.adapter.SubCategoryAdapter;
import com.pgro.app.Constants;
import com.pgro.app.OnItemPestDieasesListener;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.util.Utils;
import com.pgro.view.PestAndDiseaseActivity;
import com.pgro.view.PestsAndDiseaseDetailActivity;

import java.util.ArrayList;


public class PestAndDiseaseFragment extends Fragment implements OnItemPestDieasesListener {
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    public ListView mLvVarieties;
    public TextView mTxtCategoryName, mTxtMonitor, mTctCreateReport;
    public RelativeLayout mRlCreateReport;

    int categoryId;
    String categoryName;
    public boolean isHeader = false;

    private CategoryDao categoryDao;
    // private PestAndDiseasCategoryAdapter mSubCategory;
    private PestAndDiseasCategoryAdapter mSubCategory;

    private ArrayList<CategoryVo> mHeaderItemsList;
    private ArrayList<CategoryVo> mMergedList;
    private ArrayList<CategoryVo> mChildItemsList;
    int userId;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        categoryDao = new CategoryDao(getActivity());

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_peas_category, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        Bundle bundle = getArguments();
        if (bundle != null) {
            categoryId = bundle.getInt("categoryId", -1); // Default value is -1 if the key doesn't exist
            categoryName = bundle.getString("title", "");
        }

        Log.e("CATEGORY", "onCreateView: " + categoryId);
        Log.e("CATEGORY", "onCreateView: " + categoryName);
        userId = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_ID, 0);

        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {
        mLvVarieties = rootView.findViewById(R.id.pda_lvVarieties);
        mTxtCategoryName = rootView.findViewById(R.id.txtCategoryName);
        mTxtMonitor = rootView.findViewById(R.id.txtMonitor);
        mRlCreateReport = rootView.findViewById(R.id.rlCreateReport);
        mTctCreateReport = rootView.findViewById(R.id.tctCreateReport);

        mTxtMonitor.setTypeface(face);
        mTxtCategoryName.setTypeface(face);
        mTctCreateReport.setTypeface(faceRegular);

        mTxtCategoryName.setText(categoryName);

        setData();

        /*mSubCategory = new PestAndDiseasCategoryAdapter(getActivity(), mCategoryList);
        mLvPeasCategory.setAdapter(mSubCategory);*/

        // mSubCategory = new PestAndDiseasCategoryAdapter(getActivity(), mMergedList, new PestAndDiseaseFragment());
        mSubCategory = new PestAndDiseasCategoryAdapter(getActivity(), mMergedList);
        mLvVarieties.setAdapter(mSubCategory);

        mLvVarieties.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                if (mMergedList != null && mMergedList.size() > 0) {
                    if (!mMergedList.get(position).ismIsHeader()) {
                        openScreen(position);
                    }
                }
            }
        });


        mRlCreateReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (userId == 0) {
                    Toast.makeText(getActivity(), "You need to login first.", Toast.LENGTH_LONG).show();
                } else {
                    Fragment fragment = new CreateReportFragment();
                    changeFragment(fragment);
                }

            }
        });
    }


    private void openScreen(int position) {

        /*Intent intent = new Intent(getActivity(), PestsAndDiseaseDetailActivity.class);
        intent.putExtra("data", mMergedList.get(position).getmDiscription());
        intent.putExtra("urls", mMergedList.get(position).getImageUrls());
        intent.putExtra("title", mMergedList.get(position).getmCategoryName());
        intent.putExtra("pestOrDisease", mMergedList.get(position).getPestOrDiseases());
        intent.putExtra("cropType", mMergedList.get(position).getmCropType());
        intent.putExtra(Constants.KEY_ANALYTICS_TITLE, Constants.ANALYTICS_PEST_AND_DISEASE + "_" + categoryName.replace(" ", ""));

        startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/


        Bundle bundle = new Bundle();
        bundle.putString("data", mMergedList.get(position).getmDiscription());
        bundle.putString("urls", mMergedList.get(position).getImageUrls());
        bundle.putString("title", mMergedList.get(position).getmCategoryName());
        bundle.putString("pestOrDisease", mMergedList.get(position).getPestOrDiseases());
        bundle.putString("cropType", mMergedList.get(position).getmCropType());
        bundle.putString(Constants.KEY_ANALYTICS_TITLE, Constants.ANALYTICS_PEST_AND_DISEASE + "_" + categoryName.replace(" ", ""));

        Fragment fragment = new PetsAndDiseaseDetailFragment();
        fragment.setArguments(bundle);
        changeFragment(fragment);
    }


    private void setData() {

        mHeaderItemsList = new ArrayList<>();
        mHeaderItemsList = categoryDao.getChildCategories(categoryId);

        mMergedList = new ArrayList<>();

        for (int i = 0; i < mHeaderItemsList.size(); i++) {

            mHeaderItemsList.get(i).ismIsHeader();
            Log.e("LOG", "setData: " + mHeaderItemsList.get(i).ismIsHeader());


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

    private void changeFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            fragmentTransaction.addToBackStack("PEST" + fragmentManager.getBackStackEntryCount());
            fragmentTransaction.commit();

        }
    }

    @Override
    public void onItemClicked(int position, boolean ismIsHeader) {
        isHeader = ismIsHeader;
        Log.e("DFTRYF", "onItemClicked: " + ismIsHeader);
        //openScreen(position);
        //Toast.makeText(getActivity(), "Item at position " + ismIsHeader, Toast.LENGTH_SHORT).show();
    }
}