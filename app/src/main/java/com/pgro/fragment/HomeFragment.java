package com.pgro.fragment;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.view.MainActivity;

public class HomeFragment extends Fragment implements View.OnClickListener {


    private View rootView;
    private LinearLayout mllPeas, mllFieldBeans, mllVining, mllPulses, mllLegumes, mllBeanSeedFly;
    private TextView mTvPests, mTvGrowhtStage, mTvCalculator, mTvReports;
    private FirebaseAnalytics mFirebaseAnalytics;

    public HomeFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_INTRODUCTION_SCREEN, null);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_home, container, false);

        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {
        mllPeas = (LinearLayout) rootView.findViewById(R.id.hf_llPeas);
        mllFieldBeans = (LinearLayout) rootView.findViewById(R.id.hf_llBeans);
        mllVining = (LinearLayout) rootView.findViewById(R.id.hf_llViningPeas);
        mllPulses = (LinearLayout) rootView.findViewById(R.id.hf_llPulses);
        mllLegumes = (LinearLayout) rootView.findViewById(R.id.hf_llLegumes);
        mllBeanSeedFly = (LinearLayout) rootView.findViewById(R.id.hf_llBeanSeedFly);
        mTvPests = (TextView) rootView.findViewById(R.id.hf_tvPests);
        mTvGrowhtStage = (TextView) rootView.findViewById(R.id.hf_tvGrowthStage);
        mTvCalculator = (TextView) rootView.findViewById(R.id.hf_tvCalculator);
        mTvReports = (TextView) rootView.findViewById(R.id.hf_tvReports);

        mllPeas.setOnClickListener(this);
        mllFieldBeans.setOnClickListener(this);
        mllVining.setOnClickListener(this);
        mllPulses.setOnClickListener(this);
        mllLegumes.setOnClickListener(this);
        mllBeanSeedFly.setOnClickListener(this);
        mTvPests.setOnClickListener(this);
        mTvGrowhtStage.setOnClickListener(this);
        mTvCalculator.setOnClickListener(this);
        mTvReports.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {

        Fragment fragment = null;

        switch (v.getId()) {

            case R.id.hf_llPeas:
                fragment = new PeasFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_llBeans:
                fragment = new FieldBeansFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_llViningPeas:
                fragment = new ViningPeasFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_llPulses:
                fragment = new OtherPulsesFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_llLegumes:
                fragment = new OtherLegumesFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_llBeanSeedFly:
                fragment = new PestsAndDiseaseFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_tvPests:
                fragment = new PestsAndDiseaseFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_tvGrowthStage:
                fragment = new GrowthStageLookupFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_tvCalculator:
                fragment = new CalculatorFragment();
                changeFragment(fragment);

                break;

            case R.id.hf_tvReports:
                fragment = new ReportsFragment();
                changeFragment(fragment);

                break;
        }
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
