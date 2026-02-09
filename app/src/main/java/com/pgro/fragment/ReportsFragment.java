package com.pgro.fragment;


import android.app.ProgressDialog;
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
import android.widget.TextView;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.AnalyticsListener;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.pgro.app.R;
import com.pgro.adapter.ReportListAdapter;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.customview.CustomTextView;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.CreateReportRequestVo;
import com.pgro.requestVo.GetReportRequestVo;
import com.pgro.responseVo.ReportResponseVo;
import com.pgro.util.Utils;
import com.pgro.view.ReportDetailActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class ReportsFragment extends Fragment {
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;


    private static final String TAG = ReportsFragment.class.getSimpleName();
    private View rootView;
    private ReportListAdapter reportListAdapter;
    private ListView mLvReports;
    private ArrayList<CreateReportRequestVo> mReportVoList;
    private ProgressDialog mProgressDialog;
    public CustomTextView tvTitle;
    private TextView txtNoreports;

    public ReportsFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_REPORT_LISTING, null);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.fragment_reports, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        initView(rootView);

        return rootView;
    }


    private void initView(View rootView) {

        mLvReports = (ListView) rootView.findViewById(R.id.rf_lvCategories);
        tvTitle = rootView.findViewById(R.id.rf_tvTitle);
        txtNoreports = rootView.findViewById(R.id.txtNoreports);
        tvTitle.setTypeface(face);

        getData();


        mLvReports.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

               /* Intent intent = new Intent(getActivity(), ReportDetailActivity.class);
                intent.putExtra("reportVo", mReportVoList.get(position));
                getActivity().startActivity(intent);
                getActivity().overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/

                Bundle bundle = new Bundle();
                bundle.putSerializable("reportVo", mReportVoList.get(position));

                Fragment fragment = new ReportDetailFragment();
                fragment.setArguments(bundle);
                changeFragment(fragment);
            }
        });

    }


    private void setData(JSONObject jsonResponse) {
        mReportVoList = new ArrayList<>();

        Gson gson = new Gson();
        ReportResponseVo reportResponseVo;

        try {
            reportResponseVo = gson.fromJson(jsonResponse.toString(), ReportResponseVo.class);

            if (reportResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                mReportVoList = reportResponseVo.getReportRequestVo();
                if (mReportVoList != null && mReportVoList.size() > 0) {


                    for (int i = 0; i < mReportVoList.size(); i++) {
                        String newDate = Utils.formateDate(mReportVoList.get(i).getDatetime());
                        mReportVoList.get(i).setDatetime(newDate);
                    }


                    reportListAdapter = new ReportListAdapter(getActivity(), mReportVoList);
                    mLvReports.setAdapter(reportListAdapter);

                    mLvReports.setEmptyView(txtNoreports);
                }

            } else if (reportResponseVo.getStatusCode() == 2) {
                Utils.showDialog(getActivity(), getString(R.string.app_name), reportResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
            } else {
                Utils.showDialog(getActivity(), getString(R.string.app_name), reportResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
            }
        } catch (Exception ex) {
            Log.d(TAG, " gson parse ex = " + ex.getMessage());
        }

    }

    private void getData() {

        if (Utils.isNetworkAvailable(getActivity())) {

            mProgressDialog = Utils.showProgressDialog(getActivity(), getString(R.string.app_name), getString(R.string.please_wait));
            mProgressDialog.setCancelable(false);
            mProgressDialog.show();

            fetchDataFromServer();

        } else {
            Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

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

    private void fetchDataFromServer() {

        GetReportRequestVo reportRequestVo = new GetReportRequestVo();

        int userId = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_ID, 0);
        String authToken = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_AUTH_TOKEN, "");

        reportRequestVo.setUserId(userId);

        if (BaseActivity.isTab) {
            reportRequestVo.setDeviceType(Constants.IS_TABLET);
        } else {
            reportRequestVo.setDeviceType(Constants.IS_PHONE);
        }

        Log.d(TAG, "ReportsRequstVo" + reportRequestVo.toString());

        JSONObject getUpdateJson = null;


        try {
            getUpdateJson = new JSONObject(reportRequestVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }


        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_GET_REPORTS)
                .addJSONObjectBody(getUpdateJson)
                .addHeaders(ApiConstants.KEY_AUH_TOKEN, authToken)
                .setTag(this)
                .setPriority(Priority.HIGH)
                .build()
                .setAnalyticsListener(new AnalyticsListener() {
                    @Override
                    public void onReceived(long timeTakenInMillis, long bytesSent, long bytesReceived, boolean isFromCache) {
                        Log.d(TAG, " timeTakenInMillis : " + timeTakenInMillis);
                        Log.d(TAG, " bytesSent : " + bytesSent);
                        Log.d(TAG, " bytesReceived : " + bytesReceived);
                        Log.d(TAG, " isFromCache : " + isFromCache);
                    }
                })
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d(TAG, "onResponse object : " + response.toString());

                        if (getActivity() != null && mProgressDialog != null && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }

                        setData(response);

                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }

                        Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

                        if (error.getErrorCode() != 0) {
                            // received ANError from server
                            // error.getErrorCode() - the ANError code from server
                            // error.getErrorBody() - the ANError body from server
                            // error.getErrorDetail() - just a ANError detail

                            Log.d(TAG, "onError errorCode : " + error.getErrorCode());
                            Log.d(TAG, "onError errorBody : " + error.getErrorBody());
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        } else {
                            // error.getErrorDetail() : connectionError, parseError, requestCancelledError
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        }
                    }
                });
    }

}
