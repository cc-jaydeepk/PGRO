package com.pgro.fragment;

import static com.pgro.app.BaseActivity.isTab;

import android.app.ProgressDialog;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.AnalyticsListener;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.google.gson.Gson;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.RegisterUpdateVo;
import com.pgro.requestVo.UpdateProfileRequestVo;
import com.pgro.responseVo.RegisterUpdateResponseVo;
import com.pgro.responseVo.UpdateProfileResponseVo;
import com.pgro.util.Utils;
import com.pgro.view.MainActivity;
import com.pgro.view.OTPVarificationActivity;
import com.pgro.view.RegisterUpdateActivity;

import org.json.JSONException;
import org.json.JSONObject;

public class ProfileFragment extends Fragment implements View.OnClickListener {

    private static final String TAG = ProfileFragment.class.getSimpleName();

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private ProgressDialog mProgressDialog;

    public TextView mTxtMyAccount, mTxtCommuPref, mTxtCustome, mTxtEmailMe, mTxtCallMe, mTextMe;
    public Button mBtnUpdateDetails, mBtnCancel, mBtnSave;
    public EditText mEdtName, mEdtEmail, mEdtPhone;
    public CheckBox mCbUpdateEmail, mCbUpdateCall, mCbUpdateText;

    public int isupdateEmail = 0;
    public int isupdateCall = 0;
    public int isupdateText = 0;

    public boolean isTrueEmail = false;
    public boolean isTrueCall = false;
    public boolean isTrueText = false;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        //return inflater.inflate(R.layout.fragment_profile, container, false);
        View rootView = inflater.inflate(R.layout.fragment_profile, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        initView(rootView);

        //storedEmail = Utils.readStringFromSharedPref(getContext(), Constants.KEY_USER_NAME, "");
//        storedName = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_USER_NAME, "");
//        storedEmail = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_USER_EMAIL, "");

        return rootView;
    }

