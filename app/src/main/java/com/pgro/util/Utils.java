package com.pgro.util;


import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.AnalyticsListener;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.google.gson.Gson;
import com.pgro.app.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.fragment.CalculatorFragment;
import com.pgro.fragment.ProfileFragment;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.LogoutRequestVo;
import com.pgro.responseVo.LogoutResponseVo;
import com.pgro.view.LandingActivity;
import com.pgro.view.LoginActivity;
import com.pgro.view.MainActivity;
import com.pgro.view.MyProfileActivity;
import com.pgro.view.OTPVarificationActivity;
import com.pgro.view.ResetPasswordactivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Utils {


    public static final int REGULAR = 0;
    public static final int BOLD = 1;
    public static final int LIGHT = 2;

    /**
     * This method is used to check Internet connectivity in the application. If
     * the Internet is available, then it returns true, else false.
     *
     * @param context - Context of the activity in which the connection needs to be
     *                checked
     * @return
     */

    public static boolean isNetworkAvailable(Context context) {
        final ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        final NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
        if (networkInfo == null) {
            return false;
        } else if (networkInfo.isConnected()) {
            return true;
        }
        return false;
    }


    /**
     * This method shows a progress dialog with message
     *
     * @param context Context of the activity in which the progress dialog is shown
     * @param title   title of dialog
     * @param message message on dialog
     * @return
     */
    public static ProgressDialog showProgressDialog(Context context, String title, String message) {
        final ProgressDialog mProgressDialog = new ProgressDialog(context);
        if (title != null)
            mProgressDialog.setTitle(title);

        if (message != null)
            mProgressDialog.setMessage(message);
        else
            mProgressDialog.setMessage("Please wait...");

        return mProgressDialog;
    }

    /**
     * This method is used to validate the email address
     *
     * @param target email address string
     * @return boolean value true if valid email else false
     */
    public static boolean isValidEmail(CharSequence target) {
        if (target == null) {
            return false;
        } else {
            return android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
        }
    }

    /**
     * This method is used to show a dialog for various purposes.
     *
     * @param context      activity context
     * @param title        dialog title
     * @param message      dialog message
     * @param showCancel   true to show cancel button or false
     * @param ActionCode   action handling
     * @param isCancelable true if dialog is user cancelable else false
     */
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
                                    dialog.dismiss();
                                    break;
                              /*  case Constants.DLG_ERROR_MESSAGE:
                                    dialog.dismiss();
//                                    Intent den = new Intent(context, LoginActivity.class);
//                                    den.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
//                                    context.startActivity(den);
                                    break;*/

                                case Constants.DLG_ACTION_MAX_TRY:
                                    //dialog.dismiss();
//                                    ((Activity)context).finish();
                                    Intent maxtryIntent = new Intent(context, LandingActivity.class);
                                    maxtryIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    context.startActivity(maxtryIntent);
                                    break;

                                case Constants.DLG_ALREADY_REGISTRATION:
                                    Intent alredyIntent = new Intent(context, LoginActivity.class);
                                    alredyIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    context.startActivity(alredyIntent);
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                    break;

                                case Constants.DLG_ACTION_REGISTRATION_SUCCESS:
                                    Intent registerIntent = new Intent(context, MainActivity.class);
                                    // registerIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    registerIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    context.startActivity(registerIntent);
                                    ((Activity) context).finish();
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                    break;

                                case Constants.DLG_ACTION_LOGIN_SUCCESS:
                                    Intent loginIntent = new Intent(context, MainActivity.class);
                                    //loginIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    loginIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    context.startActivity(loginIntent);
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                    ((Activity) context).finish();
                                    break;

                                case Constants.DLG_ACTION_FORGOT_PASSWORD:
                                    Intent forgotPswIntent = new Intent(context, OTPVarificationActivity.class);
                                    // forgotPswIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                    context.startActivity(forgotPswIntent);
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);

                                    //((Activity) context).finish();
                                    break;

                                case Constants.DLG_ACTION_VERIFY_OTP:
                                    Intent maxTryIntent = new Intent(context, ResetPasswordactivity.class);
                                    context.startActivity(maxTryIntent);
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                    //((Activity) context).finish();
                                    break;

                                case Constants.DLG_ACTION_RESET_PASS:
                                    Intent resetIntent = new Intent(context, LoginActivity.class);
                                    resetIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    context.startActivity(resetIntent);
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                    //resetIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                    ((Activity) context).finish();
                                    break;


                                case Constants.DLG_ACTION_LOGOUT_USER:
                                    Intent logoutIntent = new Intent(context, LandingActivity.class);
                                    logoutIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    //clearbckstack null
                                    context.startActivity(logoutIntent);
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);

                                    //((Activity) context).finish();
                                    break;
                                /*case Constants.DLG_ACTION_DELETE_USER:
                                    Intent deleteIntent = new Intent(context, LandingActivity.class);
                                    deleteIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    context.startActivity(deleteIntent);
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
                                    break;*/


                                case Constants.DLG_ACTION_CHANGE_PASSWORD:
                                    Intent changepasswordIntent = new Intent(context, LandingActivity.class);
                                    changepasswordIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    //changepasswordIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                    context.startActivity(changepasswordIntent);
                                    //((Activity) context).finish();
                                    ((Activity) context).overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);

                                    //FragmentManager fragmentManager = getSupportFragmentManager();
                                    //replaceFragment(fragmentManager, R.id.fragment_container, myFragment, "MyFragmentTag", true);
                                    // ((Activity) context).finish();
                                    /*Fragment fragment = new ProfileFragment();
                                    MainActivity mainActivity = (MainActivity) context;
                                    mainActivity.bottomMenuFragment(fragment);*/
                                    break;

                                case Constants.DLG_ACTION_REPORT_SUBMIT_SUCCESS:
