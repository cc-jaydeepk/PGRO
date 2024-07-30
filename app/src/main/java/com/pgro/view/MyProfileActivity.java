package com.pgro.view;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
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
import com.jeremyfeinstein.slidingmenu.lib.SlidingMenu;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.UpdateProfileRequestVo;
import com.pgro.responseVo.DeleteUserResponseVo;
import com.pgro.responseVo.UpdateProfileResponseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MyProfileActivity extends AppCompatActivity implements View.OnClickListener {

    private static final String TAG = MyProfileActivity.class.getSimpleName();

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private ProgressDialog mProgressDialog;
    private SlidingMenu slidingmenu;
    private boolean isSecondaryMenuOpen = false;
    private FirebaseAnalytics mFirebaseAnalytics;

    private ImageView ivDrawer, ivSettings, ivSearch, mIvHelp;
    public TextView mTxtMyAccount, mTxtCommuPref, mTxtCustome, mTxtEmailMe, mTxtCallMe, mTextMe;
    public Button mBtnUpdateDetails, mBtnCancel, mBtnSave, mBtnChangePassword;
    public TextView mTxtChangePassword, mTxtAccountDelete;
    public EditText mEdtName, mEdtEmail, mEdtPhone, mEdtCountryCode;
    public CheckBox mCbUpdateEmail, mCbUpdateCall, mCbUpdateText;
    public ImageView ivBack;


    public boolean isTrueEmail = false;
    public boolean isTrueCall = false;
    public boolean isTrueText = false;

    String countryCode;
    String mainNumber;

    private Context mContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);
        mContext = MyProfileActivity.this;

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getAssets(), "font/Montserrat-Bold.ttf");

        initView();
    }

    private void initView() {

        ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        mTxtMyAccount = findViewById(R.id.txtMyAccount);
        mBtnUpdateDetails = findViewById(R.id.btnUpdateDetails);
        mBtnCancel = findViewById(R.id.btnCancel);
        mEdtName = findViewById(R.id.edtName);
        mEdtEmail = findViewById(R.id.edtEmail);
        mEdtPhone = findViewById(R.id.edtPhone);
        mTxtCommuPref = findViewById(R.id.txtCommuPref);
        mTxtCustome = findViewById(R.id.txtCustome);
        mTxtEmailMe = findViewById(R.id.txtEmailMe);
        mTxtCallMe = findViewById(R.id.txtCallMe);
        mTextMe = findViewById(R.id.textMe);
        mBtnSave = findViewById(R.id.btnSave);
        mTxtChangePassword = findViewById(R.id.txtChangePassword);
        mTxtAccountDelete = findViewById(R.id.txtAccountDelete);
        mCbUpdateEmail = findViewById(R.id.cbUpdateEmail);
        mCbUpdateCall = findViewById(R.id.cbUpdateCall);
        mCbUpdateText = findViewById(R.id.cbUpdateText);
        mEdtCountryCode = findViewById(R.id.edtCountryCode);

        mTxtMyAccount.setTypeface(face);
        mBtnUpdateDetails.setTypeface(face);
        mBtnCancel.setTypeface(face);
        mEdtName.setTypeface(face);
        mEdtEmail.setTypeface(face);
        mEdtPhone.setTypeface(face);
        mEdtCountryCode.setTypeface(face);
        mTxtCommuPref.setTypeface(face);
        mTxtCustome.setTypeface(face);
        mTxtEmailMe.setTypeface(face);
        mTxtCallMe.setTypeface(face);
        mTextMe.setTypeface(face);
        mBtnSave.setTypeface(face);
        // mBtnChangePassword.setTypeface(face);
        mTxtChangePassword.setTypeface(faceBold);
        mTxtAccountDelete.setTypeface(faceBold);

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

        mEdtCountryCode.setEnabled(false);
        mEdtCountryCode.setClickable(false);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        String storedName = Utils.readStringFromSharedPref(MyProfileActivity.this, Constants.KEY_USER_NAME, "");
        String storedEmail = Utils.readStringFromSharedPref(MyProfileActivity.this, Constants.KEY_USER_EMAIL, "");
        String storedPhone = Utils.readStringFromSharedPref(MyProfileActivity.this, Constants.KEY_PHONE_NO, "");
        int emailMe = Utils.readIntFromSharedPref(MyProfileActivity.this, Constants.KEY_USER_EMAILME, 0);
        int calleMe = Utils.readIntFromSharedPref(MyProfileActivity.this, Constants.KEY_USER_CALLME, 0);
        int textMe = Utils.readIntFromSharedPref(MyProfileActivity.this, Constants.KEY_USER_TEXTME, 0);


        String phoneNumber = storedPhone;
        String[] splitResult = splitCountryCode(phoneNumber);


        if (splitResult != null) {
            countryCode = splitResult[0];
            mainNumber = splitResult[1];
        }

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

        mBtnCancel.setOnClickListener(this);
        mBtnUpdateDetails.setOnClickListener(this);
        mBtnSave.setOnClickListener(this);
        mTxtChangePassword.setOnClickListener(this);

        mTxtAccountDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDeleteAccountDialog();
            }
        });


    }

    private String[] splitCountryCode(String phoneNumber) {
        // Check if the phone number starts with a '+' followed by digits
        if (phoneNumber.startsWith("+")) {
            Pattern pattern = Pattern.compile("^\\+(\\d{1,2})(\\d+)$");
            Matcher matcher = pattern.matcher(phoneNumber);
            if (matcher.matches()) {
                String countryCode = matcher.group(1);
                String mainNumber = matcher.group(2);
                return new String[]{countryCode, mainNumber};
            }
        }
        return null;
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
                if (isEditTextEmpty(mEdtName)) {
                    mEdtName.setError(getString(R.string.enter_name));
                    mEdtName.requestFocus();
                } else if (isEditTextEmpty(mEdtEmail)) {
                    mEdtEmail.setError(getString(R.string.enter_email));
                    mEdtEmail.requestFocus();
                } else if (!Utils.isValidEmail(mEdtEmail.getText().toString().trim())) {
                    mEdtEmail.setError(getString(R.string.enter_valid_email));
                    mEdtEmail.requestFocus();
                } else if (isEditTextEmpty(mEdtPhone)) {
                    mEdtPhone.setError(getString(R.string.enter_phone));
                    mEdtPhone.requestFocus();
                } else if (mEdtPhone.length() < 10 || mEdtPhone.length() > 10) {
                    mEdtPhone.setError(getString(R.string.password_max_length));
                    mEdtPhone.requestFocus();
                } else if (!mCbUpdateEmail.isChecked() && !mCbUpdateCall.isChecked() && !mCbUpdateText.isChecked()) {
                    Toast.makeText(mContext, "Please select atleast one communication prefrences", Toast.LENGTH_SHORT).show();
                } else {
                    updateUserProfile();
                }
                break;

            case R.id.txtChangePassword:
                final Intent intent = new Intent(mContext, ChangePasswordActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                //finish();
                break;

            case R.id.txtAccountDelete:
                showDeleteAccountDialog();

            case R.id.btnCancel:
                finish();
                break;
        }
    }


    private boolean isEditTextEmpty(EditText editText) {
        // Check if the EditText is empty or null
        String text = editText.getText().toString().trim();
        return TextUtils.isEmpty(text);
    }

    private void updateUserProfile() {
        if (Utils.isNetworkAvailable(MyProfileActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(mContext, getString(R.string.update_profile_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            updateUserProfileWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.update_profile_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void updateUserProfileWS() {

        UpdateProfileRequestVo updateProfileVo = new UpdateProfileRequestVo();

        String authToken = Utils.readStringFromSharedPref(MyProfileActivity.this, Constants.KEY_AUTH_TOKEN, "");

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
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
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
                                String updatePhone = updateProfileResponseVo.getUser().getPhone();

                                mEdtName.setText(Editable.Factory.getInstance().newEditable(updadeName));
                                mEdtEmail.setText(Editable.Factory.getInstance().newEditable(updadeEmail));
                                mEdtPhone.setText(Editable.Factory.getInstance().newEditable(updatePhone));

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

                                Utils.writeIntToSharedPref(MyProfileActivity.this, Constants.KEY_USER_EMAILME, updateProfileResponseVo.getUser().getEmail_me());
                                Utils.writeIntToSharedPref(MyProfileActivity.this, Constants.KEY_USER_CALLME, updateProfileResponseVo.getUser().getCall_me());
                                Utils.writeIntToSharedPref(MyProfileActivity.this, Constants.KEY_USER_TEXTME, updateProfileResponseVo.getUser().getText_me());

                                Utils.writeStringToSharedPref(MyProfileActivity.this, Constants.KEY_USER_NAME, updateProfileResponseVo.getUser().getName());
                                Utils.writeStringToSharedPref(MyProfileActivity.this, Constants.KEY_USER_EMAIL, updateProfileResponseVo.getUser().getEmail());
                                Utils.writeStringToSharedPref(MyProfileActivity.this, Constants.KEY_PHONE_NO, updateProfileResponseVo.getUser().getPhone());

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
                                mBtnSave.setVisibility(View.GONE);


                                Utils.showDialog(mContext, getString(R.string.update_profile_title), updateProfileResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, false);
                            } else if (updateProfileResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                Utils.showDialog(mContext, getString(R.string.update_profile_title), updateProfileResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            } else if (updateProfileResponseVo.getStatusCode() == 2) {
                                Utils.showDialog(mContext, getString(R.string.update_profile_title), updateProfileResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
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
                        Utils.showDialog(mContext, getString(R.string.update_profile_title), getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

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

    private void showDeleteAccountDialog() {
        // Inflate the custom layout/view
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.progress_dialog, null);
        TextView titleMessage = dialogView.findViewById(R.id.tvMessage);
        titleMessage.setText("Are you sure you want to delete account?");

        // Build the dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView)
                .setCancelable(false)
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        mProgressDialog = Utils.showProgressDialog(mContext, getString(R.string.app_name), getString(R.string.submitting));
                        mProgressDialog.setCancelable(false);
                        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        mProgressDialog.show();
                        deleteUser();
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // Handle the No button action
                        dialog.dismiss();
                    }
                });

        // Create and show the dialog
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void deleteUser() {

        String storedAuthToken = Utils.readStringFromSharedPref((Activity) mContext, Constants.KEY_AUTH_TOKEN, "");
        int userId = Utils.readIntFromSharedPref(MyProfileActivity.this, Constants.KEY_USER_ID, 0);

        String url = ApiConstants.API_DELETE_USER + userId;

        AndroidNetworking.delete(ApiConstants.WS_BASE_URL + url)
                //.addJSONObjectBody(logoutUserJson)
                .addHeaders(ApiConstants.KEY_AUH_TOKEN, storedAuthToken)
                .setTag(mContext)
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
                        //hhffgfhjygghnhgjnhgf

                        Gson gson = new Gson();
                        DeleteUserResponseVo deleteUserResponseVo;
                        // LogoutResponseVo logoutResponseVo;
                        deleteUserResponseVo = gson.fromJson(response.toString(), DeleteUserResponseVo.class);

                        try {
                            if (deleteUserResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                                Utils.clearAllPreferences(mContext);
                                // Toast.makeText(mContext, deleteUserResponseVo.getMessage(), Toast.LENGTH_LONG).show();

                                Utils.showDialog(mContext, getString(R.string.delete_user_title), deleteUserResponseVo.getMessage(), false, Constants.DLG_ACTION_LOGOUT_USER, false);
                            } else if (deleteUserResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                // Toast.makeText(mContext, deleteUserResponseVo.getMessage(), Toast.LENGTH_LONG).show();
                                Utils.showDialog(mContext, mContext.getString(R.string.delete_user_title), deleteUserResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            }else if (deleteUserResponseVo.getStatusCode() == 2) {
                                Utils.clearAllPreferences(mContext);
                                Utils.showDialog(mContext, getString(R.string.delete_user_title), deleteUserResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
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

                        /*if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }*/
                        Utils.showDialog(mContext, mContext.getString(R.string.delete_user_title), mContext.getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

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
    protected void onResume() {
        super.onResume();
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_MY_PROFILE_SCREEN);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }
}