    private void initView(View rootView) {

        mTxtMyAccount = rootView.findViewById(R.id.txtMyAccount);
        mBtnUpdateDetails = rootView.findViewById(R.id.btnUpdateDetails);
        mBtnCancel = rootView.findViewById(R.id.btnCancel);
        mEdtName = rootView.findViewById(R.id.edtName);
        mEdtEmail = rootView.findViewById(R.id.edtEmail);
        mEdtPhone = rootView.findViewById(R.id.edtPhone);
        mTxtCommuPref = rootView.findViewById(R.id.txtCommuPref);
        mTxtCustome = rootView.findViewById(R.id.txtCustome);
        mTxtEmailMe = rootView.findViewById(R.id.txtEmailMe);
        mTxtCallMe = rootView.findViewById(R.id.txtCallMe);
        mTextMe = rootView.findViewById(R.id.textMe);
        mBtnSave = rootView.findViewById(R.id.btnSave);
        mCbUpdateEmail = rootView.findViewById(R.id.cbUpdateEmail);
        mCbUpdateCall = rootView.findViewById(R.id.cbUpdateCall);
        mCbUpdateText = rootView.findViewById(R.id.cbUpdateText);

        mTxtMyAccount.setTypeface(faceRegular);
        mBtnUpdateDetails.setTypeface(face);
        mBtnCancel.setTypeface(face);
        mEdtName.setTypeface(face);
        mEdtEmail.setTypeface(face);
        mEdtPhone.setTypeface(face);
        mTxtCommuPref.setTypeface(faceRegular);
        mTxtCustome.setTypeface(faceRegular);
        mTxtEmailMe.setTypeface(face);
        mTxtCallMe.setTypeface(face);
        mTextMe.setTypeface(face);
        mBtnSave.setTypeface(face);

        mEdtName.setEnabled(false);
        mEdtName.setFocusable(false);

        mEdtEmail.setEnabled(false);
        mEdtEmail.setFocusable(false);

        mEdtPhone.setEnabled(false);
        mEdtPhone.setFocusable(false);

        mCbUpdateEmail.setEnabled(false);
        mCbUpdateEmail.setClickable(false);

        mCbUpdateCall.setEnabled(false);
        mCbUpdateCall.setClickable(false);

        mCbUpdateText.setEnabled(false);
        mCbUpdateText.setClickable(false);

        String storedName = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_USER_NAME, "");
        String storedEmail = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_USER_EMAIL, "");
        String storedPhone = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_PHONE_NO, "");
        int emailMe = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_EMAILME, 0);
        int calleMe = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_CALLME, 0);
        int textMe = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_TEXTME, 0);

        mEdtName.setText(storedName);
        mEdtEmail.setText(storedEmail);
        mEdtPhone.setText(storedPhone);

        if (emailMe == 1) {
            mCbUpdateEmail.setChecked(true);
        } else {
            mCbUpdateEmail.setChecked(false);
        }

        if (calleMe == 1) {
            mCbUpdateCall.setChecked(true);
        } else {
            mCbUpdateCall.setChecked(false);
        }

        if (textMe == 1) {
            mCbUpdateText.setChecked(true);
        } else {
            mCbUpdateText.setChecked(false);
        }

        Log.e("CHECKBOXVALUE", "email: " + emailMe);
        Log.e("CHECKBOXVALUE", "call: " + calleMe);
        Log.e("CHECKBOXVALUE", "text: " + textMe);

        mBtnCancel.setOnClickListener(this);
        mBtnUpdateDetails.setOnClickListener(this);
        mBtnSave.setOnClickListener(this);



    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnUpdateDetails:
                mBtnSave.setVisibility(view.VISIBLE);

                mEdtName.setEnabled(true);
                mEdtName.setFocusable(true);
                mEdtName.setClickable(true);
                mEdtName.setFocusableInTouchMode(true);

                mEdtEmail.setEnabled(true);
                mEdtEmail.setFocusable(true);
                mEdtEmail.setClickable(true);
                mEdtEmail.setFocusableInTouchMode(true);

                mEdtPhone.setEnabled(true);
                mEdtPhone.setFocusable(true);
                mEdtPhone.setClickable(true);
                mEdtPhone.setFocusableInTouchMode(true);

                mCbUpdateEmail.setEnabled(true);
                mCbUpdateEmail.setClickable(true);

                mCbUpdateCall.setEnabled(true);
                mCbUpdateCall.setClickable(true);

                mCbUpdateText.setEnabled(true);
                mCbUpdateText.setClickable(true);
                break;

            case R.id.btnSave:
                updateUserProfile();
                break;

            case R.id.btnCancel:
                getActivity().finish();
                break;
        }
    }

    private void updateUserProfile() {
        if (Utils.isNetworkAvailable(getActivity())) {

            mProgressDialog = Utils.showProgressDialog(getActivity(), getString(R.string.update_profile_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            mProgressDialog.show();

            updateUserProfileWS();

        } else {
            Utils.showDialog(getActivity(), getString(R.string.update_profile_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void updateUserProfileWS() {

        UpdateProfileRequestVo updateProfileVo = new UpdateProfileRequestVo();

        String authToken = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_AUTH_TOKEN, "");

        updateProfileVo.setName(mEdtName.getText().toString().trim());
        updateProfileVo.setEmail(mEdtEmail.getText().toString().trim());
        updateProfileVo.setPhone(mEdtPhone.getText().toString().trim());

        if (mCbUpdateEmail.isChecked()) {
            updateProfileVo.setEmail_me(1);
        } else {
            updateProfileVo.setEmail_me(0);
        }

        if (mCbUpdateCall.isChecked()) {
            updateProfileVo.setCall_me(1);
        } else {
            updateProfileVo.setCall_me(0);
        }

        if (mCbUpdateText.isChecked()) {
            updateProfileVo.setText_me(1);
        } else {
            updateProfileVo.setText_me(0);
        }

        Log.d("updateProfileVo", "registrationVo" + updateProfileVo.toString());

        JSONObject registerJson = null;


        try {
            registerJson = new JSONObject(updateProfileVo.toString());
        } catch (JSONException e) {
            Log.d("updateProfileVo", "json Parse ex = " + e.getMessage());
        }


        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_UPDATE_PROFILE)
                .addJSONObjectBody(registerJson)
                .addHeaders(ApiConstants.KEY_AUH_TOKEN, authToken)
                .setTag(this)
                .setPriority(Priority.MEDIUM)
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

                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }


                        isTrueEmail = false;
                        isTrueCall = false;
                        isTrueText = false;

                        Gson gson = new Gson();
                        UpdateProfileResponseVo updateProfileResponseVo;
                        updateProfileResponseVo = gson.fromJson(response.toString(), UpdateProfileResponseVo.class);

                        try {
                            if (updateProfileResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                                String updadeName = updateProfileResponseVo.getUser().getName();
                                String updadeEmail = updateProfileResponseVo.getUser().getEmail();
                                String updadePhone = updateProfileResponseVo.getUser().getPhone();

                                mEdtName.setText(Editable.Factory.getInstance().newEditable(updadeName));
                                mEdtEmail.setText(Editable.Factory.getInstance().newEditable(updadeEmail));
                                mEdtPhone.setText(Editable.Factory.getInstance().newEditable(updadePhone));

                                mEdtName.setEnabled(false);
                                mEdtName.setFocusable(false);

                                mEdtEmail.setEnabled(false);
                                mEdtEmail.setFocusable(false);

                                mEdtPhone.setEnabled(false);
                                mEdtPhone.setFocusable(false);

                                mCbUpdateEmail.setEnabled(false);
                                mCbUpdateEmail.setClickable(false);

                                mCbUpdateCall.setEnabled(false);
                                mCbUpdateCall.setClickable(false);

                                mCbUpdateText.setEnabled(false);
                                mCbUpdateText.setClickable(false);

                                Utils.writeIntToSharedPref(getActivity(), Constants.KEY_USER_EMAILME, updateProfileResponseVo.getUser().getEmail_me());
                                Utils.writeIntToSharedPref(getActivity(), Constants.KEY_USER_CALLME, updateProfileResponseVo.getUser().getCall_me());
                                Utils.writeIntToSharedPref(getActivity(), Constants.KEY_USER_TEXTME, updateProfileResponseVo.getUser().getText_me());

                                if (updateProfileResponseVo.getUser().getEmail_me() == 1) {
                                    mCbUpdateEmail.setChecked(true);
                                } else {
                                    mCbUpdateEmail.setChecked(false);
                                }

                                if (updateProfileResponseVo.getUser().getCall_me() == 1) {
                                    mCbUpdateCall.setChecked(true);
                                } else {
                                    mCbUpdateCall.setChecked(false);
                                }

                                if (updateProfileResponseVo.getUser().getText_me() == 1) {
                                    mCbUpdateText.setChecked(true);
                                } else {
                                    mCbUpdateText.setChecked(false);
                                }

                                /*mCbUpdateEmail.setEnabled(false);
                                mCbUpdateCall.setEnabled(false);
                                mCbUpdateText.setEnabled(false);*/

                                mBtnSave.setVisibility(View.GONE);

//                                Utils.writeIntToSharedPref(getActivity(), Constants.KEY_USER_ID, updateProfileResponseVo.getUser().getId());
//
//                                Utils.writeIntToSharedPref(getActivity(), Constants.KEY_USER_EMAILME, updateProfileResponseVo.getUser().getEmail_me());
//                                Utils.writeIntToSharedPref(getActivity(), Constants.KEY_USER_CALLME, updateProfileResponseVo.getUser().getCall_me());
//                                Utils.writeIntToSharedPref(getActivity(), Constants.KEY_USER_TEXTME, updateProfileResponseVo.getUser().getText_me());
//
//                                Utils.writeStringToSharedPref(getActivity(), Constants.KEY_USER_NAME, updateProfileResponseVo.getUser().getName());
//                                Utils.writeStringToSharedPref(getActivity(), Constants.KEY_USER_EMAIL, updateProfileResponseVo.getUser().getEmail());
//                                Utils.writeStringToSharedPref(getActivity(), Constants.KEY_PHONE_NO, updateProfileResponseVo.getUser().getPhone());
//                                Utils.writeBoolToSharedPref(getActivity(), Constants.KEY_IS_REGISTERD, true);

                                Utils.showDialog(getActivity(), getString(R.string.update_profile_title), updateProfileResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, false);
                            } else if (updateProfileResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                Utils.showDialog(getActivity(), getString(R.string.update_profile_title), updateProfileResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                        }


                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }
                        Utils.showDialog(getActivity(), getString(R.string.update_profile_title), getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

                        if (error.getErrorCode() != 0) {
                            // received ANError from server
                            Log.d(TAG, "onError errorCode : " + error.getErrorCode());
                            Log.d(TAG, "onError errorBody : " + error.getErrorBody());
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        } else {
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        }
                    }
                });
    }


}