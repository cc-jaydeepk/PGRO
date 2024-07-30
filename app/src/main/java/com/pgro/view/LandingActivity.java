package com.pgro.view;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pgro.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.database.DataBaseHelper;

import java.io.IOException;

public class LandingActivity extends BaseActivity implements View.OnClickListener {
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Button mBtnRegister, mBtnLogin, mBtnSkip;
    public static boolean isTab = false;
    private TextView mTextview, mTxtCustome, mTxtSecCustome, mTxtAlredyAcc;
    public boolean isSkipLogin = false;
    private FirebaseAnalytics mFirebaseAnalytics;
    private final int MY_PERMISSIONS_REQUEST_WRITE_STORAGE = 111;
    private Context mContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);
        mContext = this;

        face = Typeface.createFromAsset(getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getAssets(), "font/Montserrat-Regular.ttf");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkPermission();
        }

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
               // Log.e("Crashtest","Result is-->"+1/0);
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
                DataBaseHelper.manageDBVersion(LandingActivity.this);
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
                        DataBaseHelper.manageDBVersion(LandingActivity.this);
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