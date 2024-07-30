package com.pgro.view;

import static com.pgro.app.BaseActivity.isTab;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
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
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.database.DataBaseHelper;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.RegisterUpdateVo;
import com.pgro.requestVo.RegisterVo;
import com.pgro.responseVo.RegisterResponseVo;
import com.pgro.responseVo.RegisterUpdateResponseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

public class RegisterUpdateActivity extends BaseActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    private static final String TAG = RegisterUpdateActivity.class.getSimpleName();
    private Typeface face = null;
    private Typeface faceRegular = null;
    public EditText mEdtName, mEdtEMail, mEdtPhone, mEdtPassword, mEdtConfirmPassword, mEdtCountryCode;
    public Button mBtnRegister, mBtnCancel;
    private final int MY_PERMISSIONS_REQUEST_WRITE_STORAGE = 111;
    private Context mContext;
    private ProgressDialog mProgressDialog;
    public String deviceId;
    public CheckBox mCbEmail, mCbCall, mCbText;
    public CheckBox mCbPrivacyPolicy, mCbTermsandCondition;
    public ImageView mPasswordToggle, mConfirmPasswordToggle;
    public TextView mTetRegistration, mTxtCommuPref, mTxtCustome, mTxtConformText, mTxtEmailMe, mTxtCallMe, mTextMe, mTxtPrivacyPolicy, mTxtTermsAndCondition;
    /*public int isEmail = 0;
    public int isCall = 0;
    public int isText = 0;*/
    public boolean isCheckedPrivacyPolicy = false;
    public boolean isCheckedTerms = false;
    private boolean isPasswordVisible = false;
    private boolean isComfirmPasswordVisible = false;
    private FirebaseAnalytics mFirebaseAnalytics;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_update);
        mContext = RegisterUpdateActivity.this;

        /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkPermission();
        }*/

        deviceId = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
        Log.e("DEVICEID", "deviceID: " + deviceId);

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");

        initView();
    }

    private void initView() {
        mEdtName = findViewById(R.id.edtName);
        mEdtEMail = findViewById(R.id.edtEmail);
        mEdtPhone = findViewById(R.id.edtPhoneNo);
        mEdtPassword = findViewById(R.id.edtPassword);
        mEdtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        mBtnRegister = findViewById(R.id.btnRegister);
        mBtnCancel = findViewById(R.id.btnCancel);
        mCbEmail = findViewById(R.id.cbEmail);
        mCbCall = findViewById(R.id.cbCall);
        mCbText = findViewById(R.id.cbText);
        mCbPrivacyPolicy = findViewById(R.id.cbPrivacyPolicy);
        mCbTermsandCondition = findViewById(R.id.cbTermsandCondition);
        mTetRegistration = findViewById(R.id.tetRegistration);
        mTxtCommuPref = findViewById(R.id.txtCommuPref);
        mTxtCustome = findViewById(R.id.txtCustome);
        mTxtConformText = findViewById(R.id.txtConformText);
        mEdtCountryCode = findViewById(R.id.edtCountryCode);
        mTxtEmailMe = findViewById(R.id.txtEmailMe);
        mTxtCallMe = findViewById(R.id.txtCallMe);
        mTextMe = findViewById(R.id.textMe);
        mTxtPrivacyPolicy = findViewById(R.id.txtPrivacyPolicy);
        mTxtTermsAndCondition = findViewById(R.id.txtTermsAndCondition);
        mPasswordToggle = findViewById(R.id.passwordToggle);
        mConfirmPasswordToggle = findViewById(R.id.confirmPasswordToggle);

        mTetRegistration.setTypeface(face);
        mEdtName.setTypeface(face);
        mEdtEMail.setTypeface(face);
        mEdtPhone.setTypeface(face);
        mEdtPassword.setTypeface(face);
        mEdtConfirmPassword.setTypeface(face);
        mTxtCommuPref.setTypeface(face);
        mTxtCustome.setTypeface(face);
        mTxtEmailMe.setTypeface(face);
        mEdtCountryCode.setTypeface(face);
        mTextMe.setTypeface(face);
        mTxtCallMe.setTypeface(face);
        mTxtPrivacyPolicy.setTypeface(face);
        mTxtTermsAndCondition.setTypeface(face);
        mCbText.setTypeface(face);
        mCbCall.setTypeface(face);
        mCbPrivacyPolicy.setTypeface(faceRegular);
        mCbTermsandCondition.setTypeface(faceRegular);
        mTxtConformText.setTypeface(face);
        mBtnRegister.setTypeface(face);
        mBtnCancel.setTypeface(face);

        mEdtCountryCode.setEnabled(false);
        mEdtCountryCode.setFocusable(false);

        mBtnCancel.setOnClickListener(this);
        mBtnRegister.setOnClickListener(this);
        mTxtPrivacyPolicy.setOnClickListener(this);
        mTxtTermsAndCondition.setOnClickListener(this);

        mCbPrivacyPolicy.setOnCheckedChangeListener(this);
        mCbTermsandCondition.setOnCheckedChangeListener(this);

        mPasswordToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordVisible) {
                    // Hide Password
                    mEdtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    mPasswordToggle.setImageResource(R.drawable.ic_show);
                } else {
                    // Show Password
                    mEdtPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    mPasswordToggle.setImageResource(R.drawable.ic_hide_psw);
                }
                // Move the cursor to the end of the text
                mEdtPassword.setSelection(mEdtPassword.length());
                isPasswordVisible = !isPasswordVisible;
            }
        });

        mConfirmPasswordToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isComfirmPasswordVisible) {
                    // Hide Password
                    mEdtConfirmPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    mConfirmPasswordToggle.setImageResource(R.drawable.ic_show);
                } else {
                    // Show Password
                    mEdtConfirmPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    mConfirmPasswordToggle.setImageResource(R.drawable.ic_hide_psw);
                }
                // Move the cursor to the end of the text
                mEdtConfirmPassword.setSelection(mEdtConfirmPassword.length());
                isComfirmPasswordVisible = !isComfirmPasswordVisible;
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
                DataBaseHelper.manageDBVersion(RegisterUpdateActivity.this);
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
                        DataBaseHelper.manageDBVersion(RegisterUpdateActivity.this);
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

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnCancel:
                finish();
                break;


            case R.id.btnRegister:
                validateInputs();
                break;

            case R.id.txtPrivacyPolicy:
                Intent privacyntent = new Intent(RegisterUpdateActivity.this, PrivacyPolicyActivity.class);
                startActivity(privacyntent);
                break;

            case R.id.txtTermsAndCondition:
                Intent teramCond = new Intent(RegisterUpdateActivity.this, TermsAndConditionActivity.class);
                startActivity(teramCond);
                break;
        }
    }

    private void validateInputs() {
        try {
            if (mEdtName.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtName.setError(getString(R.string.enter_name));
                mEdtName.requestFocus();
            } else if (mEdtEMail.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtEMail.setError(getString(R.string.enter_email));
                mEdtEMail.requestFocus();
            } else if (!Utils.isValidEmail(mEdtEMail.getText().toString().trim())) {
                mEdtEMail.setError(getString(R.string.enter_valid_email));
                mEdtEMail.requestFocus();
            } /*else if (mEdtEMail.getText().toString().trim() != null && mEdtEMail.getText().toString().trim().length() > 0) {
                if (!Utils.isValidEmail(mEdtEMail.getText().toString().trim())) {
                    mEdtEMail.setError(getString(R.string.enter_valid_email));
                    mEdtEMail.requestFocus();
                } else {
                    //RegisterUser();
                }
            }*/ else if (mEdtPhone.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtPhone.setError(getString(R.string.enter_phone));
                mEdtPhone.requestFocus();
            } else if (mEdtPhone.getText().toString().trim().length() < 10) {
                mEdtPhone.setError(getString(R.string.phone_length));
                mEdtPhone.requestFocus();
            } else if (mEdtPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtPassword.setError(getString(R.string.enter_password));
                mEdtPassword.requestFocus();
            } else if (mEdtPassword.getText().toString().trim().length() < 6) {
                mEdtPassword.setError(getString(R.string.password_length));
                mEdtPassword.requestFocus();
            } else if (mEdtConfirmPassword.getText().toString().trim().equalsIgnoreCase("")) {
                mEdtConfirmPassword.setError(getString(R.string.enter_confirm_password));
                mEdtConfirmPassword.requestFocus();
            } else if (!mEdtPassword.getText().toString().trim().equals(mEdtConfirmPassword.getText().toString().trim())) {
                mEdtConfirmPassword.setError(getString(R.string.enter_password_match));
                mEdtConfirmPassword.requestFocus();
            } else if (!mCbEmail.isChecked() && !mCbCall.isChecked() && !mCbText.isChecked()) {
                Toast.makeText(mContext, "Please select atleast one communication prefrences", Toast.LENGTH_SHORT).show();
            } else if (!mCbPrivacyPolicy.isChecked()) {
                Toast.makeText(mContext, "Please accept the Privacy Policy", Toast.LENGTH_SHORT).show();
            } else if (!mCbTermsandCondition.isChecked()) {
                Toast.makeText(mContext, "Please accept the Terms and Conditions", Toast.LENGTH_SHORT).show();
            }/*else if (!isCheckedPrivacyPolicy) {
                Toast.makeText(mContext, "Please accept the Privacy Policy", Toast.LENGTH_SHORT).show();
            } else if (!isCheckedTerms) {
                Toast.makeText(mContext, "Please accept the Terms and Conditions", Toast.LENGTH_SHORT).show();
            }*/ else {
                registerUser();
            }

            /*mCbPrivacyPolicy.setOnCheckedChangeListener(this);
            mCbTermsandCondition.setOnCheckedChangeListener(this);*/
        } catch (Exception e) {
            Log.d(TAG, "validation = " + e.getMessage());
        }
    }

    private void registerUser() {
        if (Utils.isNetworkAvailable(RegisterUpdateActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(this, getString(R.string.register_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            registrationWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.register_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void registrationWS() {

        RegisterUpdateVo registerVo = new RegisterUpdateVo();

        registerVo.setName(mEdtName.getText().toString().trim());
        registerVo.setEmail(mEdtEMail.getText().toString().trim());
        registerVo.setPhone(mEdtPhone.getText().toString().trim());
        registerVo.setPassword(mEdtPassword.getText().toString().trim());
        registerVo.setPassword_confirmation(mEdtConfirmPassword.getText().toString().trim());
        registerVo.setPlatformType(1);

        // !mCbEmail.isChecked() && !mCbCall.isChecked() && !mCbText.isChecked()
        if (mCbEmail.isChecked()) {
            registerVo.setEmail_me(1);
        } else {
            registerVo.setEmail_me(0);
        }

        if (mCbCall.isChecked()) {
            registerVo.setCall_me(1);
        } else {
            registerVo.setCall_me(0);
        }

        if (mCbText.isChecked()) {
            registerVo.setText_me(1);
        } else {
            registerVo.setText_me(0);
        }
        registerVo.setBusiness_name("test");


        final String userPhoneNo = mEdtPhone.getText().toString().trim();

        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String instanceId = prefs.getString(Constants.KEY_INSTANCE_ID, deviceId);
        registerVo.setDeviceId(instanceId);

        if (isTab) {
            registerVo.setDevice_type(Constants.IS_TABLET);
        } else {
            registerVo.setDevice_type(Constants.IS_PHONE);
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
                            mProgressDialog.dismiss();
                        }

                        /*Gson gson = new Gson();
                        RegisterResponseVo registerResponseVo;
                        registerResponseVo = gson.fromJson(response.toString(), RegisterResponseVo.class);*/

                        Gson gson = new Gson();
                        RegisterUpdateResponseVo registerResponseVo;
                        registerResponseVo = gson.fromJson(response.toString(), RegisterUpdateResponseVo.class);

                        try {
                            if (registerResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS || registerResponseVo.getStatusCode() == ApiConstants.RESPONSE_ALREADY_REGISTERED) {

                                Utils.writeIntToSharedPref(RegisterUpdateActivity.this, Constants.KEY_USER_ID, registerResponseVo.getUser().getId());

                                Utils.writeIntToSharedPref(RegisterUpdateActivity.this, Constants.KEY_USER_EMAILME, registerResponseVo.getUser().getEmail_me());
                                Utils.writeIntToSharedPref(RegisterUpdateActivity.this, Constants.KEY_USER_CALLME, registerResponseVo.getUser().getCall_me());
                                Utils.writeIntToSharedPref(RegisterUpdateActivity.this, Constants.KEY_USER_TEXTME, registerResponseVo.getUser().getText_me());

                                Utils.writeStringToSharedPref(RegisterUpdateActivity.this, Constants.KEY_AUTH_TOKEN, registerResponseVo.getAuthToken());
                                Utils.writeStringToSharedPref(RegisterUpdateActivity.this, Constants.KEY_USER_NAME, registerResponseVo.getUser().getName());
                                Utils.writeStringToSharedPref(RegisterUpdateActivity.this, Constants.KEY_USER_EMAIL, registerResponseVo.getUser().getEmail());
                                Utils.writeStringToSharedPref(RegisterUpdateActivity.this, Constants.KEY_PHONE_NO, registerResponseVo.getUser().getPhone());
                                Utils.writeBoolToSharedPref(RegisterUpdateActivity.this, Constants.KEY_IS_REGISTERD, true);

                                Toast.makeText(mContext, registerResponseVo.getMessage(), Toast.LENGTH_SHORT).show();
                                final Intent intent = new Intent(mContext, MainActivity.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(intent);
                                finish();
                                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                //Utils.showDialog(mContext, getString(R.string.register_title), registerResponseVo.getMessage(), false, Constants.DLG_ACTION_REGISTRATION_SUCCESS, false);
                            } else if (registerResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                if (registerResponseVo.getUserId() > 0) {
                                    Utils.showDialog(mContext, getString(R.string.register_title), registerResponseVo.getMessage(), false, Constants.DLG_ALREADY_REGISTRATION, true);
                                    //Utils.showDialog(mContext, getString(R.string.register_title), registerResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                                } else {
                                    Utils.showDialog(mContext, getString(R.string.register_title), registerResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                                }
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

    @Override
    public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
        if (isChecked) {
            switch (compoundButton.getId()) {
                case R.id.cbPrivacyPolicy:
                    isCheckedPrivacyPolicy = isChecked;
                    break;
                case R.id.cbTermsandCondition:
                    isCheckedTerms = isChecked;
                    break;

            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_REGISTER_SCREEN);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }
}