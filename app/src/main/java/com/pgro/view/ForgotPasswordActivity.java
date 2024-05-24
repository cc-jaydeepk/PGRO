package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.pgro.R;
import com.pgro.app.Constants;
import com.pgro.util.Utils;

public class ForgotPasswordActivity extends AppCompatActivity implements View.OnClickListener {

    private Button buttonSunmit;
    public EditText mEdtEMail;
    private ProgressDialog mProgressDialog;
    private Context mContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        mContext = ForgotPasswordActivity.this;

        initView();
    }

    private void initView() {
        buttonSunmit = findViewById(R.id.btnSubmit);
        mEdtEMail = findViewById(R.id.edtEmail);

        buttonSunmit.setOnClickListener(this);
        mEdtEMail.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnSubmit:
                Intent intent = new Intent(ForgotPasswordActivity.this, OTPVarificationActivity.class);
                startActivity(intent);
                break;
            case R.id.edtEmail:
                validateInputs();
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

            mProgressDialog = Utils.showProgressDialog(this, getString(R.string.register_title), getString(R.string.submitting));
            mProgressDialog.setCancelable(false);
            mProgressDialog.show();

            //RegistrationWS();

        } else {
            Utils.showDialog(mContext, getString(R.string.register_title), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }
}