package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;

public class LandingActivity extends BaseActivity implements View.OnClickListener {
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Button mBtnRegister, mBtnLogin, mBtnSkip;
    public static boolean isTab = false;
    private TextView mTextview, mTxtCustome, mTxtSecCustome, mTxtAlredyAcc;
    public boolean isSkipLogin = false;
    private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");

        initView();
    }

    private void initView() {

        isTab = getResources().getBoolean(R.bool.isTablet);

        if (isTab) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);
        } else {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT);
        }

        mBtnRegister = (Button) findViewById(R.id.btnRegister);
        mBtnLogin = (Button) findViewById(R.id.btnLogin);
        mBtnSkip = (Button) findViewById(R.id.btnSkip);
        mTextview = findViewById(R.id.textview);
        mTxtCustome = findViewById(R.id.txtCustome);
        mTxtSecCustome = findViewById(R.id.txtSecCustome);
        mTxtAlredyAcc = findViewById(R.id.txtAlredyAcc);


        /*mBtnRegister.setTypeface(face);
        mBtnLogin.setTypeface(face);
        mBtnSkip.setTypeface(face);
        mTextview.setTypeface(face);
        mTxtCustome.setTypeface(face);
        mTxtSecCustome.setTypeface(face);
        mTxtAlredyAcc.setTypeface(face);*/

        mBtnRegister.setOnClickListener(this);
        mBtnLogin.setOnClickListener(this);
        mBtnSkip.setOnClickListener(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_LANDING_SCREEN);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }

    @Override
    public void onClick(View view) {
        final Intent intent;
        switch (view.getId()) {
            case R.id.btnRegister:
                intent = new Intent(LandingActivity.this, RegisterUpdateActivity.class);
                // intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                // intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                break;

            case R.id.btnLogin:
                Log.e("Crashtest","Result is-->"+1/0);
                intent = new Intent(LandingActivity.this, LoginActivity.class);
                // intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                break;
            case R.id.btnSkip:
                isSkipLogin = true;
                intent = new Intent(LandingActivity.this, MainActivity.class);
                //intent.putExtra("skip", isSkipLogin);
                startActivity(intent);
                break;
        }
    }
}