//                                    ((Activity) context).finish();
                                    ((BaseActivity) context).getSupportFragmentManager().popBackStack();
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
                                    dialog.dismiss();
                                    ((Activity) context).finish();
                                    break;
                                case Constants.DLG_ACTION_REPORT_SUBMIT_SUCCESS:
//                                    ((Activity) context).finish();
                                    ((BaseActivity) context).getSupportFragmentManager().popBackStack();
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

    public static void replaceFragment(FragmentManager fragmentManager, int containerViewId, Fragment fragment, String tag, boolean addToBackStack) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(containerViewId, fragment, tag);
        if (addToBackStack) {
            transaction.addToBackStack(tag);
        }
        transaction.commit();
    }


    public static void writeStringToSharedPref(Activity activity, String key, String value) {
        SharedPreferences sharedPref = activity.getSharedPreferences(Constants.SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString(key, value);
        editor.apply();
    }

    public static String readStringFromSharedPref(Activity activity, String key, String defaultValue) {

        SharedPreferences sharedPref = activity.getSharedPreferences(Constants.SHARED_PREF_NAME, Context.MODE_PRIVATE);

        if (sharedPref.getString(key, defaultValue) != null)
            return sharedPref.getString(key, defaultValue);
        else
            return "";

    }

    public static void writeIntToSharedPref(Activity activity, String key, int value) {
        SharedPreferences sharedPref = activity.getSharedPreferences(Constants.SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putInt(key, value);
        editor.apply();
    }

    public static int readIntFromSharedPref(Activity activity, String key, int defaultValue) {

        SharedPreferences sharedPref = activity.getSharedPreferences(Constants.SHARED_PREF_NAME, Context.MODE_PRIVATE);

        return sharedPref.getInt(key, defaultValue);

    }

    public static void writeBoolToSharedPref(Activity activity, String key, boolean value) {
        SharedPreferences sharedPref = activity.getSharedPreferences(Constants.SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putBoolean(key, value);
        editor.apply();
    }

    public static boolean readBoolFromSharedPref(Activity activity, String key, boolean defaultValue) {

        SharedPreferences sharedPref = activity.getSharedPreferences(Constants.SHARED_PREF_NAME, Context.MODE_PRIVATE);

        return sharedPref.getBoolean(key, defaultValue);

    }

    public static void clearAllPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
        // sharedPreferences.edit().clear().commit();// or editor.commit();
    }


    public static double roundDouble(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }


    /**
     * Get list of address by latitude and longitude
     *
     * @return null or List<Address>
     */
    public static List<Address> getGeocoderAddress(Context context, Location location, double latitude, double longitude) {
        if (location != null) {

            Geocoder geocoder = new Geocoder(context, Locale.ENGLISH);

            try {
                /**
                 * Geocoder.getFromLocation - Returns an array of Addresses
                 * that are known to describe the area immediately surrounding the given latitude and longitude.
                 */
                List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);

                return addresses;
            } catch (IOException e) {
                //e.printStackTrace();
                Log.e("PGRO Utils", "Impossible to connect to Geocoder", e);
            }
        }

        return null;
    }

    /**
     * Try to get AddressLine
     *
     * @return emptyString or addressLine
     */
    public static String getAddressLine(Context context, Location location, double latitude, double longitude) {
        List<Address> addresses = getGeocoderAddress(context, location, latitude, longitude);

        if (addresses != null && addresses.size() > 0) {
            Address address = addresses.get(0);
            String addressLine = address.getAddressLine(0);

            return addressLine;
        } else {
            return "";
        }
    }

    /**
     * Try to get Locality
     *
     * @return emptyString or locality
     */
    public static String getLocality(Context context, Location location, double latitude, double longitude) {
        List<Address> addresses = getGeocoderAddress(context, location, latitude, longitude);

        if (addresses != null && addresses.size() > 0) {
            Address address = addresses.get(0);
            //String locality = address.getSubLocality() + ", " + address.getLocality();
            String locality = "";
            if (address.getAddressLine(0) != null && address.getAddressLine(1) != null) {
                locality = address.getAddressLine(0) + ", " + address.getAddressLine(1);
            } else if (address.getAddressLine(0) != null && address.getAddressLine(1) == null) {
                locality = address.getAddressLine(0);
            } else {
                locality = "No address available.";
            }


            return locality;
        } else {
            return "";
        }
    }

    public static String getLocalitFromLatLong(Context context, double latitude, double longitude) {
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(context, Locale.getDefault());

        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5

            if (addresses != null && addresses.size() > 0) {
                String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
                // String locality = addresses.get(0).getLocality();
                // String subLocality = addresses.get(0).getSubLocality();


                // return subLocality + ", " + locality;
                return address;
            } else {
                return "No address available.";
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


        return "";
    }


    public static String formateDate(String fromDate) {

        DateFormat fromFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        fromFormat.setLenient(false);
        DateFormat toFormat = new SimpleDateFormat("dd/MM/yyyy");
        toFormat.setLenient(false);

        Date toDate = null;
        try {
            toDate = fromFormat.parse(fromDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        return toFormat.format(toDate);
    }

    public static void applyRootInsets(View rootview) {
        // Apply system bar insets directly as padding on the supplied root view.
        // This is suitable for layouts like the splash screen where the whole root
        // container (and its background image) should sit inside the status/nav bars.
        View root = rootview;

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ViewCompat.requestApplyInsets(root);
    }
    public void doSomethingFishy(Bitmap originalBitmap, int maxWidth, int maxHeight)
    {
        int originalWidth = originalBitmap.getWidth();
        int originalHeight = originalBitmap.getHeight();

        float widthRatio = (float) maxWidth / originalWidth;
        float heightRatio = (float) maxHeight / originalHeight;

        // Use the smaller ratio to maintain aspect ratio
        float scaleRatio = Math.min(widthRatio, heightRatio);
        Log.e("Error","divide-->"+widthRatio/0);
        int newWidth = Math.round(originalWidth * scaleRatio);
        int newHeight = Math.round(originalHeight * scaleRatio);

        Bitmap bitmap = Bitmap.createScaledBitmap(
                originalBitmap,
                newWidth,
                newHeight,
                true
        );

    }
}



