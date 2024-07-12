package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.AnalyticsListener;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.google.gson.Gson;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.ForgotPassRequestVo;
import com.pgro.requestVo.OTPVerifyRequestVo;
import com.pgro.responseVo.ForgotPassResponseVo;
import com.pgro.responseVo.VerifyOTPResponseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

public class OTPVarificationActivity extends AppCompatActivity implements View.OnClickListener {
    private static final String TAG = OTPVarificationActivity.class.getSimpleName();
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;
    private Button codeSubmitButton, mBtnCancel;
    private EditText mEdtCode;
    private TextView mTxtVerifyOTP;
    private ProgressDialog mProgressDialog;
    private Context mContext;
    String emailId = "";
    String storedEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otpvarification);
        mContext = OTPVarificationActivity.this;


        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String emailId = prefs.getString(Constants.KEY_USER_EMAIL, "");
        Log.e("DDDDDD", "onCreate: " + emailId);

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getAssets(), "font/Montserrat-Bold.ttf");

        initView();
    }

    private void initView() {

        storedEmail = Utils.readStringFromSharedPref(OTPVarificationActivity.this, "EMAIL", "");
        Log.e("FFFFF", "initView: " + storedEmail);
        codeSubmitButton = findViewById(R.id.btnCodeSubmit);
        mEdtCode = findViewById(R.id.edtCode);
        mTxtVerifyOTP = findViewById(R.id.txtVerifyOTP);
        mBtnCancel = findViewById(R.id.btnCancel);

        mTxtVerifyOTP.setTypeface(face);
        mEdtCode.setTypeface(face);
        codeSubmitButton.setTypeface(face);
        mBtnCancel.setTypeface(face);

        codeSubmitButton.setOnClickListener(this);
        mBtnCancel.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnCodeSubmit:
                validateInputs();
               /* Intent intent = new Intent(OTPVarificationActivity.this, ResetPasswordactivity.class);
                startActivity(intent);*/
                break;
            case R.id.btnCancel:
                finish();

        }
    }

    private void validateInputs() {
        try {
            if (mEdtCode.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtCode.setError(getString(R.string.enter_code));
                mEdtCode.requestFocus();
            } else {
                verifyOTP();
            }

        } catch (Exception e) {
            Log.d("TAG", "validation = " + e.getMessage());
        }
    }

    private void verifyOTP() {
        if (Utils.isNetworkAvailable(OTPVarificationActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(this, getString(R.string.otp_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            verifyOTPWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.otp_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void verifyOTPWS() {

        OTPVerifyRequestVo otpVerifyRequestVo = new OTPVerifyRequestVo();

        String verifyCode = mEdtCode.getText().toString().trim();
        otpVerifyRequestVo.setOtp(verifyCode);
        otpVerifyRequestVo.setEmail(storedEmail);

        //forgotVo.setEmail(mEdtEMail.getText().toString().trim());


        Log.d(TAG, "forgot" + otpVerifyRequestVo.toString());

        JSONObject forgotJson = null;

        try {
            forgotJson = new JSONObject(otpVerifyRequestVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }

        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_OTP_VERIFY)
                .addJSONObjectBody(forgotJson)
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
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        //Toast.makeText(mContext, "Success", Toast.LENGTH_SHORT).show();

                        Gson gson = new Gson();
                        VerifyOTPResponseVo verifyOTPResponseVo;
                        verifyOTPResponseVo = gson.fromJson(response.toString(), VerifyOTPResponseVo.class);

                        Log.d("forgotPassword", "Message: " + verifyOTPResponseVo.getMessage());
                        Log.d("forgotPassword", "Message: " + verifyOTPResponseVo.getStatusCode());


                        try {
                            if (verifyOTPResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                                Utils.showDialog(mContext, getString(R.string.otp_title), verifyOTPResponseVo.getMessage(), false, Constants.DLG_ACTION_VERIFY_OTP, false);
                            } else if (verifyOTPResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                Utils.showDialog(mContext, getString(R.string.otp_title), verifyOTPResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            } else if (verifyOTPResponseVo.getStatusCode() == 2) {
                                //Utils.showDialog(mContext, getString(R.string.otp_title), verifyOTPResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
                                Utils.showDialog(mContext, getString(R.string.otp_title), verifyOTPResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                        }


                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                       // Toast.makeText(mContext, "Error", Toast.LENGTH_SHORT).show();
                        Log.e("error", error.getErrorBody());
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        Utils.showDialog(mContext, getString(R.string.otp_title), error.getMessage(), false, Constants.DLG_NO_ACTION, true);

                    }
                });
    }
}