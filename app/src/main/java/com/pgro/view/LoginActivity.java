package com.pgro.view;

import static com.pgro.app.BaseActivity.isTab;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.Settings;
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
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.LoginRequestVo;
import com.pgro.responseVo.LoginResponse;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends BaseActivity implements View.OnClickListener {
    private static final String TAG = LoginActivity.class.getSimpleName();
    private Typeface face = null;
    private Typeface faceRegular = null;
    public TextView textForgotPassword;
    public TextView mTxtLogin;
    public EditText mEdtEMail, mEdtPassword;
    public Button mBtnLogin, mBtnCancel;
    private Context mContext;
    private ProgressDialog mProgressDialog;
    public String deviceId;
    private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        mContext = LoginActivity.this;

        deviceId = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");

        initView();


    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    private void initView() {
        textForgotPassword = findViewById(R.id.txtForgotPsw);
        mEdtEMail = findViewById(R.id.edtEmail);
        mEdtPassword = findViewById(R.id.edtPassword);
        mBtnLogin = findViewById(R.id.btnLogin);
        mBtnCancel = findViewById(R.id.btnCancel);
        mTxtLogin = findViewById(R.id.txtLogin);

        mBtnLogin.setTypeface(face);
        mBtnCancel.setTypeface(face);
        mTxtLogin.setTypeface(face);
        mEdtEMail.setTypeface(face);
        mEdtPassword.setTypeface(face);
        textForgotPassword.setTypeface(face);

        textForgotPassword.setOnClickListener(this);
        mBtnLogin.setOnClickListener(this);
        mBtnCancel.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.txtForgotPsw:
                Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
                startActivity(intent);
                break;

            case R.id.btnLogin:
                validateInputs();
                break;
            case R.id.btnCancel:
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
            } else if (mEdtPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtPassword.setError(getString(R.string.enter_password));
                mEdtPassword.requestFocus();
            } else if (mEdtPassword.getText().toString().trim().length() < 6) {
                mEdtPassword.setError(getString(R.string.password_length));
                mEdtPassword.requestFocus();
            } else {
               /* mProgressDialog = Utils.showProgressDialog(this, getString(R.string.login_title), getString(R.string.submitting));
                mProgressDialog.setCancelable(false);
                getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                mProgressDialog.show();*/
                loginUser();
            }

            /*if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
                return false;
            }*/

        } catch (Exception e) {
            Log.d(TAG, "validation = " + e.getMessage());
        }
    }

    private void loginUser() {
        if (Utils.isNetworkAvailable(LoginActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(this, getString(R.string.login_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            loginUserWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.login_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void loginUserWS() {

        LoginRequestVo loginVo = new LoginRequestVo();
        final String storedEmail = mEdtEMail.getText().toString().trim();

        loginVo.setEmail(mEdtEMail.getText().toString().trim());
        loginVo.setPassword(mEdtPassword.getText().toString().trim());

        //registerVo.setBusinessname(mEtBusiness.getText().toString().trim());
        // registerVo.setDeviceId(deviceId);

        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String instanceId = prefs.getString(Constants.KEY_INSTANCE_ID, deviceId);
        loginVo.setDeviceId(instanceId);

        if (isTab) {
            loginVo.setDevice_type(Constants.IS_TABLET);
        } else {
            loginVo.setDevice_type(Constants.IS_PHONE);
        }

        Log.d(TAG, "loginVo" + loginVo.toString());

        JSONObject loginJson = null;


        try {
            loginJson = new JSONObject(loginVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }


        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_LOGIN)
                .addJSONObjectBody(loginJson)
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

                        Gson gson = new GsonBuilder().create();
                        LoginResponse loginResponse = gson.fromJson(response.toString(), LoginResponse.class);


                        try {
                            if (loginResponse.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {


                                Utils.writeIntToSharedPref(LoginActivity.this, Constants.KEY_USER_ID, loginResponse.getUser().getId());
                                Utils.writeStringToSharedPref(LoginActivity.this, Constants.KEY_AUTH_TOKEN, loginResponse.getAuthToken());
                                Utils.writeStringToSharedPref(LoginActivity.this, Constants.KEY_USER_NAME, loginResponse.getUser().getName());
                                Utils.writeStringToSharedPref(LoginActivity.this, Constants.KEY_USER_EMAIL, loginResponse.getUser().getEmail());
                                Utils.writeBoolToSharedPref(LoginActivity.this, Constants.KEY_IS_REGISTERD, true);
                                Utils.writeStringToSharedPref(LoginActivity.this, Constants.KEY_PHONE_NO, loginResponse.getUser().getPhone());

                                Utils.writeIntToSharedPref(LoginActivity.this, Constants.KEY_USER_EMAILME, loginResponse.getUser().getEmail_me());
                                Utils.writeIntToSharedPref(LoginActivity.this, Constants.KEY_USER_CALLME, loginResponse.getUser().getCall_me());
                                Utils.writeIntToSharedPref(LoginActivity.this, Constants.KEY_USER_TEXTME, loginResponse.getUser().getText_me());

                                Toast.makeText(mContext, loginResponse.getMessage(), Toast.LENGTH_SHORT).show();
                                final Intent intent = new Intent(mContext, MainActivity.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(intent);
                                finish();
                                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                //Utils.showDialog(mContext, getString(R.string.login_title), loginResponse.getMessage(), false, Constants.DLG_ACTION_LOGIN_SUCCESS, false);
                                //Utils.showDialog(mContext, getString(R.string.login_title), loginResponse.getMessage(), false, Constants.DLG_ACTION_LOGIN_SUCCESS, false);
                            } else if (loginResponse.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {

                                //Toast.makeText(mContext, "Error", Toast.LENGTH_SHORT).show();
                                Utils.showDialog(mContext, getString(R.string.login_title), loginResponse.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                            e.printStackTrace();
                        }

                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        Toast.makeText(mContext, "Error", Toast.LENGTH_SHORT).show();
                        //Log.e("error", error.getErrorBody());
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        Utils.showDialog(mContext, getString(R.string.login_title), error.getMessage(), false, Constants.DLG_NO_ACTION, true);

                    }
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_LOGIN_SCREEN);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }
}