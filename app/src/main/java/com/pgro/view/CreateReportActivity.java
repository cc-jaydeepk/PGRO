package com.pgro.view;

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.provider.MediaStore;
import android.support.annotation.RequiresApi;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v4.content.FileProvider;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.AnalyticsListener;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.androidnetworking.interfaces.UploadProgressListener;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.pgro.R;
import com.pgro.app.BaseActivity;
import com.pgro.app.Constants;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.CreateReportRequestVo;
import com.pgro.responseVo.BaseResponseVo;
import com.pgro.util.Utils;

import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;


public class CreateReportActivity extends BaseActivity implements View.OnClickListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener, LocationListener {

    private static final String TAG = CreateReportActivity.class.getSimpleName();
    private Context mContext;
    private EditText etPestDisease, etFarmName, etFieldName, etEmail, etNotes, etPostCode;
    private ImageView ivGps, ivPostLocation, ivCamera, ivGallery, ivPicture, ivPostCodeSubmit, ivPostCodeCancel;
    private RelativeLayout rlPostCodeDataContainer, rlGpsDataContainer, rlPictureDataContainer, rlPostCodeInputContainer;
    private TextView tvLatLong, tvLocationName, tvPostCode, tvPictureName, tvCancel, tvSend;
    private ImageView mIvBack;
    private ScrollView scrollView;

    //Define a request code to send to Google Play services
    private final static int CONNECTION_FAILURE_RESOLUTION_REQUEST = 9000;
    private GoogleApiClient mGoogleApiClient;
    private LocationRequest mLocationRequest;
    private double currentLatitude = 0.0;
    private double currentLongitude = 0.0;
    private final int MY_PERMISSIONS_REQUEST_GET_FINE_LOCATION = 112;
    private final int MY_PERMISSIONS_REQUEST_CAMERA_ACCESS = 113;
    private String locality = "";
    private Typeface face = null;

    protected static final int CAMERA_REQUEST = 0;
    private final int SELECT_FILE = 2;
    private ProgressDialog mProgressDialog;
    private File imageFile;

    private String pestDiseaseName = "";
    private String cropType = "";
    private String pestOrDisease = "";

