package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.LoginRequestVo;
import com.pgro.requestVo.OTPVerifyRequestVo;
import com.pgro.requestVo.ResetPasswordRequestVo;
import com.pgro.responseVo.ResetPassResponseVo;
import com.pgro.responseVo.VerifyOTPResponseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

public class ResetPasswordactivity extends AppCompatActivity implements View.OnClickListener {
    private static final String TAG = ResetPasswordactivity.class.getSimpleName();

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private ProgressDialog mProgressDialog;
    private Context mContext;

    private EditText mEdtNewPassword, mEdtNewConfirmPassword;
    public Button mBtnCodeSubmit, mBtnCancel;
    public TextView mTxtResetPassword;
    String storedEmail;
    private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_passwordactivity);
        mContext = ResetPasswordactivity.this;

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getAssets(), "font/Montserrat-Bold.ttf");

        initView();
    }

    private void initView() {
        storedEmail = Utils.readStringFromSharedPref(ResetPasswordactivity.this, "EMAIL", "");
        mEdtNewPassword = findViewById(R.id.edtNewPassword);
        mEdtNewConfirmPassword = findViewById(R.id.edtNewConfirmPassword);
        mBtnCodeSubmit = findViewById(R.id.btnCodeSubmit);
        mBtnCancel = findViewById(R.id.btnCancel);
        mTxtResetPassword = findViewById(R.id.txtResetPassword);

        mTxtResetPassword.setTypeface(face);
        mEdtNewPassword.setTypeface(face);
        mEdtNewConfirmPassword.setTypeface(face);
        mBtnCodeSubmit.setTypeface(face);
        mBtnCancel.setTypeface(face);

        mBtnCancel.setOnClickListener(this);
        mBtnCodeSubmit.setOnClickListener(this);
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
                break;

        }
    }

    private void validateInputs() {
        try {
            if (mEdtNewPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtNewPassword.setError(getString(R.string.enter_new_psw));
                mEdtNewPassword.requestFocus();
            } else if (mEdtNewPassword.getText().toString().trim().length() < 6) {
                mEdtNewPassword.setError(getString(R.string.password_length));
                mEdtNewPassword.requestFocus();
            } else if (mEdtNewConfirmPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtNewPassword.setError(getString(R.string.enter_new_cnf_psw));
                mEdtNewPassword.requestFocus();
            } else if (mEdtNewConfirmPassword.getText().toString().trim().length() < 6) {
                mEdtNewConfirmPassword.setError(getString(R.string.password_length));
                mEdtNewConfirmPassword.requestFocus();
            } else if (!mEdtNewPassword.getText().toString().trim().equals(mEdtNewConfirmPassword.getText().toString().trim())) {
                mEdtNewConfirmPassword.setError(getString(R.string.enter_password_match));
                mEdtNewConfirmPassword.requestFocus();
            } else {
                resetPassword();
            }

        } catch (Exception e) {
            Log.d("TAG", "validation = " + e.getMessage());
        }
    }

    private void resetPassword() {
        if (Utils.isNetworkAvailable(ResetPasswordactivity.this)) {

            mProgressDialog = Utils.showProgressDialog(this, getString(R.string.forgot_reset_psw), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            resetPasswordWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.forgot_psw_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void resetPasswordWS() {

        ResetPasswordRequestVo reset = new ResetPasswordRequestVo();
        String email = Utils.readStringFromSharedPref(ResetPasswordactivity.this, Constants.KEY_USER_EMAIL, "");

        reset.setPassword(mEdtNewPassword.getText().toString().trim());
        reset.setEmail(storedEmail);

        Log.d(TAG, "reset" + reset.toString());

        JSONObject resetJson = null;

        try {
            resetJson = new JSONObject(reset.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }

        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_RESET_PASSWORD)
                .addJSONObjectBody(resetJson)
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
                        ResetPassResponseVo resetPassResponseVo;
                        resetPassResponseVo = gson.fromJson(response.toString(), ResetPassResponseVo.class);

                        Log.d("forgotPassword", "Message: " + resetPassResponseVo.getMessage());
                        Log.d("forgotPassword", "Message: " + resetPassResponseVo.getStatusCode());


                        try {
                            if (resetPassResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                                Utils.showDialog(mContext, getString(R.string.forgot_psw_title), resetPassResponseVo.getMessage(), false, Constants.DLG_ACTION_RESET_PASS, false);
                            } else if (resetPassResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                Utils.showDialog(mContext, getString(R.string.forgot_psw_title), resetPassResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                        }


                    }

                    @Override
                    public void onError(ANError error) {
                        Toast.makeText(mContext, "Error", Toast.LENGTH_SHORT).show();
                        Log.e("error", error.getErrorBody());
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        Utils.showDialog(mContext, getString(R.string.forgot_psw_title), error.getMessage(), false, Constants.DLG_NO_ACTION, true);
                    }
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_RESET_PASSWORD_SCREEN);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }
}