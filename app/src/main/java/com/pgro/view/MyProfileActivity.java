package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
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
import com.google.gson.Gson;
import com.jeremyfeinstein.slidingmenu.lib.SlidingMenu;
import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.fragment.ProfileFragment;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.UpdateProfileRequestVo;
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

    private ImageView ivDrawer, ivSettings, ivSearch, mIvHelp;
    public TextView mTxtMyAccount, mTxtCommuPref, mTxtCustome, mTxtEmailMe, mTxtCallMe, mTextMe;
    public Button mBtnUpdateDetails, mBtnCancel, mBtnSave, mBtnChangePassword;
    public TextView mTxtChangePassword;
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

        /*ivDrawer = (ImageView) findViewById(R.id.ic_drawer);
        ivSettings = (ImageView) findViewById(R.id.ic_settings);
        ivSearch = (ImageView) findViewById(R.id.hl_ivSearch);
      //  mIvHelp = (ImageView) findViewById(R.id.ma_ivHelp);

        slidingmenu = new SlidingMenu(this);
        slidingmenu.setMode(SlidingMenu.LEFT_RIGHT);
        //slidingmenu.setTouchModeAbove(SlidingMenu.TOUCHMODE_FULLSCREEN);
        slidingmenu.setShadowWidthRes(R.dimen.shadow);
        slidingmenu.setShadowDrawable(R.drawable.shadow);
        slidingmenu.setSecondaryShadowDrawable(R.drawable.right_shadow);
        slidingmenu.setBehindOffsetRes(R.dimen.behindres);
        slidingmenu.setFadeDegree(0.35f);

        slidingmenu.attachToActivity(this, SlidingMenu.SLIDING_CONTENT);
        slidingmenu.setMenu(R.layout.drawer_left_menu_layout);
        slidingmenu.setSecondaryMenu(R.layout.drawer_right_menu);


        slidingmenu.setOnOpenedListener(new SlidingMenu.OnOpenedListener() {
            @Override
            public void onOpened() {

                if (!isSecondaryMenuOpen)
                    ivDrawer.setImageResource(R.drawable.ic_close);
            }
        });

        slidingmenu.setOnClosedListener(new SlidingMenu.OnClosedListener() {
            @Override
            public void onClosed() {
                isSecondaryMenuOpen = false;
                ivDrawer.setImageResource(R.drawable.ic_hamburger);
                ivSettings.setImageResource(R.drawable.ic_settings);
            }
        });

        slidingmenu.setSecondaryOnOpenListner(new SlidingMenu.OnOpenListener() {
            @Override
            public void onOpen() {
                isSecondaryMenuOpen = true;
                ivSettings.setImageResource(R.drawable.ic_close);
            }
        });*/


        /*ivDrawer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (slidingmenu.isMenuShowing()) {

                    slidingmenu.toggle(true);
                } else {
                    slidingmenu.toggle(true);
                }
            }
        });*/


        /*ivSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (slidingmenu.isSecondaryMenuShowing()) {
                    slidingmenu.showSecondaryMenu(true);
                } else {
                    slidingmenu.showSecondaryMenu(true);
                }
            }
        });*/

        /*ivSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent searchIntent = new Intent(MyProfileActivity.this, SearchActivity.class);
                startActivity(searchIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });*/

        /*mIvHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(MyProfileActivity.this, HelpActivity.class);
                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });*/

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
        //mBtnChangePassword = findViewById(R.id.btnChangePassword);
        mTxtChangePassword = findViewById(R.id.txtChangePassword);
        mCbUpdateEmail = findViewById(R.id.cbUpdateEmail);
        mCbUpdateCall = findViewById(R.id.cbUpdateCall);
        mCbUpdateText = findViewById(R.id.cbUpdateText);
        mEdtCountryCode = findViewById(R.id.edtCountryCode);

        mTxtMyAccount.setTypeface(faceRegular);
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

        } else {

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
       // mBtnChangePassword.setOnClickListener(this);
        mTxtChangePassword.setOnClickListener(this);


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
                    // Toast.makeText(MainActivity.this, "EditText is empty", Toast.LENGTH_SHORT).show();
                } else if (!Utils.isValidEmail(mEdtEmail.getText().toString().trim())) {
                    mEdtEmail.setError(getString(R.string.enter_valid_email));
                    mEdtEmail.requestFocus();
                } else if (isEditTextEmpty(mEdtPhone)) {
                    mEdtPhone.setError(getString(R.string.enter_phone));
                    mEdtPhone.requestFocus();
                    // Toast.makeText(MainActivity.this, "EditText is empty", Toast.LENGTH_SHORT).show();
                } else if (mEdtPhone.length() < 10 || mEdtPhone.length() > 10) {
                    mEdtPhone.setError(getString(R.string.password_max_length));
                    mEdtPhone.requestFocus();
                } else if (!mCbUpdateEmail.isChecked() && !mCbUpdateCall.isChecked() && !mCbUpdateText.isChecked()) {
                    Toast.makeText(mContext, "Please select atleast one communication prefrences", Toast.LENGTH_SHORT).show();
                } else {
                    updateUserProfile();
                }

                break;

            /*case R.id.btnChangePassword:
                *//*Fragment fragment = new ChangePasswordFragment();
                changeFragment(fragment);*//*
                final Intent intent = new Intent(mContext, ChangePasswordActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                //finish();
                break;*/

            case R.id.txtChangePassword:
                /*Fragment fragment = new ChangePasswordFragment();
                changeFragment(fragment);*/
                final Intent intent = new Intent(mContext, ChangePasswordActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                //finish();
                break;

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

                                Utils.showDialog(mContext, getString(R.string.update_profile_title), updateProfileResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, false);
                            } else if (updateProfileResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                Utils.showDialog(mContext, getString(R.string.update_profile_title), updateProfileResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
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
}