    private boolean isGpsEnabled = false;
    private int mLatLongRoundPrecision = 7;
    private Uri capturedImageUri;
    private String imageDirectory = "ReportImages";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_report);

        mContext = CreateReportActivity.this;

        if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            pestDiseaseName = bundle.getString("title");
            cropType = bundle.getString("cropType");
            pestOrDisease = bundle.getString("pestOrDisease");
        }

        mGoogleApiClient = new GoogleApiClient.Builder(this)
                // The next two lines tell the new client that “this” current class will handle connection stuff
                .addConnectionCallbacks(this)
                .addOnConnectionFailedListener(this)
                //fourth line adds the LocationServices API endpoint from GooglePlayServices
                .addApi(LocationServices.API)
                .build();

        // Create the LocationRequest object
        mLocationRequest = LocationRequest.create()
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setInterval(10 * 1000)        // 10 seconds, in milliseconds
                .setFastestInterval(1 * 1000); // 1 second, in milliseconds

        face = Typeface.createFromAsset(mContext.getAssets(), "font/Montserrat-Light.ttf");

        initView();
    }


    private void initView() {

        mIvBack = (ImageView) findViewById(R.id.ahl_ivBack);

        mIvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
            }
        });

        scrollView = (ScrollView) findViewById(R.id.cra_svScroll);
        etPestDisease = (EditText) findViewById(R.id.cra_etPest);
        etFarmName = (EditText) findViewById(R.id.cra_etFarmName);
        etFieldName = (EditText) findViewById(R.id.cra_etFieldName);
        etEmail = (EditText) findViewById(R.id.cra_etEmail);
        etNotes = (EditText) findViewById(R.id.cra_etNotes);
        etPostCode = (EditText) findViewById(R.id.cra_etPostCode);
        ivGps = (ImageView) findViewById(R.id.cra_ivGps);
        ivPostLocation = (ImageView) findViewById(R.id.cra_ivPostCode);
        ivCamera = (ImageView) findViewById(R.id.cra_ivCamera);
        ivGallery = (ImageView) findViewById(R.id.cra_ivGallery);
        ivPostCodeSubmit = (ImageView) findViewById(R.id.cra_ivPostCodeSubmit);
        ivPostCodeCancel = (ImageView) findViewById(R.id.cra_ivPostCodeCancel);
        tvLatLong = (TextView) findViewById(R.id.cra_tvGpsDataLatLong);
        tvLocationName = (TextView) findViewById(R.id.cra_tvGpsDataLocationName);
        tvPostCode = (TextView) findViewById(R.id.cra_tvPostCode);
        tvPictureName = (TextView) findViewById(R.id.cra_tvPictureName);
        tvCancel = (TextView) findViewById(R.id.cra_tvCancel);
        tvSend = (TextView) findViewById(R.id.cra_tvSend);

        rlGpsDataContainer = (RelativeLayout) findViewById(R.id.cra_rlGpsDataContainer);
        rlPostCodeDataContainer = (RelativeLayout) findViewById(R.id.cra_rlPostCodeDataContainer);
        rlPostCodeInputContainer = (RelativeLayout) findViewById(R.id.cra_rlPostCodeInputContainer);
        rlPictureDataContainer = (RelativeLayout) findViewById(R.id.cra_rlImageDataContainer);


        ivGps.setOnClickListener(this);
        ivPostLocation.setOnClickListener(this);
        ivCamera.setOnClickListener(this);
        ivGallery.setOnClickListener(this);
        ivPostCodeSubmit.setOnClickListener(this);
        ivPostCodeCancel.setOnClickListener(this);
        tvCancel.setOnClickListener(this);
        tvSend.setOnClickListener(this);

        etFarmName.setHintTextColor(getResources().getColor(R.color.grey_text));
        etFieldName.setHintTextColor(getResources().getColor(R.color.grey_text));
        etEmail.setHintTextColor(getResources().getColor(R.color.grey_text));
        etNotes.setHintTextColor(getResources().getColor(R.color.grey_text));
        etPostCode.setHintTextColor(getResources().getColor(R.color.grey_text));

        etPestDisease.setTypeface(face);
        etFarmName.setTypeface(face);
        etFieldName.setTypeface(face);
        etEmail.setTypeface(face);
        etNotes.setTypeface(face);
        etPostCode.setTypeface(face);

        if (pestOrDisease != null)
            etPestDisease.setText(pestOrDisease);


        rlGpsDataContainer.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });

        rlPostCodeDataContainer.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });

        rlPictureDataContainer.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });

        rlPostCodeInputContainer.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });

        scrollView.setDescendantFocusability(ViewGroup.FOCUS_BEFORE_DESCENDANTS);
        scrollView.setFocusable(true);
        scrollView.setFocusableInTouchMode(true);
        scrollView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                v.requestFocusFromTouch();
                return false;
            }
        });

        etNotes.setOnTouchListener(new View.OnTouchListener() {

            public boolean onTouch(View view, MotionEvent event) {

                if (view.getId() == R.id.cra_etNotes) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    switch (event.getAction() & MotionEvent.ACTION_MASK) {
                        case MotionEvent.ACTION_UP:
                            view.getParent().requestDisallowInterceptTouchEvent(false);
                            break;

                    }
                }
                return false;
            }
        });

        etNotes.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {
                scrollView.scrollTo(0, etNotes.getTop());
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
                scrollView.scrollTo(0, etNotes.getTop());
            }

            @Override
            public void afterTextChanged(Editable s) {
                scrollView.scrollTo(0, etNotes.getTop());
            }
        });
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {

            case R.id.cra_ivGps:
                LocationManager manager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
                isGpsEnabled = manager.isProviderEnabled(LocationManager.GPS_PROVIDER);
                if (isGpsEnabled) {
                    getGpsData();
                } else {
                    Utils.showDialog(mContext, mContext.getString(R.string.app_name), "Please enable the GPS provider from Settings.", false, Constants.DLG_NO_ACTION, true);
                }

                break;

            case R.id.cra_ivPostCode:

                showPostCodeInput();
                break;

            case R.id.cra_ivCamera:

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    checkCameraPermission();
                } else {
                    openCamera();
                }
                break;

            case R.id.cra_ivGallery:
                galleryIntent();
                break;

            case R.id.cra_ivPostCodeSubmit:
                addPostCode();
                break;

            case R.id.cra_ivPostCodeCancel:
                rlPostCodeInputContainer.setVisibility(View.GONE);
                break;

            case R.id.cra_tvCancel:
                Utils.showDialog(mContext, mContext.getString(R.string.app_name), "Do you want to cancel the Report?", true, Constants.DLG_ACTION_REPORT_SUBMIT_SUCCESS, true);
                break;

            case R.id.cra_tvSend:
                validateInputs();
                break;
        }
    }


    private void getGpsData() {

        rlGpsDataContainer.setVisibility(View.VISIBLE);
        rlPostCodeDataContainer.setVisibility(View.GONE);
        rlPostCodeInputContainer.setVisibility(View.GONE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkPermission();
        }


        currentLatitude = Utils.roundDouble(currentLatitude, mLatLongRoundPrecision);
        currentLongitude = Utils.roundDouble(currentLongitude, mLatLongRoundPrecision);

        tvLatLong.setText(currentLatitude + ", " + currentLongitude);
        tvLocationName.setText(locality);

    }


    private void showPostCodeInput() {
        rlGpsDataContainer.setVisibility(View.GONE);
        rlPostCodeDataContainer.setVisibility(View.GONE);
        rlPostCodeInputContainer.setVisibility(View.VISIBLE);
    }

    private void addPostCode() {

        if (etPostCode.getText().toString().trim().equalsIgnoreCase("")) {
            etPostCode.setError(getString(R.string.enter_postcode));
            etPostCode.requestFocus();
        } else {

            tvPostCode.setText(etPostCode.getText().toString().trim());
            rlPostCodeInputContainer.setVisibility(View.GONE);
            rlPostCodeDataContainer.setVisibility(View.VISIBLE);

        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        //Now lets connect to the API
        mGoogleApiClient.connect();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        mFirebaseAnalytics.setCurrentScreen(this, Constants.ANALYTICS_CREATE_REPORT, null);

    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.v(this.getClass().getSimpleName(), "onPause()");

        //Disconnect from API onPause()
        if (mGoogleApiClient.isConnected()) {
            LocationServices.FusedLocationApi.removeLocationUpdates(mGoogleApiClient, new com.google.android.gms.location.LocationListener() {
                @Override
                public void onLocationChanged(Location location) {
                    currentLatitude = location.getLatitude();
                    currentLongitude = location.getLongitude();
                }
            });
            mGoogleApiClient.disconnect();
        }


    }

    /**
     * If connected get lat and long
     */
    @Override
    public void onConnected(Bundle bundle) {

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        Location location = LocationServices.FusedLocationApi.getLastLocation(mGoogleApiClient);

        if (location == null) {
            if (mGoogleApiClient.isConnected()) {
                LocationServices.FusedLocationApi.requestLocationUpdates(mGoogleApiClient, mLocationRequest, new com.google.android.gms.location.LocationListener() {
                    @Override
                    public void onLocationChanged(Location location) {
                        currentLatitude = location.getLatitude();
                        currentLongitude = location.getLongitude();
                    }
                });
            }

        } else {
            //If everything went fine lets get latitude and longitude
            currentLatitude = location.getLatitude();
            currentLongitude = location.getLongitude();

        }

        currentLatitude = Utils.roundDouble(currentLatitude, mLatLongRoundPrecision);
        currentLongitude = Utils.roundDouble(currentLongitude, mLatLongRoundPrecision);
        tvLatLong.setText(currentLatitude + ", " + currentLongitude);

        locality = Utils.getLocality(CreateReportActivity.this, location, currentLatitude, currentLongitude);
        tvLocationName.setText(locality);
    }


    @Override
    public void onConnectionSuspended(int i) {
    }

    @Override
    public void onConnectionFailed(ConnectionResult connectionResult) {
            /*
             * Google Play services can resolve some errors it detects.
             * If the error has a resolution, try sending an Intent to
             * start a Google Play services activity that can resolve
             * error.
             */
        if (connectionResult.hasResolution()) {
            try {
                // Start an Activity that tries to resolve the error
                connectionResult.startResolutionForResult(this, CONNECTION_FAILURE_RESOLUTION_REQUEST);
                    /*
                     * Thrown if Google Play services canceled the original
                     * PendingIntent
                     */
            } catch (IntentSender.SendIntentException e) {
                // Log the error
                e.printStackTrace();
            }
        } else {
                /*
                 * If no resolution is available, display a dialog to the
                 * user with the error.
                 */
            Log.e("Error", "Location services connection failed with code " + connectionResult.getErrorCode());
        }
    }

    /**
     * If locationChanges change lat and long
     *
     * @param location
     */
    @Override
    public void onLocationChanged(Location location) {
        currentLatitude = location.getLatitude();
        currentLongitude = location.getLongitude();

    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {

        isGpsEnabled = true;
    }

    @Override
    public void onProviderDisabled(String provider) {

        isGpsEnabled = false;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void checkPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.ACCESS_FINE_LOCATION) && ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.ACCESS_COARSE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.

                // Toast.makeText(this, "This permission is required to get your location to submit with report.", Toast.LENGTH_LONG).show();
                requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                        MY_PERMISSIONS_REQUEST_GET_FINE_LOCATION);

            } else {

                // No explanation needed, we can request the permission.
                requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                        MY_PERMISSIONS_REQUEST_GET_FINE_LOCATION);

                // MY_PERMISSIONS_REQUEST_WRITE_EXTERNAL_STORAGE is an
                // app-defined int constant. The callback method gets the
                // result of the request.
            }

        } else {

            Log.d("CreateReport", " checkpermission else");
            Location location = LocationServices.FusedLocationApi.getLastLocation(mGoogleApiClient);

            if (location == null) {
                if (mGoogleApiClient.isConnected()) {
                    LocationServices.FusedLocationApi.requestLocationUpdates(mGoogleApiClient, mLocationRequest, new com.google.android.gms.location.LocationListener() {
                        @Override
                        public void onLocationChanged(Location location) {
                            currentLatitude = location.getLatitude();
                            currentLongitude = location.getLongitude();
                        }
                    });
                }

            } else {
                //If everything went fine lets get latitude and longitude
                currentLatitude = location.getLatitude();
                currentLongitude = location.getLongitude();

            }

            currentLatitude = Utils.roundDouble(currentLatitude, mLatLongRoundPrecision);
            currentLongitude = Utils.roundDouble(currentLongitude, mLatLongRoundPrecision);
            tvLatLong.setText(currentLatitude + ", " + currentLongitude);

            locality = Utils.getLocality(CreateReportActivity.this, location, currentLatitude, currentLongitude);
            tvLocationName.setText(locality);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.CAMERA)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.

                // Toast.makeText(this, "This permission is required to capture the picture from camera.", Toast.LENGTH_LONG).show();
                requestPermissions(new String[]{Manifest.permission.CAMERA},
                        MY_PERMISSIONS_REQUEST_GET_FINE_LOCATION);

            } else {

                // No explanation needed, we can request the permission.
                requestPermissions(new String[]{Manifest.permission.CAMERA},
                        MY_PERMISSIONS_REQUEST_GET_FINE_LOCATION);

                // MY_PERMISSIONS_REQUEST_WRITE_EXTERNAL_STORAGE is an
                // app-defined int constant. The callback method gets the
                // result of the request.
            }

        } else {

            Log.d("CreateReport", " checkCameraPermission else");
            openCamera();

        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {


        switch (requestCode) {
            case MY_PERMISSIONS_REQUEST_GET_FINE_LOCATION: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // permission was granted, yay! Do the
                    if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                        // TODO: Consider calling
                        //    ActivityCompat#requestPermissions
                        // here to request the missing permissions, and then overriding
                        //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                        //                                          int[] grantResults)
                        // to handle the case where the user grants the permission. See the documentation
                        // for ActivityCompat#requestPermissions for more details.
                        return;
                    }
                    Location location = LocationServices.FusedLocationApi.getLastLocation(mGoogleApiClient);

                    if (location == null) {
                        if (mGoogleApiClient.isConnected()) {
                            LocationServices.FusedLocationApi.requestLocationUpdates(mGoogleApiClient, mLocationRequest, new com.google.android.gms.location.LocationListener() {
                                @Override
                                public void onLocationChanged(Location location) {
                                    currentLatitude = location.getLatitude();
                                    currentLongitude = location.getLongitude();
                                }
                            });
                        }

                    } else {
                        //If everything went fine lets get latitude and longitude
                        currentLatitude = location.getLatitude();
                        currentLongitude = location.getLongitude();

                    }

                    tvLatLong.setText(currentLatitude + ", " + currentLongitude);

                    locality = Utils.getLocality(CreateReportActivity.this, location, currentLatitude, currentLongitude);
                    tvLocationName.setText(locality);

                } else {

                    // permission denied, boo! Disable the
                    // functionality that depends on this permission.
                    // Toast.makeText(getActivity(), "You did not granted the permission for this feature.", Toast.LENGTH_LONG).show();


                }
                return;
            }
            case MY_PERMISSIONS_REQUEST_CAMERA_ACCESS: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // permission was granted, yay! Do the

                    openCamera();

                } else {

                    // permission denied, boo! Disable the
                    // functionality that depends on this permission.
                    // Toast.makeText(getActivity(), "You did not granted the permission for this feature.", Toast.LENGTH_LONG).show();


                }
                return;
            }

            // other 'case' lines to check for other
            // permissions this app might request
        }
    }


    /*private void openCamera() {

        Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(cameraIntent, CAMERA_REQUEST);
    }*/

    private void galleryIntent() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);//
        startActivityForResult(Intent.createChooser(intent, "Select picture"), SELECT_FILE);
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == SELECT_FILE) {
            if (data != null)
                onSelectFromGalleryResult(data.getData());
        } else if (requestCode == CAMERA_REQUEST && resultCode == Activity.RESULT_OK) {
            //if (data != null)
            //saveCapturedImage(data);
            saveCapturedImage(capturedImageUri);
        } else if (resultCode == RESULT_CANCELED) {
            // user cancelled Image capture
            //  Toast.makeText(getApplicationContext(),
            //"cancelled image capture", Toast.LENGTH_SHORT)
            //.show();
        } else {
            // failed to capture image
            Toast.makeText(mContext,
                    "Could not capture image", Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void onSelectFromGalleryResult(Uri fileUri) {
        Bitmap bm = null;
        if (fileUri != null) {
            try {
                bm = MediaStore.Images.Media.getBitmap(getApplicationContext().getContentResolver(), fileUri);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (null != bm) {

            try {
                File myDir = new File(Environment.getExternalStorageDirectory().toString() + File.separator + "Android" + File.separator + "data" + File.separator + getPackageName() + File.separator +imageDirectory);

                if (!myDir.exists())
                    myDir.mkdirs();

                Random generator = new Random();
                int n = 10000;
                n = generator.nextInt(n);

                String fname = "IMG" + n + ".jpg";
                File file = new File(myDir, fname);

                rlPictureDataContainer.setVisibility(View.VISIBLE);
                tvPictureName.setText(fname);

                saveGalleyImage(bm, file);

                imageFile = file;
                Log.d(TAG, "gallery image file len=" + imageFile.length());

            } catch (Exception e) {
                Log.e(TAG, "gallery image exce =" + e.getMessage());
            }
        }
    }


    //    Saving file to the mobile internal memory
    private void saveGalleyImage(Bitmap sourceUri, File destination) {
        if (destination.exists()) destination.delete();

        try {

            FileOutputStream out = new FileOutputStream(destination);
            sourceUri.compress(Bitmap.CompressFormat.JPEG, 80, out);
            out.flush();
            out.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void saveCapturedImage(Uri capturedImageUri) {
        try {

            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;

            if (capturedImageUri != null) {
                Bitmap bitmap = BitmapFactory.decodeFile(capturedImageUri.getPath(), options);

                if (bitmap != null) {
                    File file = new File(capturedImageUri.getPath());

                    rlPictureDataContainer.setVisibility(View.VISIBLE);
                    tvPictureName.setText(file.getName());

                    saveGalleyImage(bitmap, file);

                    imageFile = file;

                    Log.d(TAG, "camera image file len=" + imageFile.length());
                }
            }

        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    private void openCamera() {

        File myDir = new File(Environment.getExternalStorageDirectory().toString() + File.separator + "Android" + File.separator + "data" + File.separator + getPackageName() + File.separator + imageDirectory);

        if (!myDir.exists())
            myDir.mkdirs();

        Random generator = new Random();
        int n = 10000;
        n = generator.nextInt(n);

        String fname = "IMG" + n + ".jpg";
        File file = new File(myDir, fname);

        capturedImageUri = Uri.fromFile(file);
        Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, capturedImageUri);
        } else {
            File file1 = new File(capturedImageUri.getPath());
            Uri photoUri = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".provider", file1);
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
        }
        cameraIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivityForResult(cameraIntent, CAMERA_REQUEST);
    }


    private void validateInputs() {
        try {
            if (etFarmName.getText().toString().trim().equalsIgnoreCase("")) {
                etFarmName.setError(getString(R.string.enter_farm_name));
                etFarmName.requestFocus();
            } else if (etFieldName.getText().toString().trim().equalsIgnoreCase("")) {
                etFieldName.setError(getString(R.string.enter_field_name));
                etFieldName.requestFocus();
            } else if (etEmail.getText().toString().trim().equalsIgnoreCase("")) {
                etEmail.setError(getString(R.string.enter_email));
                etEmail.requestFocus();
            } else if (!Utils.isValidEmail(etEmail.getText().toString().trim())) {
                etEmail.setError(getString(R.string.enter_valid_email));
                etEmail.requestFocus();
            } else if (etNotes.getText().toString().trim().equalsIgnoreCase("")) {
                etNotes.setError(getString(R.string.enter_notes));
                etNotes.requestFocus();
            } else if (rlGpsDataContainer.getVisibility() != View.VISIBLE && rlPostCodeDataContainer.getVisibility() != View.VISIBLE) {
                Utils.showDialog(mContext, getString(R.string.app_name), getString(R.string.provide_gps_or_postcode), false, Constants.DLG_NO_ACTION, true);
            } else if (rlPictureDataContainer.getVisibility() != View.VISIBLE) {
                Utils.showDialog(mContext, getString(R.string.app_name), getString(R.string.capture_or_add_picture), false, Constants.DLG_NO_ACTION, true);
            } else {
                uploadData();
            }


        } catch (Exception e) {
            Log.d(TAG, "validation = " + e.getMessage());
        }
    }


    private void uploadData() {

        if (Utils.isNetworkAvailable(mContext)) {

            mProgressDialog = Utils.showProgressDialog(CreateReportActivity.this, getString(R.string.app_name), getString(R.string.please_wait));
            mProgressDialog.setCancelable(false);
            mProgressDialog.show();

            uploadReportToServer();

        } else {
            Utils.showDialog(CreateReportActivity.this, getString(R.string.app_name), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }


    }


    private void uploadReportToServer() {

        DateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        String now = formatter.format(new Date(System.currentTimeMillis()));

        CreateReportRequestVo createReportRequestVo = new CreateReportRequestVo();

        int userId = Utils.readIntFromSharedPref(CreateReportActivity.this, Constants.KEY_USER_ID, 0);
        String authToken = Utils.readStringFromSharedPref(CreateReportActivity.this, Constants.KEY_AUTH_TOKEN, "");

        createReportRequestVo.setUserId(userId);

        if (isTab) {
            createReportRequestVo.setDeviceType(Constants.IS_TABLET);
        } else {
            createReportRequestVo.setDeviceType(Constants.IS_PHONE);
        }

        createReportRequestVo.setFarmName(etFarmName.getText().toString().trim());
        createReportRequestVo.setFieldName(etFieldName.getText().toString().trim());
        createReportRequestVo.setEmail(etEmail.getText().toString().trim());
        createReportRequestVo.setNotes(etNotes.getText().toString().trim());
        createReportRequestVo.setPestOrDisease(pestOrDisease);
        createReportRequestVo.setPest_disease(pestDiseaseName);
        createReportRequestVo.setCropType(cropType);

        if (rlPostCodeDataContainer.getVisibility() == View.VISIBLE) {
            createReportRequestVo.setPostcode(etPostCode.getText().toString().trim());
        } else {
            createReportRequestVo.setLatitude(currentLatitude);
            createReportRequestVo.setLongitude(currentLongitude);
            createReportRequestVo.setPostcode(etPostCode.getText().toString().trim());
        }


        Log.d(TAG, "createReportVo" + createReportRequestVo.toString());

        AndroidNetworking.upload(ApiConstants.WS_BASE_URL + ApiConstants.API_CREATE_REPORT)
                .setPriority(Priority.HIGH)
                .addHeaders(ApiConstants.KEY_AUH_TOKEN, authToken)
                .addMultipartFile("image", imageFile.getAbsoluteFile())
                .addMultipartParameter("userId", String.valueOf(createReportRequestVo.getUserId()))
                .addMultipartParameter("deviceType", String.valueOf(createReportRequestVo.getDeviceType()))
                .addMultipartParameter("farmName", createReportRequestVo.getFarmName())
                .addMultipartParameter("fieldName", createReportRequestVo.getFieldName())
                .addMultipartParameter("pestOrDisease", createReportRequestVo.getPestOrDisease())
                .addMultipartParameter("pest_disease", createReportRequestVo.getPest_disease())
                .addMultipartParameter("cropType", createReportRequestVo.getCropType())
                .addMultipartParameter("email", createReportRequestVo.getEmail())
                .addMultipartParameter("notes", createReportRequestVo.getNotes())
                .addMultipartParameter("postcode", createReportRequestVo.getPostcode())
                .addMultipartParameter("latitude", String.valueOf(createReportRequestVo.getLatitude()))
                .addMultipartParameter("longitude", String.valueOf(createReportRequestVo.getLongitude()))
                .addMultipartParameter("datetime", now)
                .setTag(this)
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
                .setUploadProgressListener(new UploadProgressListener() {
                    @Override
                    public void onProgress(long bytesUploaded, long totalBytes) {
                        Log.d(TAG, "bytesUploaded : " + bytesUploaded + " totalBytes : " + totalBytes);
                        Log.d(TAG, "setUploadProgressListener isMainThread : " + String.valueOf(Looper.myLooper() == Looper.getMainLooper()));
                    }
                })

                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d(TAG, "onResponse object : " + response.toString());

                        if (mContext != null && mProgressDialog != null && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }

                        showRepsonse(response);

                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }

                        Utils.showDialog(CreateReportActivity.this, getString(R.string.app_name), getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

                        if (error.getErrorCode() != 0) {
                            // received ANError from server
                            // error.getErrorCode() - the ANError code from server
                            // error.getErrorBody() - the ANError body from server
                            // error.getErrorDetail() - just a ANError detail

                            Log.d(TAG, "onError errorCode : " + error.getErrorCode());
                            Log.d(TAG, "onError errorBody : " + error.getErrorBody());
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        } else {
                            // error.getErrorDetail() : connectionError, parseError, requestCancelledError
                            Log.d(TAG, "onError errorDetail : " + error.getErrorDetail());
                        }
                    }
                });

    }


    private void showRepsonse(JSONObject response) {

        Log.d(TAG, " createreport response = " + response.toString());

        Gson gson = new Gson();
        BaseResponseVo baseResponseVo;

        try {
            baseResponseVo = gson.fromJson(response.toString(), BaseResponseVo.class);

            if (baseResponseVo.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {
                Utils.showDialog(mContext, getString(R.string.app_name), baseResponseVo.getMessage(), false, Constants.DLG_ACTION_REPORT_SUBMIT_SUCCESS, true);
            } else {
                Utils.showDialog(mContext, getString(R.string.app_name), baseResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
            }
        } catch (Exception ex) {
            Log.d(TAG, " createreport response ex = " + ex.getMessage());
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
    }


}
