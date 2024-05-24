package com.pgro.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.pgro.R;

public class LandingActivity extends AppCompatActivity implements View.OnClickListener {
    private Typeface face = null;
    private Button mBtnRegister, mBtnLogin, mBtnSkip;
    public static boolean isTab = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");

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


        mBtnRegister.setTypeface(face);
        mBtnLogin.setTypeface(face);
        mBtnSkip.setTypeface(face);

        mBtnRegister.setOnClickListener(this);
        mBtnLogin.setOnClickListener(this);
        mBtnSkip.setOnClickListener(this);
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
                intent = new Intent(LandingActivity.this, LoginActivity.class);
               // intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                break;
            case R.id.btnSkip:
                intent = new Intent(LandingActivity.this, MainActivity.class);
                startActivity(intent);
                break;
        }
    }
}