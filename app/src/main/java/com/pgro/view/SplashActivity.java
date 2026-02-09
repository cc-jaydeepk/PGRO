package com.pgro.view;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.WindowManager;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.pgro.app.R;
import com.pgro.app.Constants;
import com.pgro.util.Utils;

public class SplashActivity extends AppCompatActivity {

    private String TAG = SplashActivity.this.getClass().getCanonicalName();
    public static boolean isTab = false;
    private LinearLayout ll_container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        ll_container = (LinearLayout) findViewById(R.id.ll_container);
        isTab = getResources().getBoolean(R.bool.isTablet);

        if (isTab) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);
        } else {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT);
        }

        // Ensure system bars are laid out correctly on Android 15/16 without relying on static manifest flags
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        Utils.applyRootInsets(ll_container);

        try {
            new Handler().postDelayed(new Runnable() {
                /*
                 * Showing splash screen with a timer. This will be useful when
                 * you want to setup some resources
                 */
                @Override
                public void run() {
                    // This method will be executed once the timer is over
                    // Start your app main activity
                    if (!isFinishing()) {
                        startNewActivity();
                    }
                }
            }, Constants.SPLASH_TIME_OUT);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "Splash error = " + e.getMessage());
        }

    }


    /**
     * check user already logged in or not if yes then send to Detail Screen otherwise Login Screen.
     */
    public void startNewActivity() {

        boolean isRegistered = Utils.readBoolFromSharedPref(SplashActivity.this, Constants.KEY_IS_REGISTERD, false);

        if (isRegistered) {
            final Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            //final Intent intent = new Intent(SplashActivity.this, RegistrationActivity.class);
            final Intent intent = new Intent(SplashActivity.this, LandingActivity.class);
            startActivity(intent);
            finish();
        }

    }
}
