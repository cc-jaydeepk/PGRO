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
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.app.R;
import com.pgro.adapter.SubCategoryAdapter;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.util.Utils;
import com.pgro.view.CalculatorActivity;
import com.pgro.view.CmsProductActivity;
import com.pgro.view.GrowthStageDetailActivity;
import com.pgro.view.MainActivity;
import com.pgro.view.PestAndDiseaseActivity;

import java.util.ArrayList;


public class SubCategoryFragment extends Fragment {

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    public ListView mLvSubCategory;
    public TextView mTxtCategoryName, mTxtMonitor, mTctCreateReport;
    public ArrayList<CategoryVo> mCategoryList;
    private CategoryDao categoryDao;
    private SubCategoryAdapter mSubCategory;
    private RelativeLayout mRlCreateReport;
    int receivedIntData;
    String categoryName;
    String storedCategoryNam;
    String weedControl;
    Boolean isWeedControl = false;
    int userId;
    FirebaseAnalytics mFirebaseAnalytics;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        categoryDao = new CategoryDao(getActivity());


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_sub_category, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        storedCategoryNam = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_CATEGORY_NAME, "");
        weedControl = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_WEED_CONTROL, "");
        Log.e("FDDD", "onCreateView: " + weedControl);


        Bundle bundle = getArguments();
        if (bundle != null) {
            receivedIntData = bundle.getInt("myIntKey", -1); // Default value is -1 if the key doesn't exist
            categoryName = bundle.getString(Constants.CATEGORY_NAME, "");
            // Use the receivedIntData as needed
            mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
            bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, categoryName);
            mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
        }

        //Log.e("sdd", "onCreateView: " + isWeedControl);
        userId = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_ID, 0);

        initView(rootView);


        return rootView;
    }

    private void initView(View rootView) {
        mLvSubCategory = rootView.findViewById(R.id.lvSubCategory);
        mTxtCategoryName = rootView.findViewById(R.id.txtCategoryName);
        mTxtMonitor = rootView.findViewById(R.id.txtMonitor);
        mTctCreateReport = rootView.findViewById(R.id.tctCreateReport);
        mRlCreateReport = rootView.findViewById(R.id.rlCreateReport);

        mTxtMonitor.setTypeface(face);
        mTxtCategoryName.setTypeface(face);
        mTctCreateReport.setTypeface(faceBold);

        mTxtCategoryName.setText(categoryName);

        if (categoryName.equalsIgnoreCase("Weed Control")) {
            mRlCreateReport.setVisibility(View.GONE);
            Utils.writeStringToSharedPref(getActivity(), Constants.KEY_CATEGORY_NAME, categoryName);
        }

        if (storedCategoryNam.equalsIgnoreCase("Weed Control")) {
            mRlCreateReport.setVisibility(View.GONE);
            // Toast.makeText(getActivity(), "Weed Control", Toast.LENGTH_SHORT).show();
        }


        if (categoryName.toUpperCase().contains("WEED")) {
            mRlCreateReport.setVisibility(View.GONE);
        }
        /*if (weedControl.toUpperCase().contains("WEED")) {
            mRlCreateReport.setVisibility(View.GONE);
        }*/


        setData();

        mSubCategory = new SubCategoryAdapter(getActivity(), mCategoryList);
        mLvSubCategory.setAdapter(mSubCategory);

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

        mLvSubCategory.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                openScreen(position);
            }
        });
    }

    private void setData() {

        mCategoryList = new ArrayList<>();

        mCategoryList = categoryDao.getCategoriesFromParentId(receivedIntData);

    }

    private void openScreen(int position) {

        int categoryId = mCategoryList.get(position).getmCategoryId();
        String categoryName = mCategoryList.get(position).getmCategoryName();
        boolean hasChild = mCategoryList.get(position).ismHasChild() == 1;


        if (categoryName.toUpperCase().contains("GROWTH STAGE GUIDE")) {

            Intent intent = new Intent(getActivity(), GrowthStageDetailActivity.class);
            intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
            intent.putExtra("data", mCategoryList.get(position).getmDiscription());
            getActivity().startActivity(intent);

        } else if (categoryName.toUpperCase().contains("WEED")) {
            if (hasChild) {

                Bundle bundle = new Bundle();
                bundle.putInt("myIntKey", categoryId);
                bundle.putString(Constants.CATEGORY_NAME, categoryName);
                //bundle.putBoolean();

                // Utils.writeStringToSharedPref(getActivity(), Constants.KEY_WEED_CONTROL, categoryName);

                Fragment fragment = new SubCategoryFragment();
                fragment.setArguments(bundle);
                changeFragment(fragment);
            } else {
               /* Intent intent = new Intent(getActivity(), CmsProductActivity.class);
                intent.putExtra("data", mCategoryList.get(position).getmDiscription());
                intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
                intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans");
                getActivity().startActivity(intent);
                getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/

                Bundle bundle = new Bundle();

                bundle.putString("data", mCategoryList.get(position).getmDiscription());
                bundle.putString("title", mCategoryList.get(position).getmCategoryName());
                bundle.putString("imageurl", mCategoryList.get(position).getImageUrls());
                bundle.putString(Constants.KEY_ANALYTICS_TITLE, "Field Beans");

                Fragment fragment = new CmsProductFragment();
                fragment.setArguments(bundle);
                changeFragment(fragment);
            }

           /* Bundle bundle = new Bundle();
            bundle.putInt("myIntKey", categoryId);
            bundle.putString(Constants.CATEGORY_NAME, categoryName);

            Fragment fragment = new SubCategoryFragment();
            fragment.setArguments(bundle);
            changeFragment(fragment);*/
        } else if (categoryName.toUpperCase().contains("SEED RATE CALCULATOR")) {

            Bundle bundle = new Bundle();
            bundle.putInt("calculatortype", Constants.SEED_RATE_CALCULATOR_TYPE);
            bundle.putString("title", categoryName);

            Fragment fragment = new CalculatorFragment();
            fragment.setArguments(bundle);
            changeFragment(fragment);

            /*Intent intent = new Intent(getActivity(), CalculatorActivity.class);
            intent.putExtra("calculatortype", Constants.SEED_RATE_CALCULATOR_TYPE);
            intent.putExtra("title", categoryName);
            startActivity(intent);
            getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/

        } else if (categoryName.toUpperCase().contains("LOSS IN WEIGHT CALCULATOR")) {

            Bundle bundle = new Bundle();
            bundle.putInt("calculatortype", Constants.LOSS_IN_WEIGHT_CALCULATOR_TYPE);
            bundle.putString("title", categoryName);

            Fragment fragment = new CalculatorFragment();
            fragment.setArguments(bundle);
            changeFragment(fragment);

            /*Intent intent = new Intent(getActivity(), CalculatorActivity.class);
            intent.putExtra("calculatortype", Constants.SEED_RATE_CALCULATOR_TYPE);
            intent.putExtra("title", categoryName);
            startActivity(intent);
            getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/

        } else {
            if (hasChild) {
                Bundle bundle = new Bundle();
                bundle.putInt("categoryId", categoryId);
                bundle.putString("title", categoryName);

                Fragment fragment = new PestAndDiseaseFragment();
                fragment.setArguments(bundle);
                changeFragment(fragment);
            } else {
                {
                    Bundle bundle = new Bundle();
                    bundle.putString("data", mCategoryList.get(position).getmDiscription());
                    bundle.putString("title", mCategoryList.get(position).getmCategoryName());
                    bundle.putString(Constants.KEY_ANALYTICS_TITLE, "Field Beans");

                    Fragment fragment = new CmsProductFragment();
                    fragment.setArguments(bundle);
                    changeFragment(fragment);
                }
               /* Intent intent = new Intent(getActivity(), CmsProductActivity.class);
                intent.putExtra("data", mCategoryList.get(position).getmDiscription());
                intent.putExtra("title", mCategoryList.get(position).getmCategoryName());
                intent.putExtra(Constants.KEY_ANALYTICS_TITLE, "Field Beans");
                getActivity().startActivity(intent);
                getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/
            }

        }

        /*Intent intent = new Intent(getActivity(), PestAndDiseaseActivity.class);
        intent.putExtra("categoryId", categoryId);
        intent.putExtra("title", categoryName);
        getActivity().startActivity(intent);
        getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/

        // Log.e("CATEGORYID", "openScreen: " + categoryId);

    }

    private void changeFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            fragmentTransaction.addToBackStack("" + fragmentManager.getBackStackEntryCount());
            fragmentTransaction.commit();

        }
    }
}