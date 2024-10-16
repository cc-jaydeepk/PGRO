package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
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
import com.pgro.fragment.ChangePasswordFragment;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.ChangePasswordReqVo;
import com.pgro.responseVo.ChangePasswordResVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

public class ChangePasswordActivity extends AppCompatActivity implements View.OnClickListener {

    private static final String TAG = ChangePasswordActivity.class.getSimpleName();
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    public EditText mEdtOldPassword, mEdtNewPassword, mEdtConfirmPassword;
    public TextView mTxtChangePsw;
    public Button mBtnSubmit, mBtnCancel;
    private ProgressDialog mProgressDialog;
    private ProgressDialog progressDialog;
    private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getAssets(), "font/Montserrat-Bold.ttf");

        initView();
    }

    private void initView() {
        mEdtOldPassword = findViewById(R.id.edtOldPassword);
        mEdtNewPassword = findViewById(R.id.edtNewPassword);
        mEdtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        mTxtChangePsw = findViewById(R.id.txtChangePsw);
        mBtnSubmit = findViewById(R.id.btnSubmit);
        mBtnCancel = findViewById(R.id.btnCancel);

        mEdtOldPassword.setTypeface(face);
        mEdtNewPassword.setTypeface(face);
        mEdtConfirmPassword.setTypeface(face);
        mBtnCancel.setTypeface(face);

        mBtnSubmit.setOnClickListener(this);
        mBtnCancel.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnSubmit:
                validateInputs();
               /* Intent intent = new Intent(OTPVarificationActivity.this, ResetPasswordactivity.class);
                startActivity(intent);*/
                break;

            case R.id.btnCancel:
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                finish();

                break;
        }
    }

    private void validateInputs() {
        try {
            if (mEdtOldPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtOldPassword.setError(getString(R.string.enter_old_psw));
                mEdtOldPassword.requestFocus();
            } else if (mEdtOldPassword.getText().toString().trim().length() < 6) {
                mEdtOldPassword.setError(getString(R.string.password_length));
                mEdtOldPassword.requestFocus();
            } else if (mEdtNewPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtNewPassword.setError(getString(R.string.enter_new_psw));
                mEdtNewPassword.requestFocus();
            } else if (mEdtNewPassword.getText().toString().trim().length() < 6) {
                mEdtNewPassword.setError(getString(R.string.password_length));
                mEdtNewPassword.requestFocus();
            } else if (mEdtConfirmPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtConfirmPassword.setError(getString(R.string.enter_new_cnf_psw));
                mEdtConfirmPassword.requestFocus();
            } else if (mEdtConfirmPassword.getText().toString().trim().length() < 6) {
                mEdtConfirmPassword.setError(getString(R.string.password_length));
                mEdtConfirmPassword.requestFocus();
            } else if (!mEdtNewPassword.getText().toString().trim().equals(mEdtConfirmPassword.getText().toString().trim())) {
                mEdtConfirmPassword.setError(getString(R.string.enter_password_match));
                mEdtConfirmPassword.requestFocus();
            } else {
                changePassword();
            }

        } catch (Exception e) {
            Log.d("TAG", "validation = " + e.getMessage());
        }
    }

    private void changePassword() {
        if (Utils.isNetworkAvailable(ChangePasswordActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(ChangePasswordActivity.this, getString(R.string.change_psw), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            //showProgressDialog(getString(R.string.change_psw), getString(R.string.submitting));

            changePasswordWS();

        } else {
            Utils.showDialog(ChangePasswordActivity.this, getString(R.string.change_psw), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void changePasswordWS() {

        ChangePasswordReqVo changePsw = new ChangePasswordReqVo();
        //String email = Utils.readStringFromSharedPref(ResetPasswordactivity.this, Constants.KEY_USER_EMAIL, "");

        String storedAuthToken = Utils.readStringFromSharedPref(ChangePasswordActivity.this, Constants.KEY_AUTH_TOKEN, "");
        changePsw.setOld_password(mEdtOldPassword.getText().toString().trim());
        changePsw.setPassword(mEdtNewPassword.getText().toString().trim());
        changePsw.setPassword_confirmation(mEdtConfirmPassword.getText().toString().trim());

        Log.d(TAG, "reset" + changePsw.toString());

        JSONObject resetJson = null;

        try {
            resetJson = new JSONObject(changePsw.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }

        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_CHANGE_PASSWORD)
                .addJSONObjectBody(resetJson)
                .addHeaders(ApiConstants.KEY_AUH_TOKEN, storedAuthToken)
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

                        /*if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }*/
                        //Toast.makeText(mContext, "Success", Toast.LENGTH_SHORT).show();

                        Gson gson = new Gson();
                        ChangePasswordResVo changePasswordResVo;
                        changePasswordResVo = gson.fromJson(response.toString(), ChangePasswordResVo.class);

                        Log.d("forgotPassword", "Message: " + changePasswordResVo.getMessage());
                        Log.d("forgotPassword", "Message: " + changePasswordResVo.getStatusCode());


                        try {
                            if (changePasswordResVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {
                                Utils.clearAllPreferences(ChangePasswordActivity.this);
                                //showProgressDialog(getString(R.string.change_psw), changePasswordResVo.getMessage());
                                Utils.showDialog(ChangePasswordActivity.this, getString(R.string.change_psw), changePasswordResVo.getMessage(), false, Constants.DLG_ACTION_CHANGE_PASSWORD, false);
                            } else if (changePasswordResVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                //showProgressDialog(getString(R.string.change_psw), changePasswordResVo.getMessage());
                                Utils.showDialog(ChangePasswordActivity.this, getString(R.string.change_psw), changePasswordResVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            }
                            else if (changePasswordResVo.getStatusCode() == 2) {
                                Utils.showDialog(ChangePasswordActivity.this, getString(R.string.change_psw), changePasswordResVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                        }


                    }

                    @Override
                    public void onError(ANError error) {
                        Toast.makeText(ChangePasswordActivity.this, "Error", Toast.LENGTH_SHORT).show();
                        Log.e("error", error.getErrorBody());
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }
                        //showProgressDialog(getString(R.string.change_psw), error.getMessage());
                        Utils.showDialog(ChangePasswordActivity.this, getString(R.string.change_psw), error.getMessage(), false, Constants.DLG_NO_ACTION, true);
                    }
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_CHANGE_PASSWORD_SCREEN);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }
}