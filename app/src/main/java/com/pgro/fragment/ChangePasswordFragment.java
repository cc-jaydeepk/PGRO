package com.pgro.fragment;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.pgro.requestVo.ChangePasswordReqVo;
import com.pgro.responseVo.ChangePasswordResVo;
import com.pgro.util.Utils;
import com.pgro.view.MainActivity;

import org.json.JSONException;
import org.json.JSONObject;

public class ChangePasswordFragment extends Fragment implements View.OnClickListener {
    private static final String TAG = ChangePasswordFragment.class.getSimpleName();
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    public EditText mEdtOldPassword, mEdtNewPassword, mEdtConfirmPassword;
    public TextView mTxtChangePsw;
    public Button mBtnSubmit;
    private ProgressDialog mProgressDialog;
    private ProgressDialog progressDialog;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_change_password, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {
        mEdtOldPassword = rootView.findViewById(R.id.edtOldPassword);
        mEdtNewPassword = rootView.findViewById(R.id.edtNewPassword);
        mEdtConfirmPassword = rootView.findViewById(R.id.edtConfirmPassword);
        mTxtChangePsw = rootView.findViewById(R.id.txtChangePsw);
        mBtnSubmit = rootView.findViewById(R.id.btnSubmit);

        mEdtOldPassword.setTypeface(face);
        mEdtNewPassword.setTypeface(face);
        mEdtConfirmPassword.setTypeface(face);

        mBtnSubmit.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnSubmit:
                validateInputs();
               /* Intent intent = new Intent(OTPVarificationActivity.this, ResetPasswordactivity.class);
                startActivity(intent);*/
                break;


        }
    }

    // mEdtOldPassword, mEdtNewPassword, mEdtConfirmPassword;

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
        if (Utils.isNetworkAvailable(getActivity())) {

            mProgressDialog = Utils.showProgressDialog(getActivity(), getString(R.string.change_psw), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            getActivity().getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            //showProgressDialog(getString(R.string.change_psw), getString(R.string.submitting));

            changePasswordWS();

        } else {
            Utils.showDialog(getActivity(), getString(R.string.change_psw), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void changePasswordWS() {

        ChangePasswordReqVo changePsw = new ChangePasswordReqVo();
        //String email = Utils.readStringFromSharedPref(ResetPasswordactivity.this, Constants.KEY_USER_EMAIL, "");

        String storedAuthToken = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_AUTH_TOKEN, "");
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
                            getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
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

                                showDialog(getActivity(), getString(R.string.change_psw), changePasswordResVo.getMessage(), false, Constants.DLG_ACTION_CHANGE_PASSWORD, true);
                                //showProgressDialog(getString(R.string.change_psw), changePasswordResVo.getMessage());
                                // Utils.showDialog(getActivity(), getString(R.string.change_psw), changePasswordResVo.getMessage(), false, Constants.DLG_ACTION_CHANGE_PASSWORD, false);
                            } else if (changePasswordResVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                //showProgressDialog(getString(R.string.change_psw), changePasswordResVo.getMessage());
                                showDialog(getActivity(), getString(R.string.change_psw), changePasswordResVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                                //Utils.showDialog(getActivity(), getString(R.string.change_psw), changePasswordResVo.getMessage(), false, Constants.DLG_NO_ACTION, true);

                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                        }


                    }

                    @Override
                    public void onError(ANError error) {
                        Toast.makeText(getActivity(), "Error", Toast.LENGTH_SHORT).show();
                        Log.e("error", error.getErrorBody());
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }
                        //showProgressDialog(getString(R.string.change_psw), error.getMessage());
                        showDialog(getActivity(), getString(R.string.change_psw), error.getMessage(), false, Constants.DLG_NO_ACTION, true);
                        //Utils.showDialog(getActivity(), getString(R.string.change_psw), error.getMessage(), false, Constants.DLG_NO_ACTION, true);
                    }
                });
    }

    //public static void showDialog(final Context context, String title, String message, boolean showCancel, final int ActionCode, boolean isCancelable) {
    private void showProgressDialog(final Context context, String title, String message, boolean showCancel, final int ActionCode, boolean isCancelable) {
        /*progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle(title);
        progressDialog.setMessage(message);
        progressDialog.setCancelable(false); // Prevents the user from dismissing the dialog
        progressDialog.show();*/

        AlertDialog.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder = new AlertDialog.Builder(context, android.R.style.Theme_Material_Dialog_Alert);
        } else {
            builder = new AlertDialog.Builder(context);
        }

        if (!showCancel) {
            Intent intent;
            builder.setTitle(title)
                    .setMessage(message)
                    .setCancelable(isCancelable)
                    .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            // continue with delete
                            switch (ActionCode) {
                                case Constants.DLG_ACTION_CHANGE_PASSWORD:
                                    dialog.dismiss();
                                    break;

                            }
                        }
                    })
                    .show();
        } else {

            builder.setTitle(title)
                    .setMessage(message)
                    .setCancelable(isCancelable)
                    .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            // continue with delete
                            switch (ActionCode) {
                                case Constants.DLG_NO_ACTION:
                                    dialog.dismiss();
                                    break;
                                case Constants.DLG_ACTION_QUIT_APP:
                                    ((Activity) context).finish();
                                    break;
                                case Constants.DLG_ACTION_REPORT_SUBMIT_SUCCESS:
                                    ((Activity) context).finish();
                                    break;
                            }
                        }
                    })
                    .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            // do nothing
                        }
                    })
                    .show();
        }
    }

    private void dismissProgressDialog() {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }

    public static void showDialog(final Context context, String title, String message, boolean showCancel, final int ActionCode, boolean isCancelable) {
        AlertDialog.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder = new AlertDialog.Builder(context, android.R.style.Theme_Material_Dialog_Alert);
        } else {
            builder = new AlertDialog.Builder(context);
        }
        Intent registerIntent;

        if (!showCancel) {
            Intent intent;
            builder.setTitle(title)
                    .setMessage(message)
                    .setCancelable(isCancelable)
                    .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            // continue with delete
                            switch (ActionCode) {
                                case Constants.DLG_NO_ACTION:
                                    if (context instanceof MainActivity) {
                                        Fragment fragment = new CalculatorFragment();
                                        MainActivity mainActivity = (MainActivity) context;
                                        mainActivity.bottomMenuFragment(fragment);
                                    }
                                    dialog.dismiss();
                                    break;

                            }
                        }
                    })
                    .show();
        } else {

            builder.setTitle(title)
                    .setMessage(message)
                    .setCancelable(isCancelable)
                    .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            // continue with delete
                            switch (ActionCode) {
                                case Constants.DLG_NO_ACTION:
                                    dialog.dismiss();
                                    break;
                                case Constants.DLG_ACTION_QUIT_APP:
                                    ((Activity) context).finish();
                                    break;
                                case Constants.DLG_ACTION_REPORT_SUBMIT_SUCCESS:
                                    ((Activity) context).finish();
                                    break;
                            }
                        }
                    })
                    .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            // do nothing
                        }
                    })
                    .show();
        }
    }

}