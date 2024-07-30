package com.pgro.view;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.dao.CategoryDao;
import com.pgro.dao.CombiningPeasDao;
import com.pgro.dao.CropTypeDao;
import com.pgro.dao.FieldBeansDao;
import com.pgro.dao.SoilTypeDao;
import com.pgro.dao.ViningPeasDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.CombiningPeasVo;
import com.pgro.dataBean.CropTypeVo;
import com.pgro.dataBean.FieldBeansVo;
import com.pgro.dataBean.SoilTypeVo;
import com.pgro.dataBean.ViningPeasVo;
import com.pgro.dataBean.ViningPeasWsVo;
import com.pgro.fragment.CalculatorFragment;
import com.pgro.fragment.FieldBeansFragment;
import com.pgro.fragment.GrowthStageLookupFragment;
import com.pgro.fragment.HomeUpdateFragment;
import com.pgro.fragment.OtherLegumesFragment;
import com.pgro.fragment.OtherPulsesFragment;
import com.pgro.fragment.PeasFragment;
import com.pgro.fragment.PestsAndDiseaseFragment;
import com.pgro.fragment.ReportsFragment;
import com.pgro.fragment.SubCategoryFragment;
import com.pgro.fragment.ViningPeasFragment;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.GetUpdateRequestVo;
import com.pgro.requestVo.LogoutRequestVo;
import com.pgro.responseVo.LogoutResponseVo;
import com.pgro.responseVo.UpdateResponseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends BaseActivity implements View.OnClickListener {

    private static final String TAG = RegistrationActivity.class.getSimpleName();
    private static Context mContext;
    private SlidingMenu slidingmenu;
    private ImageView ivDrawer, ivSettings, ivSearch, mIvHelp;
    private boolean isSecondaryMenuOpen = false;
    private LinearLayout mllPeas, mllIntroduction, mllFieldBeans, mllVining, mllPulses, mllLegumes, mllBeanSeedFly, mllPests, mllGrowhtStage, mllCalculator, mllReports, mllLogout, mllCheckUpdate;
    public static ProgressDialog mProgressDialog;
    private CategoryDao categoryDao;
    private CombiningPeasDao combiningPeasDao;
    private FieldBeansDao fieldBeansDao;
    private ViningPeasDao viningPeasDao;

    private CropTypeDao cropTypeDao;
    private SoilTypeDao soilTypeDao;
    private String[] values = new String[2];
    public ArrayList<CategoryVo> mCategoryList;
    public String deviceId;

    public ImageView mIcMenuProfile, mIcMenuNotes, mIcMenuHome, mIcMenuCalculator;
    public TextView mLlMenuTxtLogout;
    public static ProgressDialog progressDialog;
    int userId;
    public boolean isSkipLogin;

    private LinearLayout ll_leftDrawerMenuContainerEmpty;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mContext = MainActivity.this;

        deviceId = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);

        categoryDao = new CategoryDao(mContext);
        combiningPeasDao = new CombiningPeasDao(mContext);
        fieldBeansDao = new FieldBeansDao(mContext);
        viningPeasDao = new ViningPeasDao(mContext);
        cropTypeDao = new CropTypeDao(mContext);
        soilTypeDao = new SoilTypeDao(mContext);

        initView();

    }

    /**
     * This method initializes the UI components and related Listeners.
     */
    private void initView() {

        userId = Utils.readIntFromSharedPref(MainActivity.this, Constants.KEY_USER_ID, 0);


       /* Intent intent = getIntent();
        boolean isSkipUser = intent.getBooleanExtra("skip", false);
        Log.e("SDFFFF", "USER ID: " + isSkipUser);*/

        mIcMenuProfile = findViewById(R.id.icMenuProfile);
        mIcMenuCalculator = findViewById(R.id.icMenuCalculator);
        mIcMenuNotes = findViewById(R.id.icMenuNotes);
        mIcMenuHome = findViewById(R.id.icMenuHome);

        ivDrawer = (ImageView) findViewById(R.id.ic_drawer);
        ivSettings = (ImageView) findViewById(R.id.ic_settings);
        ivSearch = (ImageView) findViewById(R.id.hl_ivSearch);
        mIvHelp = (ImageView) findViewById(R.id.ma_ivHelp);
        // mLlMenuTxtLogout = (TextView) findViewById(R.id.llmenuTxtLogout);

        slidingmenu = new SlidingMenu(this);
        slidingmenu.setMode(SlidingMenu.LEFT_RIGHT);
        //slidingmenu.setTouchModeAbove(SlidingMenu.TOUCHMODE_FULLSCREEN);
        slidingmenu.setShadowWidthRes(R.dimen.shadow);
        slidingmenu.setShadowDrawable(getResources().getDrawable(R.drawable.shadow));
        slidingmenu.setSecondaryShadowDrawable(getResources().getDrawable(R.drawable.right_shadow));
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
        });


        ivDrawer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (slidingmenu.isMenuShowing()) {

                    slidingmenu.toggle(true);
                } else {
                    slidingmenu.toggle(true);
                }
            }
        });


        ivSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (slidingmenu.isSecondaryMenuShowing()) {
                    slidingmenu.showSecondaryMenu(true);
                } else {
                    slidingmenu.showSecondaryMenu(true);
                }
            }
        });

        ivSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent searchIntent = new Intent(MainActivity.this, SearchActivity.class);
                startActivity(searchIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        mIvHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent helpIntent = new Intent(MainActivity.this, HelpActivity.class);
                startActivity(helpIntent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
            }
        });

        mllIntroduction = (LinearLayout) findViewById(R.id.llIntroduction);
        mllPeas = (LinearLayout) findViewById(R.id.llmenuItemPeas);
        mllFieldBeans = (LinearLayout) findViewById(R.id.llmenuItemBeans);
        mllVining = (LinearLayout) findViewById(R.id.llmenuItemViningPeas);
        mllPulses = (LinearLayout) findViewById(R.id.llmenuItemOtherPulses);
        mllLegumes = (LinearLayout) findViewById(R.id.llmenuItemOtherLegumes);
        mllBeanSeedFly = (LinearLayout) findViewById(R.id.llmenuItemBeanSeedFly);
        mllPests = (LinearLayout) findViewById(R.id.llmenuItemPestsDisease);
        mllGrowhtStage = (LinearLayout) findViewById(R.id.llmenuItemGrowthStage);
        mllCalculator = (LinearLayout) findViewById(R.id.llmenuItemCalculator);
        mllReports = (LinearLayout) findViewById(R.id.llmenuItemReports);
        mllLogout = (LinearLayout) findViewById(R.id.llmenuItemLogout);

        mllCheckUpdate = (LinearLayout) findViewById(R.id.rdl_llCheckUpdate);
        mLlMenuTxtLogout = slidingmenu.findViewById(R.id.llmenuTxtLogout);

        if (userId == 0) {
            mLlMenuTxtLogout.setText("Login");
        } else {
            mLlMenuTxtLogout.setText("Logout");
        }


        mllLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                slidingmenu.toggle(false);
                isSecondaryMenuOpen = false;
                ivDrawer.setImageResource(R.drawable.ic_hamburger);
                ivSettings.setImageResource(R.drawable.ic_settings);

                String textStatus = mLlMenuTxtLogout.getText().toString();
                if (textStatus.equalsIgnoreCase("Logout")) {

                    showProgressDialog();

                } else {


                    Intent logoutIntent = new Intent(MainActivity.this, LandingActivity.class);
                    logoutIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(logoutIntent);
                    finish();
                    overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                }

            }
        });

        mllIntroduction.setOnClickListener(this);
        mllPeas.setOnClickListener(this);
        mllFieldBeans.setOnClickListener(this);
        mllVining.setOnClickListener(this);
        mllPulses.setOnClickListener(this);
        mllLegumes.setOnClickListener(this);
        mllBeanSeedFly.setOnClickListener(this);
        mllPests.setOnClickListener(this);
        mllGrowhtStage.setOnClickListener(this);
        mllCalculator.setOnClickListener(this);
        mllReports.setOnClickListener(this);
        // mllLogout.setOnClickListener(this);
        mllCheckUpdate.setOnClickListener(this);
        // mIcMenuProfile.setOnClickListener(this);

        updateData();

        //Fragment fragment = new HomeFragment();
       /* Fragment fragment = new HomeUpdateFragment();

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
        fragmentTransaction.replace(R.id.container_body, fragment);
        fragmentTransaction.addToBackStack("Home");
        fragmentTransaction.commit();*/

        mIcMenuProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (userId == 0) {
                    //Utils.showDialog(mContext, getString(R.string.register_title), "You need to login first.", false, Constants.DLG_ACTION_REGISTRATION_SUCCESS, false);
                    Toast.makeText(mContext, "You need to login first.", Toast.LENGTH_LONG).show();
                } else {
                    /*Fragment fragment = new ProfileFragment();
                    bottomMenuFragment(fragment);*/
                    Intent intent = new Intent(MainActivity.this, MyProfileActivity.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                }

            }
        });

        mIcMenuCalculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               /* Intent intent = new Intent(MainActivity.this, CalculatorActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);*/

                /*isSecondaryMenuOpen = false;
                Bundle bundle = new Bundle();
                bundle.putInt("calculatortype", Constants.SEED_RATE_CALCULATOR_TYPE);
                bundle.putString("title", "categoryName");

                Fragment fragment = new CalculatorFragment();
                fragment.setArguments(bundle);
                bottomMenuFragment(fragment);*/

                Fragment fragment = new CalculatorFragment();
                bottomMenuFragment(fragment);

            }
        });


        mIcMenuNotes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (userId == 0) {
                    //Utils.showDialog(mContext, getString(R.string.register_title), "You need to login first.", false, Constants.DLG_ACTION_REGISTRATION_SUCCESS, false);
                    Toast.makeText(mContext, "You need to login first.", Toast.LENGTH_LONG).show();
                } else {
                    Fragment fragment = new ReportsFragment();
                    bottomMenuFragment(fragment);
                }
            }
        });

        mIcMenuHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment = new HomeUpdateFragment();
                bottomMenuFragment(fragment);
            }
        });

    }

    public void setHomeFragment() {
        updateDrawerMenu();
        Fragment fragment = new HomeUpdateFragment();

        if (slidingmenu.isSecondaryMenuShowing()) {
            slidingmenu.toggle(true);
        }

        // slidingmenu.toggle(true);

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
        fragmentTransaction.replace(R.id.container_body, fragment);
        fragmentTransaction.addToBackStack("Home");
        fragmentTransaction.commit();
    }

    public void bottomMenuFragment(Fragment fragment) {
        if (fragment != null) {

            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

            fragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);

            fragmentTransaction.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left, R.anim.enter_from_left, R.anim.exit_to_right);
            fragmentTransaction.replace(R.id.container_body, fragment);
            if (fragment instanceof HomeUpdateFragment) {
                fragmentTransaction.addToBackStack("Home" + fragmentManager.getBackStackEntryCount());
            } else {
                fragmentTransaction.addToBackStack("" + fragmentManager.getBackStackEntryCount());
            }

            fragmentTransaction.commit();

        }
    }


    private void changeFragment(Fragment fragment) {
        if (fragment != null) {

            if (fragment.getClass().getName().contains("Home") && getSupportFragmentManager().getBackStackEntryCount() > 1) {
                fragment = new HomeUpdateFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

//                fragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
                /*for(int i = 0; i < fragmentManager.getBackStackEntryCount(); ++i) {
                    fragmentManager.popBackStack();
                }*/

                fragmentTransaction.setCustomAnimations(R.anim.enter_from_left, R.anim.exit_to_right, 0, 0);
                fragmentTransaction.replace(R.id.container_body, fragment);
                //fragmentTransaction.addToBackStack("Home");
                fragmentTransaction.commit();
            } else {
                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.setCustomAnimations(0, 0, R.anim.enter_from_left, R.anim.exit_to_right);
                fragmentTransaction.replace(R.id.container_body, fragment);
                if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
                    FragmentManager fm = getSupportFragmentManager();
                    boolean duplicate = false;

                    for (int entry = 0; entry < fm.getBackStackEntryCount(); entry++) {
                        Log.i(TAG, "Found fragment: " + fm.getBackStackEntryAt(entry).getId());
                        if (fragment.getClass().getName().contains("Home")) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (!duplicate) {
                        fragmentTransaction.addToBackStack("count" + getSupportFragmentManager().getBackStackEntryCount());
                    }
                }

                fragmentTransaction.commit();
            }

            slidingmenu.toggle(true);

        }
    }

    @Override
    public void onBackPressed() {

        if (slidingmenu.isMenuShowing() || slidingmenu.isSecondaryMenuShowing()) {
            slidingmenu.toggle(true);
        } else {
            int currentIndex = getSupportFragmentManager().getBackStackEntryCount() - 1;
            if (getSupportFragmentManager().getBackStackEntryAt(currentIndex).getName().contains("Home")) {
                Utils.showDialog(MainActivity.this, getString(R.string.app_name), "Do you want to quit the app?", true, Constants.DLG_ACTION_QUIT_APP, true);
            } else if (getSupportFragmentManager().getBackStackEntryCount() <= 1) {
                if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
                    if (getSupportFragmentManager().getBackStackEntryAt(0).getName().contains("Home")) {
                        Utils.showDialog(MainActivity.this, getString(R.string.app_name), "Do you want to quit the app?", true, Constants.DLG_ACTION_QUIT_APP, true);
                    } else {
                        Fragment fragment = new HomeUpdateFragment();
                        FragmentManager fragmentManager = getSupportFragmentManager();
                        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                        fragmentTransaction.setCustomAnimations(R.anim.enter_from_left, R.anim.exit_to_right, R.anim.enter_from_right, R.anim.exit_to_left);
                        fragmentTransaction.replace(R.id.container_body, fragment);
                        fragmentTransaction.addToBackStack("Home");
                        fragmentTransaction.commit();
                    }
                }
            } else {

                /*Fragment fragment = new HomeUpdateFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);

                fragmentTransaction.setCustomAnimations(R.anim.enter_from_left, R.anim.exit_to_right, 0, 0);
                fragmentTransaction.replace(R.id.container_body, fragment);
                fragmentTransaction.addToBackStack("Home");
                fragmentTransaction.commit();*/
                getSupportFragmentManager().popBackStack();
            }
        }

    }


    @Override
    public void onClick(View v) {

        Fragment fragment = null;

        switch (v.getId()) {
            case R.id.llIntroduction:
                fragment = new HomeUpdateFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemPeas:
                fragment = new PeasFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemBeans:
                fragment = new FieldBeansFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemViningPeas:
                fragment = new ViningPeasFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemOtherPulses:
                fragment = new OtherPulsesFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemOtherLegumes:
                fragment = new OtherLegumesFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemBeanSeedFly:
                fragment = new PestsAndDiseaseFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemPestsDisease:
                fragment = new PestsAndDiseaseFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemGrowthStage:
                fragment = new GrowthStageLookupFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemCalculator:
                fragment = new CalculatorFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemReports:
                fragment = new ReportsFragment();
                changeFragment(fragment);

                break;

            case R.id.llmenuItemLogout:

                String textStatus = mLlMenuTxtLogout.getText().toString();
                if (textStatus.equalsIgnoreCase("Logout")) {

                    showProgressDialog();

                } else {
                    //slidingMenu.toggle();
                    Intent logoutIntent = new Intent(MainActivity.this, LandingActivity.class);
                    logoutIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(logoutIntent);
                    finish();
                    overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                }

                // Utils.showDialog(mContext, getString(R.string.register_title), registerResponseVo.getMessage(), false, Constants.DLG_ACTION_REGISTRATION_SUCCESS, false);
                break;

            /*case R.id.icMenuProfile:

                fragment = new ProfileFragment();
                bottomMenuFragment(fragment);

                break;*/

            case R.id.rdl_llCheckUpdate:
                if (slidingmenu.isSecondaryMenuShowing()) {
                    slidingmenu.toggle(true);
                }
                updateData();

                break;
        }
    }

    private void logoutWS() {

        LogoutRequestVo logoutVo = new LogoutRequestVo();

        String storedAuthToken = Utils.readStringFromSharedPref((Activity) mContext, Constants.KEY_AUTH_TOKEN, "");

        //logoutVo.setName(mEdtName.getText().toString().trim());
        logoutVo.setAuthToken(storedAuthToken);


        JSONObject logoutUserJson = null;


        try {
            logoutUserJson = new JSONObject(logoutVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }


        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_LOGOUT_USER)
                .addJSONObjectBody(logoutUserJson)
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


                        Gson gson = new Gson();
                        LogoutResponseVo logoutResponseVo;
                        logoutResponseVo = gson.fromJson(response.toString(), LogoutResponseVo.class);

                        try {
                            if (logoutResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                                Utils.clearAllPreferences(mContext);
                                clearBackStack();
                                Utils.showDialog(mContext, getString(R.string.logout_title), logoutResponseVo.getMessage(), false, Constants.DLG_ACTION_LOGOUT_USER, false);

                            } else if (logoutResponseVo.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                Utils.showDialog(mContext, mContext.getString(R.string.logout_title), logoutResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            } else if (logoutResponseVo.getStatusCode() == 2) {
                                Utils.clearAllPreferences(mContext);
                                Utils.showDialog(mContext, getString(R.string.logout_title), logoutResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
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

                        if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }
                        Utils.showDialog(mContext, mContext.getString(R.string.logout_title), mContext.getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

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

    private void clearBackStack() {
        FragmentManager manager = getSupportFragmentManager();
        manager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);

        /*FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.container_body, new HomeUpdateFragment());
        fragmentTransaction.commit();*/

        Fragment fragment = new HomeUpdateFragment();
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(R.anim.enter_from_left, R.anim.exit_to_right, R.anim.enter_from_right, R.anim.exit_to_left);
        fragmentTransaction.replace(R.id.container_body, fragment);
        fragmentTransaction.addToBackStack("Home");
        fragmentTransaction.commit();
    }


    private void updateData() {
        if (Utils.isNetworkAvailable(MainActivity.this)) {

            mProgressDialog = Utils.showProgressDialog(MainActivity.this, getString(R.string.app_name), getString(R.string.updating_data));

            mProgressDialog.setCancelable(false);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            mProgressDialog.show();

            fetchDataFromServer();

        } else {
            setHomeFragment();
            Utils.showDialog(mContext, getString(R.string.app_name), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }

    }


    private void fetchDataFromServer() {
        GetUpdateRequestVo getUpdateRequestVo = new GetUpdateRequestVo();

        int userId = Utils.readIntFromSharedPref(MainActivity.this, Constants.KEY_USER_ID, 0);
        String authToken = Utils.readStringFromSharedPref(MainActivity.this, Constants.KEY_AUTH_TOKEN, "");
        String timeStamp = Utils.readStringFromSharedPref(MainActivity.this, Constants.KEY_TIMESTAMP, ApiConstants.DEFAULT_TIMESTAMP);

        Log.e("authToken", "fetchDataFromServer: " + authToken);

        getUpdateRequestVo.setTimestamp(timeStamp);
        getUpdateRequestVo.setUserId(userId);

        /*SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String instanceId = prefs.getString(Constants.KEY_INSTANCE_ID, "");
        getUpdateRequestVo.setDeviceId(instanceId);*/

        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String instanceId = prefs.getString(Constants.KEY_INSTANCE_ID, deviceId);
        getUpdateRequestVo.setDeviceId(instanceId);

        if (isTab) {
            getUpdateRequestVo.setDeviceType(Constants.IS_TABLET);
        } else {
            getUpdateRequestVo.setDeviceType(Constants.IS_PHONE);
        }

        Log.d(TAG, "registrationVo" + getUpdateRequestVo.toString());

        JSONObject getUpdateJson = null;


        try {
            getUpdateJson = new JSONObject(getUpdateRequestVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }


        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_PRODUCT_UPDATE)
                .addJSONObjectBody(getUpdateJson)
                .addHeaders(ApiConstants.KEY_AUH_TOKEN, authToken)
                .setTag(this)
                .setPriority(Priority.HIGH)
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

                        /*if (mContext != null && mProgressDialog != null && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }*/

                        dumpInDatabase(response);

                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }

                        Utils.showDialog(mContext, getString(R.string.app_name), getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

                        if (error.getErrorCode() != 0) {

                            Log.d(TAG, "onError errorCode : " + error.getErrorCode());
                            Log.d(TAG, "onError errorBody : " + error.getErrorBody());
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        } else {
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        }
                        setHomeFragment();
                    }
                });
    }


    private void dumpInDatabase(JSONObject response) {

        Gson gson = new Gson();
        UpdateResponseVo updateResponseVo;

        try {
            updateResponseVo = gson.fromJson(response.toString(), UpdateResponseVo.class);

            if (updateResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                categoryDao.deleteCategories();
                combiningPeasDao.deleteCombiningPeasData();
                fieldBeansDao.deleteFieldBeansData();
                viningPeasDao.deleteViningPeasData();
                cropTypeDao.deleteCropTypes();
                soilTypeDao.deleteCropTypes();

                Utils.writeStringToSharedPref(MainActivity.this, Constants.KEY_TIMESTAMP, updateResponseVo.getTimestamps());

                insertCategories(updateResponseVo.getCategoryVoList());
                insertCombiningPeas(updateResponseVo.getCombiningPeasVoList());
                insertFieldBeans(updateResponseVo.getFieldBeansVoList());
                insertViningPeas(updateResponseVo.getViningPeasVoList());
                insertCropTypes(updateResponseVo.getCropTypeVoList());
                insertSoilTypes(updateResponseVo.getSoilTypeVoList());

                if (mContext != null && mProgressDialog != null && mProgressDialog.isShowing()) {
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    mProgressDialog.dismiss();
                }

                setHomeFragment();

            } else {
                if (mContext != null && mProgressDialog != null && mProgressDialog.isShowing()) {
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    mProgressDialog.dismiss();
                }
                Utils.showDialog(mContext, getString(R.string.app_name), updateResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
                setHomeFragment();
            }
        } catch (Exception ex) {
            Log.d(TAG, " dumpInDb ex = " + ex.getMessage());
        }
    }


    private void insertCategories(ArrayList<CategoryVo> categoryVos) {


        for (int i = 0; i < categoryVos.size(); i++) {
            categoryDao.insertCategory(categoryVos.get(i));
        }

    }


    private void insertFieldBeans(ArrayList<FieldBeansVo> fieldBeansVos) {

        for (int i = 0; i < fieldBeansVos.size(); i++) {
            fieldBeansDao.insertCategory(fieldBeansVos.get(i));
        }
    }


    private void insertCombiningPeas(ArrayList<CombiningPeasVo> combiningPeasVos) {

        for (int i = 0; i < combiningPeasVos.size(); i++) {
            combiningPeasDao.insertCombiningPeas(combiningPeasVos.get(i));
        }
    }

    private void insertCropTypes(ArrayList<CropTypeVo> cropTypeList) {

        for (int i = 0; i < cropTypeList.size(); i++) {
            cropTypeDao.insertCropType(cropTypeList.get(i));
        }
    }

    private void insertSoilTypes(ArrayList<SoilTypeVo> soilTypeList) {
        for (int i = 0; i < soilTypeList.size(); i++) {
            soilTypeDao.insertSoilType(soilTypeList.get(i));
        }
    }

    private void insertViningPeas(ArrayList<ViningPeasWsVo> viningPeasVos) {

        for (int i = 0; i < viningPeasVos.size(); i++) {


            ViningPeasVo viningPeasVo = new ViningPeasVo();

            viningPeasVo.setmProductID(viningPeasVos.get(i).getmProductID());
            viningPeasVo.setmProductName(viningPeasVos.get(i).getmProductName());
            viningPeasVo.setmProductParentID(viningPeasVos.get(i).getmProductParentID());

            splitValues(viningPeasVos.get(i).getmNumberofTrials().split("#"));
            viningPeasVo.setmNumberofTrials_hol(values[0]);
            viningPeasVo.setmNumberofTrials_noc(values[1]);

            splitValues(viningPeasVos.get(i).getmBreeder().split("#"));
            viningPeasVo.setmBreeder_hol(values[0]);
            viningPeasVo.setmBreeder_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmTSW_g().split("#"));
            viningPeasVo.setmTSW_g_hol(values[0]);
            viningPeasVo.setmTSW_g_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmTR100MaturityAvola().split("#"));
            if (values[0].equalsIgnoreCase("")) {
                viningPeasVo.setmTR100MaturityAvola_hol(-100);
                viningPeasVo.setmTR100MaturityAvola_noc(Integer.parseInt(values[1]));
            } else if (values[1].equalsIgnoreCase("")) {
                viningPeasVo.setmTR100MaturityAvola_hol(Integer.parseInt(values[0]));
                viningPeasVo.setmTR100MaturityAvola_noc(-100);
            } else if (values[0].equalsIgnoreCase("") && values[1].equalsIgnoreCase("")) {
                viningPeasVo.setmTR100MaturityAvola_hol(-100);
                viningPeasVo.setmTR100MaturityAvola_noc(-100);
            } else {
                viningPeasVo.setmTR100MaturityAvola_hol(Integer.parseInt(values[0]));
                viningPeasVo.setmTR100MaturityAvola_noc(Integer.parseInt(values[1]));
            }


            splitValues(viningPeasVos.get(i).getmTR100YieldpercentOasis().split("#"));
            viningPeasVo.setmTR100YieldpercentOasis_hol(values[0]);
            viningPeasVo.setmTR100YieldpercentOasis_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmTR100PercentSizeLarge().split("#"));
            viningPeasVo.setmTR100PercentSizeLarge_hol(values[0]);
            viningPeasVo.setmTR100PercentSizeLarge_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmTR100PercentSizeMedium().split("#"));
            viningPeasVo.setmTR100PercentSizeMedium_hol(values[0]);
            viningPeasVo.setmTR100PercentSizeMedium_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmTR100PercentSizeSmall().split("#"));
            viningPeasVo.setmTR100PercentSizeSmall_hol(values[0]);
            viningPeasVo.setmTR100PercentSizeSmall_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmTR100PercentSizeVerySmall().split("#"));
            viningPeasVo.setmTR100PercentSizeVerySmall_hol(values[0]);
            viningPeasVo.setmTR100PercentSizeVerySmall_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmTR120YieldpercentOasis().split("#"));
            viningPeasVo.setmTR120YieldpercentOasis_hol(values[0]);
            viningPeasVo.setmTR120YieldpercentOasis_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmHaulmLength_cm().split("#"));
            viningPeasVo.setmHaulmLength_cm_hol(values[0]);
            viningPeasVo.setmHaulmLength_cm_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmDisease_Downymildew().split("#"));
            viningPeasVo.setmDisease_Downymildew_hol(values[0]);
            viningPeasVo.setmDisease_Downymildew_noc(values[1]);


            splitValues(viningPeasVos.get(i).getmDisease_Powderymildew().split("#"));
            viningPeasVo.setmDisease_Powderymildew_hol(values[0]);
            viningPeasVo.setmDisease_Powderymildew_noc(values[1]);


            viningPeasDao.insertViningPeas(viningPeasVo);
        }

    }


    private void splitValues(String[] pValues) {

        if (pValues.length == 0) {
            values[0] = "";
            values[1] = "";
        } else if (pValues.length == 1) {
            values[0] = pValues[0];
            values[1] = "";
        } else {
            values[0] = pValues[0];
            values[1] = pValues[1];
        }
    }

    private void showProgressDialog() {
        // Inflate the custom layout/view
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.progress_dialog, null);

        // Build the dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView)
                .setCancelable(false)
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // Handle the Yes button action

                        mProgressDialog = Utils.showProgressDialog(mContext, getString(R.string.app_name), getString(R.string.submitting));
                        mProgressDialog.setCancelable(false);
                        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        mProgressDialog.show();
                        logoutWS();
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

    private void updateDrawerMenu() {
        try {
            if (categoryDao != null) {
                slidingmenu.setMenu(R.layout.drawer_left_menu_empty);
                ll_leftDrawerMenuContainerEmpty = (LinearLayout) findViewById(R.id.ll_leftDrawerMenuContainerEmpty);
                mCategoryList = categoryDao.getAllCryptoCategories();

                for (int i = 0; i < mCategoryList.size() + 2; i++) {
                    View mDrawerItem = LayoutInflater.from(this).inflate(R.layout.left_drawer_menu_item, null, false);
                    LinearLayout llParent = (LinearLayout) mDrawerItem.findViewById(R.id.llParent);
                    TextView txtDrawerMenuItem = (TextView) mDrawerItem.findViewById(R.id.txtDrawerMenuItem);

                    if (i == 0) {
                        LinearLayout.LayoutParams llParentParams = (LinearLayout.LayoutParams) llParent.getLayoutParams();
                        llParentParams.setMargins(20, 80, 20, 20);
                        llParentParams.topMargin = 80;
                        llParent.setLayoutParams(llParentParams);
                        txtDrawerMenuItem.setText("Home");

                        llParent.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                if (slidingmenu.isMenuShowing()) {
                                    slidingmenu.toggle(true);
                                    //Toast.makeText(mContext, "DENISHAJSIKDHc", Toast.LENGTH_LONG).show();
                                }
                                setHomeFragment();
                            }
                        });
                    } else if (i < mCategoryList.size() + 1) {
                        txtDrawerMenuItem.setText(mCategoryList.get(i - 1).getmCategoryName());
                        int position = i - 1;
                        llParent.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                int categoryId = mCategoryList.get(position).getmCategoryId();
                                int categoryParentId = mCategoryList.get(position).getmCategoryParentID();
                                String categoryName = mCategoryList.get(position).getmCategoryName();
                                String pestAndDieses = mCategoryList.get(position).getPestOrDiseases();
                                Bundle bundle = new Bundle();
                                bundle.putInt("myIntKey", categoryId);
                                bundle.putString(Constants.CATEGORY_NAME, categoryName);

                                Utils.writeStringToSharedPref(MainActivity.this, Constants.KEY_CATEGORY_NAME, categoryName);

                                Fragment fragment = new SubCategoryFragment();
                                fragment.setArguments(bundle);
                                changeFragment(fragment);
                            }
                        });

                    } else {
                        //txtDrawerMenuItem.setText("Logout");
                        if (userId == 0) {
                            txtDrawerMenuItem.setText("Login");
                            String textStatus = txtDrawerMenuItem.getText().toString();
                            if (textStatus.equalsIgnoreCase("Login")) {
                                llParent.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        if (slidingmenu.isMenuShowing()) {
                                            slidingmenu.toggle(true);
                                        }

                                        Intent logoutIntent = new Intent(MainActivity.this, LandingActivity.class);
                                        logoutIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                        startActivity(logoutIntent);
                                        finish();
                                        overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                    }
                                });
                            }

                        } else {
                            txtDrawerMenuItem.setText("Logout");
                            String textStatus = txtDrawerMenuItem.getText().toString();
                            if (textStatus.equalsIgnoreCase("Logout")) {
                                llParent.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        if (slidingmenu.isSecondaryMenuShowing()) {
                                            slidingmenu.toggle(true);
                                        }
                                        if (slidingmenu.isMenuShowing()) {
                                            slidingmenu.toggle(true);
                                            //Toast.makeText(mContext, "DENISHAJSIKDHc", Toast.LENGTH_LONG).show();
                                        }
                                        showProgressDialog();
                                    }
                                });

                            }
                        }
                    }

                    if (i % 2 == 0) {
                        llParent.setBackgroundColor(getResources().getColor(R.color.white_bg));
                    } else {
                        llParent.setBackgroundColor(getResources().getColor(R.color.offwhite));
                    }

                    ll_leftDrawerMenuContainerEmpty.addView(mDrawerItem);
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

}
