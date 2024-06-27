package com.pgro.view;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;

import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.AnalyticsListener;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.google.gson.Gson;
import com.pgro.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.database.DataBaseHelper;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.RegisterVo;
import com.pgro.responseVo.RegisterResponseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

public class RegistrationActivity extends BaseActivity implements View.OnClickListener {

    private static final String TAG = RegistrationActivity.class.getSimpleName();
    private Context mContext;
    private Button mBtnRegister, mBtnCancel;
    private EditText mEtName, mEtMail, mEtBusiness;
    private ProgressDialog mProgressDialog;
    private final int MY_PERMISSIONS_REQUEST_WRITE_STORAGE = 111;
    private Typeface face = null;
    public String deviceId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        mContext = RegistrationActivity.this;

        face = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Light.ttf");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkPermission();
        }


        deviceId = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
        Log.e("DEVICEID", "deviceID: " + deviceId);

        initView();
    }

    /**
     * This method initializes the UI components and related Listeners.
     */
    private void initView() {

        mBtnRegister = (Button) findViewById(R.id.ra_btnRegister);
        mBtnCancel = (Button) findViewById(R.id.ra_btnCancel);
        mEtName = (EditText) findViewById(R.id.ra_etName);
        mEtMail = (EditText) findViewById(R.id.ra_etEmail);
        mEtBusiness = (EditText) findViewById(R.id.ra_etBusiness);

        mEtName.setHintTextColor(getResources().getColor(R.color.grey_text));
        mEtMail.setHintTextColor(getResources().getColor(R.color.grey_text));
        mEtBusiness.setHintTextColor(getResources().getColor(R.color.grey_text));

        mBtnRegister.setTypeface(face);
        mBtnCancel.setTypeface(face);
        mEtName.setTypeface(face);
        mEtMail.setTypeface(face);
        mEtBusiness.setTypeface(face);

        mBtnCancel.setOnClickListener(this);
        mBtnRegister.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.ra_btnCancel:
                finish();
                break;

            case R.id.ra_btnRegister:
                validateInputs();
                break;
        }
    }

    private void validateInputs() {
        try {
            if (mEtName.getText().toString().trim().equalsIgnoreCase("")) {
                mEtName.setError(getString(R.string.enter_name));
                mEtName.requestFocus();
            } else if (mEtMail.getText().toString().trim().equalsIgnoreCase("")) {
                mEtMail.setError(getString(R.string.enter_email));
                mEtMail.requestFocus();
            } else if (mEtMail.getText().toString().trim() != null && mEtMail.getText().toString().trim().length() > 0) {
                if (!Utils.isValidEmail(mEtMail.getText().toString().trim())) {
                    mEtMail.setError(getString(R.string.enter_valid_email));
                    mEtMail.requestFocus();
                } else {
                    RegisterUser();
                }
            }

        } catch (Exception e) {
            Log.d(TAG, "validation = " + e.getMessage());
        }
    }

    private void RegisterUser() {
        if (Utils.isNetworkAvailable(RegistrationActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(this, getString(R.string.register_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            RegistrationWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.register_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }


    private void RegistrationWS() {

        RegisterVo registerVo = new RegisterVo();

        registerVo.setName(mEtName.getText().toString().trim());
        registerVo.setEmail(mEtMail.getText().toString().trim());
        registerVo.setBusinessname(mEtBusiness.getText().toString().trim());
        // registerVo.setDeviceId(deviceId);

       /* SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String instanceId = prefs.getString(Constants.KEY_INSTANCE_ID, "");
        registerVo.setDeviceId(instanceId);*/

        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String instanceId = prefs.getString(Constants.KEY_INSTANCE_ID, deviceId);
        registerVo.setDeviceId(instanceId);

        if (isTab) {
            registerVo.setDeviceType(Constants.IS_TABLET);
        } else {
            registerVo.setDeviceType(Constants.IS_PHONE);
        }

        Log.d(TAG, "registrationVo" + registerVo.toString());

        JSONObject registerJson = null;


        try {
            registerJson = new JSONObject(registerVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }


        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_REGISTER)
                .addJSONObjectBody(registerJson)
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
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }

                        Gson gson = new Gson();
                        RegisterResponseVo registerResponseVo;
                        registerResponseVo = gson.fromJson(response.toString(), RegisterResponseVo.class);

                        try {
                            if (registerResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS || registerResponseVo.getStatusCode() == ApiConstants.RESPONSE_ALREADY_REGISTERED) {

                                Utils.writeIntToSharedPref(RegistrationActivity.this, Constants.KEY_USER_ID, registerResponseVo.getUserId());
                                Utils.writeStringToSharedPref(RegistrationActivity.this, Constants.KEY_AUTH_TOKEN, registerResponseVo.getAuthToken());
                                Utils.writeBoolToSharedPref(RegistrationActivity.this, Constants.KEY_IS_REGISTERD, true);

                                Utils.showDialog(mContext, getString(R.string.register_title), registerResponseVo.getMessage(), false, Constants.DLG_ACTION_REGISTRATION_SUCCESS, false);
                            } else if (registerResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                if (null != mProgressDialog && mProgressDialog.isShowing()) {
                                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                                    mProgressDialog.dismiss();
                                }
                                Utils.showDialog(mContext, getString(R.string.register_title), registerResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            }
                        } catch (Exception e) {
                            Log.d(TAG, "response jsonEx = " + e.getMessage());
                        }


                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        Utils.showDialog(mContext, getString(R.string.register_title), getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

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


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void checkPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE)) {

                // Show an expanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.

                Toast.makeText(this, "This permission is required to store necessary data.", Toast.LENGTH_LONG).show();
                requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        MY_PERMISSIONS_REQUEST_WRITE_STORAGE);

            } else {

                // No explanation needed, we can request the permission.
                requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        MY_PERMISSIONS_REQUEST_WRITE_STORAGE);

                // MY_PERMISSIONS_REQUEST_WRITE_EXTERNAL_STORAGE is an
                // app-defined int constant. The callback method gets the
                // result of the request.
            }

        } else {
            try {
                DataBaseHelper.manageDBVersion(RegistrationActivity.this);
                DataBaseHelper dataBaseHelper = new DataBaseHelper(mContext);
                dataBaseHelper.createdatabase();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {


        switch (requestCode) {
            case MY_PERMISSIONS_REQUEST_WRITE_STORAGE: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // permission was granted, yay! Do the
                    // contacts-related task you need to do.

                    try {
                        DataBaseHelper.manageDBVersion(RegistrationActivity.this);
                        DataBaseHelper dataBaseHelper = new DataBaseHelper(mContext);
                        dataBaseHelper.createdatabase();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {

                    // permission denied, boo! Disable the
                    // functionality that depends on this permission.


                }
                return;
            }

            // other 'case' lines to check for other
            // permissions this app might request
        }
    }

}
