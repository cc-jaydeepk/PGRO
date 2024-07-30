package com.pgro.view;

import static com.pgro.app.BaseActivity.isTab;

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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.ForgotPassRequestVo;
import com.pgro.requestVo.LoginRequestVo;
import com.pgro.responseVo.ForgotPassResponseVo;
import com.pgro.responseVo.LoginResponse;
import com.pgro.responseVo.RegisterUpdateResponseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

public class ForgotPasswordActivity extends AppCompatActivity implements View.OnClickListener {

    private static final String TAG = ForgotPasswordActivity.class.getSimpleName();

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private Button buttonSunmit, mBtnCancel;
    public EditText mEdtEMail;
    private ProgressDialog mProgressDialog;
    private Context mContext;
    private TextView mTxtReturnLogin, mTxtForgotpsw, mTxtPasscodeMessage;
    private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        mContext = ForgotPasswordActivity.this;

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getAssets(), "font/Montserrat-Bold.ttf");

        initView();
    }

    private void initView() {
        mTxtReturnLogin = findViewById(R.id.txtReturnLogin);
        buttonSunmit = findViewById(R.id.btnSubmit);
        mEdtEMail = findViewById(R.id.edtEmail);
        mBtnCancel = findViewById(R.id.btnCancel);
        mTxtForgotpsw = findViewById(R.id.txtForgotpsw);
        mTxtPasscodeMessage = findViewById(R.id.txtPasscodeMessage);

        mTxtForgotpsw.setTypeface(face);
        buttonSunmit.setTypeface(face);
        mBtnCancel.setTypeface(face);
        mTxtReturnLogin.setTypeface(face);
        mEdtEMail.setTypeface(face);
        mTxtPasscodeMessage.setTypeface(face);

        buttonSunmit.setOnClickListener(this);
        mEdtEMail.setOnClickListener(this);
        mBtnCancel.setOnClickListener(this);
        mTxtReturnLogin.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnSubmit:
                /*;*/
                validateInputs();
                break;
            case R.id.btnCancel:
                finish();
                break;
            case R.id.txtReturnLogin:
                // Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
                //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                // startActivity(intent);
                finish();
                break;

        }
    }

    private void validateInputs() {
        try {
            if (mEdtEMail.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtEMail.setError(getString(R.string.enter_email));
                mEdtEMail.requestFocus();
            } else if (!Utils.isValidEmail(mEdtEMail.getText().toString().trim())) {
                mEdtEMail.setError(getString(R.string.enter_valid_email));
                mEdtEMail.requestFocus();
            } else {
                forgotPassword();
            }

            /*if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
                return false;
            }*/

        } catch (Exception e) {
            Log.d("TAG", "validation = " + e.getMessage());
        }
    }

    private void forgotPassword() {
        if (Utils.isNetworkAvailable(ForgotPasswordActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(this, getString(R.string.forgot_psw_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            ForgotPasswordWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.forgot_psw_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void ForgotPasswordWS() {

        ForgotPassRequestVo forgotVo = new ForgotPassRequestVo();

        final String emailId = mEdtEMail.getText().toString().trim();

        //forgotVo.setEmail(mEdtEMail.getText().toString().trim());
        forgotVo.setEmail(emailId);
        Utils.writeStringToSharedPref(ForgotPasswordActivity.this, Constants.KEY_USER_EMAIL, emailId);

        Log.d(TAG, "forgot" + forgotVo.toString());

        JSONObject forgotJson = null;

        try {
            forgotJson = new JSONObject(forgotVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }

        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_FORGOT_PASSWORD)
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
                        // Toast.makeText(mContext, "Success", Toast.LENGTH_SHORT).show();

                        Gson gson = new Gson();
                        ForgotPassResponseVo forgotPassResponseVo;
                        forgotPassResponseVo = gson.fromJson(response.toString(), ForgotPassResponseVo.class);

                        Log.d("forgotPassword", "Message: " + forgotPassResponseVo.getMessage());
                        Log.d("forgotPassword", "Message: " + forgotPassResponseVo.getStatusCode());


                        try {
                            if (forgotPassResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                                Utils.writeStringToSharedPref(ForgotPasswordActivity.this, "EMAIL", emailId);
                                Utils.showDialog(mContext, getString(R.string.forgot_psw_title), forgotPassResponseVo.getMessage(), false, Constants.DLG_ACTION_FORGOT_PASSWORD, false);
                            } else if (forgotPassResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                String errormsg = forgotPassResponseVo.getMessage();
                                Log.e("DDDDDDD", "onResponse: " + errormsg);
                                Utils.showDialog(mContext, getString(R.string.forgot_psw_title), forgotPassResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            } else if (forgotPassResponseVo.getStatusCode() == 2) {
                                Utils.showDialog(mContext, getString(R.string.forgot_psw_title), forgotPassResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                        }


                    }

                    @Override
                    public void onError(ANError error) {
                        Toast.makeText(mContext, "Error", Toast.LENGTH_SHORT).show();
                       // Log.e("error", error.getErrorBody());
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
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_FORGOT_PASSWORD_SCREEN);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }
}