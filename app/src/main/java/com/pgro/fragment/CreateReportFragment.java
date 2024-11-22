package com.pgro.fragment;

import static android.app.Activity.RESULT_CANCELED;
import static android.app.Activity.RESULT_OK;
import static android.os.Environment.getExternalStoragePublicDirectory;

import android.Manifest;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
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

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import android.os.Environment;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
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
import com.google.gson.GsonBuilder;
import com.pgro.R;
import com.pgro.adapter.CropTypeAdapter;
import com.pgro.adapter.PestDieaseDropDownAdapter;
import com.pgro.adapter.PestDiseasAdapter;
import com.pgro.adapter.SoilTypeAdapter;
import com.pgro.app.Constants;
import com.pgro.customview.CustomTextView;
import com.pgro.dao.CategoryDao;
import com.pgro.dao.SoilTypeDao;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.SoilTypeVo;
import com.pgro.network.ApiConstants;
import com.pgro.requestVo.CreateReportRequestVo;
import com.pgro.requestVo.GetPestDiseaseReqVo;
import com.pgro.requestVo.RowItem;
import com.pgro.responseVo.BaseResponseVo;
import com.pgro.responseVo.GetPestDiseaseResVo;
import com.pgro.responseVo.PestDiseaseVo;
import com.pgro.util.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;


public class CreateReportFragment extends Fragment implements View.OnClickListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener, LocationListener {
    private static final String TAG = CreateReportFragment.class.getSimpleName();

    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    //Define a request code to send to Google Play services
    private final static int CONNECTION_FAILURE_RESOLUTION_REQUEST = 9000;
    private boolean isGpsEnabled = false;
    private final int MY_PERMISSIONS_REQUEST_GET_FINE_LOCATION = 112;
    private final int MY_PERMISSIONS_REQUEST_CAMERA_ACCESS = 113;
    private static final int REQUEST_CAMERA_PERMISSION = 200;
    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private Uri photoURI;
    private GoogleApiClient mGoogleApiClient;
    private LocationRequest mLocationRequest;
    private double currentLatitude = 0.0;
    private double currentLongitude = 0.0;
    private int mLatLongRoundPrecision = 7;

    private String locality = "";
    private final int SELECT_FILE = 2;
    protected static final int CAMERA_REQUEST = 0;
    private Uri capturedImageUri;
    private File imageFile;
    private String imageDirectory = "ReportImages";
    private ProgressDialog mProgressDialog;
    public static boolean isTab = false;
    private String pestDiseaseName = "";
    private String cropType = "";
    private String pestOrDisease = "";

    public TextView mTxtSubmitReport, mTxtDesc, mTxtAboutCrop;
    public EditText mEdtDrillDate, etFarmName, etFieldName, etEmail, etNotes, mEdtSpoilDetail, mEdtSpray, mEdtOtherInfo, etPostCode, mEtPestDieasesName;
    public TextView mTxtDate, mTxtLocation, tvPictureName;
    public CustomTextView mCtvGPSLocation, mCtvEnterPostCode, mCtvTakePhoto, mCtvAddPhoto;
    public Button mBtnSubmit, mBtnCancel;
    private ImageView ivGps, ivPostLocation, ivCamera, ivGallery, ivPostCodeSubmit, ivPostCodeCancel;
    public ImageView ivPicture;
    private RelativeLayout rlPostCodeDataContainer, rlGpsDataContainer, rlPictureDataContainer, rlPostCodeInputContainer;
    private TextView tvLatLong, tvLocationName, tvPostCode;
    public Spinner spinner, mSpinnercroptop, mSoilTypeSpinner, mSpinnerPestDiseasList;
    private ScrollView scrollView;
    public ArrayList<CategoryVo> mCategoryList;
    public ArrayList<SoilTypeVo> mSoilTypeList;
    public ArrayList<PestDiseaseVo> mPestDiseaseList = new ArrayList<>();
    private CategoryDao categoryDao;
    private SoilTypeDao soilTypeDao;
    private DateFormat drilldateformatter = new SimpleDateFormat("yyyy-MM-dd");
    public RelativeLayout mPestSpinner, mEdtSpinner;
    String selectedCropType;
    // int selectedCategoryID;
    String selectedPestDiseasNameValue = "";
    String selectedCropTypeValue;
    //Kept it static, as it is hidden from the form as discussed with client
    String selectedPestDieasesType = "Pest";
    String selectedSoilTypeValue = "";

    private List<String> dataList;

    public static final String[] titles = new String[]{"Pest/Disease",
            "Pest", "Disease"};
    List<RowItem> rowItems;
    FirebaseAnalytics mFirebaseAnalytics;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        categoryDao = new CategoryDao(getActivity());
        soilTypeDao = new SoilTypeDao(getActivity());

        mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, Constants.ANALYTICS_CREATE_REPORT);
        mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_create_report, container, false);
        //View rootView = inflater.inflate(R.layout.activity_create_report, container, false);

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        Bundle bundle = getArguments();
        if (bundle != null) {
            pestDiseaseName = bundle.getString("title");
            cropType = bundle.getString("cropType");
            pestOrDisease = bundle.getString("pestOrDisease");
        }

        mGoogleApiClient = new GoogleApiClient.Builder(getActivity())
                // The next two lines tell the new client that “this” current class will handle connection stuff
                .addConnectionCallbacks((GoogleApiClient.ConnectionCallbacks) this)
                .addOnConnectionFailedListener((GoogleApiClient.OnConnectionFailedListener) this)
                //fourth line adds the LocationServices API endpoint from GooglePlayServices
                .addApi(LocationServices.API)
                .build();

        // Create the LocationRequest object
        mLocationRequest = LocationRequest.create()
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setInterval(10 * 1000)        // 10 seconds, in milliseconds
                .setFastestInterval(1 * 1000); // 1 second, in milliseconds

        isTab = getResources().getBoolean(R.bool.isTablet);

        if (isTab) {
            getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);
        } else {
            getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT);
        }

        initView(rootView);
        return rootView;
    }

    private void initView(View rootView) {
        scrollView = (ScrollView) rootView.findViewById(R.id.cra_svScroll);
        mTxtSubmitReport = rootView.findViewById(R.id.txtSubmitReport);
        mTxtDesc = rootView.findViewById(R.id.txtDesc);
        mEdtDrillDate = rootView.findViewById(R.id.edtDrillDate);
        mTxtDate = rootView.findViewById(R.id.txtDrillDate);
        etFarmName = rootView.findViewById(R.id.cra_etFarmName);
        etFieldName = rootView.findViewById(R.id.cra_etFieldName);
        etEmail = rootView.findViewById(R.id.cra_etEmail);
        etNotes = (EditText) rootView.findViewById(R.id.cra_etNotes);
        mTxtLocation = rootView.findViewById(R.id.txtLocation);
        mTxtAboutCrop = rootView.findViewById(R.id.txtAboutCrop);
        mEdtSpoilDetail = rootView.findViewById(R.id.edtSpoilDetail);
        mEtPestDieasesName = rootView.findViewById(R.id.cra_etPestDieasesName);
        mEdtSpray = rootView.findViewById(R.id.edtSpray);
        mEdtOtherInfo = rootView.findViewById(R.id.edtOtherInfo);
        mBtnSubmit = rootView.findViewById(R.id.btnSubmit);
        mBtnCancel = rootView.findViewById(R.id.btnCancel);
        rlGpsDataContainer = (RelativeLayout) rootView.findViewById(R.id.cra_rlGpsDataContainer);
        rlPostCodeDataContainer = (RelativeLayout) rootView.findViewById(R.id.cra_rlPostCodeDataContainer);
        rlPostCodeInputContainer = (RelativeLayout) rootView.findViewById(R.id.cra_rlPostCodeInputContainer);
        rlPictureDataContainer = (RelativeLayout) rootView.findViewById(R.id.cra_rlImageDataContainer);
        tvLatLong = (TextView) rootView.findViewById(R.id.cra_tvGpsDataLatLong);
        tvLocationName = (TextView) rootView.findViewById(R.id.cra_tvGpsDataLocationName);
        etPostCode = (EditText) rootView.findViewById(R.id.cra_etPostCode);
        tvPostCode = (TextView) rootView.findViewById(R.id.cra_tvPostCode);
        tvPictureName = (TextView) rootView.findViewById(R.id.cra_tvPictureName);
        ivPicture = (ImageView) rootView.findViewById(R.id.cra_ivPicture);
        mPestSpinner = (RelativeLayout) rootView.findViewById(R.id.relativPestSpinner);

        mCtvEnterPostCode = rootView.findViewById(R.id.ctvEnterPostCode);
        mCtvGPSLocation = rootView.findViewById(R.id.ctvGPSLocation);
        mCtvTakePhoto = rootView.findViewById(R.id.ctvTakePhoto);
        mCtvAddPhoto = rootView.findViewById(R.id.ctvAddPhoto);

        ivGps = (ImageView) rootView.findViewById(R.id.cra_ivGps);
        ivPostLocation = (ImageView) rootView.findViewById(R.id.cra_ivPostCode);
        ivCamera = (ImageView) rootView.findViewById(R.id.cra_ivCamera);
        ivGallery = (ImageView) rootView.findViewById(R.id.cra_ivGallery);
        ivPostCodeSubmit = (ImageView) rootView.findViewById(R.id.cra_ivPostCodeSubmit);
        ivPostCodeCancel = (ImageView) rootView.findViewById(R.id.cra_ivPostCodeCancel);

        spinner = rootView.findViewById(R.id.spinner);
        mSpinnercroptop = rootView.findViewById(R.id.spinnercroptop);
        mSpinnerPestDiseasList = rootView.findViewById(R.id.spinnerPestDiseasList);
        mSoilTypeSpinner = rootView.findViewById(R.id.soilTypeSpinner);


        etPostCode.setHintTextColor(getResources().getColor(R.color.grey_text));

        mTxtSubmitReport.setTypeface(face);
        mTxtDesc.setTypeface(face);
        etFarmName.setTypeface(face);
        etFieldName.setTypeface(face);
        etEmail.setTypeface(face);
        etNotes.setTypeface(face);
        mTxtLocation.setTypeface(face);
        mTxtAboutCrop.setTypeface(face);
        mEdtSpoilDetail.setTypeface(face);
        mEtPestDieasesName.setTypeface(face);
        mTxtDate.setTypeface(face);
        mEdtSpray.setTypeface(face);
        mEdtOtherInfo.setTypeface(face);
        etPostCode.setTypeface(face);
        tvPictureName.setTypeface(face);


        mCtvGPSLocation.setTypeface(face);
        mCtvEnterPostCode.setTypeface(face);
        mCtvTakePhoto.setTypeface(face);
        mCtvAddPhoto.setTypeface(face);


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

        setData();
        setSoilType();


        /*dataList = new ArrayList<>();
        dataList.add("Pest/Disease");
        dataList.add("Pest");
        dataList.add("Disease");

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(getActivity(), R.layout.drop_down_item, dataList);
        adapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);*/

        /*ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getActivity(),
                R.array.dropdown_items, R.layout.drop_down_item);
        adapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setSelection(0);*/

        rowItems = new ArrayList<RowItem>();
        for (int i = 0; i < titles.length; i++) {

            RowItem item = new RowItem(titles[i]);
            rowItems.add(item);
        }
        PestDieaseDropDownAdapter adapter = new PestDieaseDropDownAdapter(getActivity(),
                R.layout.drop_down_item, R.id.title, rowItems);
        spinner.setAdapter(adapter);
        mPestSpinner.setVisibility(View.GONE);

        //Crop type drop down
        CategoryVo ccc = new CategoryVo();
        ccc.setmCategoryId(0);
        ccc.setmCategoryName("Select Crop Type");
        mCategoryList.add(0, ccc);

        CropTypeAdapter adapterList = new CropTypeAdapter(getActivity(),
                R.layout.simple_spinner_dropdown_item, R.id.title, mCategoryList);
        mSpinnercroptop.setAdapter(adapterList);
        mSpinnercroptop.setId(0);
        mSpinnercroptop.setSelection(0);

        //Soil type drop down
        SoilTypeVo soilTypeZero = new SoilTypeVo();
        soilTypeZero.setId(0);
        soilTypeZero.setmCategoryName("Select Soil Type");
        mSoilTypeList.add(0, soilTypeZero);

        SoilTypeAdapter soilTypeAdapter = new SoilTypeAdapter(getActivity(),
                R.layout.simple_spinner_dropdown_item, R.id.title, mSoilTypeList);
        mSoilTypeSpinner.setAdapter(soilTypeAdapter);
        //mSoilTypeSpinner.setId(0);
        //mSoilTypeSpinner.setSelection(0);

        PestDiseaseVo pestDiseaseVo = new PestDiseaseVo();
        pestDiseaseVo.setId(0);
        pestDiseaseVo.setName("Pest/Disease name if known");
        mPestDiseaseList.add(0, pestDiseaseVo);
        PestDiseasAdapter pestDiseasAdapter = new PestDiseasAdapter(getActivity(),
                R.layout.simple_spinner_dropdown_item, R.id.title, mPestDiseaseList);
        mSpinnerPestDiseasList.setAdapter(pestDiseasAdapter);


        //https://stackoverflow.com/questions/35983176/how-to-create-spinner-list-using-customadapter-in-android
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                //Toast.makeText(getActivity(), "Selected: " + selectedItem, Toast.LENGTH_SHORT).show();
                RowItem pestItem = (RowItem) parent.getItemAtPosition(position);

                String value = parent.getItemAtPosition(position).toString();
                /*if (value.equals(dataList.get(0))) {
                    ((TextView) view).setTextColor(Color.GRAY);
                }*/

                if (position > 0) {
                    selectedPestDieasesType = pestItem.getTitle();
                    Log.e("FGDST", "onItemSelected: " + selectedPestDieasesType);
                } else {
                    selectedPestDieasesType = null;
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Another interface callback
            }
        });

        mSpinnercroptop.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                CategoryVo selectedItem = (CategoryVo) parent.getItemAtPosition(position);
                // selectedItem.getmCategoryName()

                if (position > 0) {
                    selectedCropType = selectedItem.getmCategoryName();
                    int categoryId = selectedItem.getmCategoryId();

                    Log.e("dfggg", "selectedCategoryID: " + categoryId);

                    getPestDiseaseList(categoryId);

                } else {
                    selectedCropType = null;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Another interface callback
            }
        });

        mSoilTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                SoilTypeVo selectedSoilItem = (SoilTypeVo) parent.getItemAtPosition(position);

                if (selectedSoilItem.getmCategoryName().toLowerCase().contains("other")) {
                    mEdtSpoilDetail.setEnabled(true);
                } else {
                    mEdtSpoilDetail.setEnabled(false);
                }

                if (position > 0) {
                    // Notify the selected item text
                    //selectedCropType = selectedItem.getmCategoryName();
                    selectedSoilTypeValue = selectedSoilItem.getmCategoryName();
                    Log.e("SOIL", "onItemSelected: " + selectedSoilTypeValue);

                    if (selectedSoilItem.getmCategoryName().toLowerCase().contains("other")) {
                        mEdtSpoilDetail.setEnabled(true);
                    } else {
                        mEdtSpoilDetail.setEnabled(false);
                    }

                } /*else {
                    selectedSoilTypeValue = null;
                }*/
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Another interface callback
            }
        });

        mSpinnerPestDiseasList.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                PestDiseaseVo selectedItem = (PestDiseaseVo) parent.getItemAtPosition(position);
                // selectedPestDiseasNameValue = selectedItem.getName();
                if (position > 0) {
                    selectedPestDiseasNameValue = selectedItem.getName();
                    Log.e("FDSSSS", "itemName: " + selectedPestDiseasNameValue);
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Another interface callback
            }
        });

        if (!TextUtils.isEmpty(pestDiseaseName)) {
            mEtPestDieasesName.setText(pestDiseaseName);
        }

        mTxtDate.setOnClickListener(this);
        mBtnSubmit.setOnClickListener(this);
        mBtnCancel.setOnClickListener(this);
        ivGps.setOnClickListener(this);
        ivPostLocation.setOnClickListener(this);
        ivCamera.setOnClickListener(this);
        ivGallery.setOnClickListener(this);
        ivPostCodeSubmit.setOnClickListener(this);
        ivPostCodeCancel.setOnClickListener(this);

        ivPostLocation.setVisibility(View.GONE);
        mCtvEnterPostCode.setVisibility(View.GONE);

        RelativeLayout.LayoutParams gpsParams = (RelativeLayout.LayoutParams) ivGps.getLayoutParams();
        gpsParams.addRule(RelativeLayout.CENTER_HORIZONTAL);
        ivGps.setLayoutParams(gpsParams);

        RelativeLayout.LayoutParams gpsTextParams = (RelativeLayout.LayoutParams) mCtvGPSLocation.getLayoutParams();
        gpsTextParams.addRule(RelativeLayout.CENTER_HORIZONTAL);
        mCtvGPSLocation.setLayoutParams(gpsTextParams);
    }

    private void getPestDiseaseList(int selectedCategoryID) {

        if (Utils.isNetworkAvailable(getActivity())) {

            mProgressDialog = Utils.showProgressDialog(getActivity(), getString(R.string.app_name), getString(R.string.please_wait));
            mProgressDialog.setCancelable(false);
            mProgressDialog.show();

            getPestDiseaseWS(selectedCategoryID);

        } else {
            Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);

        }
    }

    private void getPestDiseaseWS(int selectedCategoryID) {

        // fjdkgifihjitfhjgoifuyorikjgodvdoljdf

        GetPestDiseaseReqVo pestDiseaseReqVo = new GetPestDiseaseReqVo();
        pestDiseaseReqVo.setCategory_id(selectedCategoryID);

        String storedAuthToken = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_AUTH_TOKEN, "");


        Log.d(TAG, "loginVo" + pestDiseaseReqVo.toString());

        JSONObject pestDiseaseJson = null;


        try {
            pestDiseaseJson = new JSONObject(pestDiseaseReqVo.toString());
        } catch (JSONException e) {
            Log.d(TAG, "json Parse ex = " + e.getMessage());
        }


        AndroidNetworking.post(ApiConstants.WS_BASE_URL + ApiConstants.API_GET_PEST_DISEASE)
                .addJSONObjectBody(pestDiseaseJson)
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

                        Gson gson = new GsonBuilder().create();
                        GetPestDiseaseResVo pestDiseaseRes = gson.fromJson(response.toString(), GetPestDiseaseResVo.class);


                        try {
                            if (pestDiseaseRes.getStatusCode() == ApiConstants.RESPONSE_SUCCESS) {

                                mPestDiseaseList.clear();
                                mPestDiseaseList.addAll(pestDiseaseRes.getPestDiseaseVo());
                                PestDiseaseVo pestDiseaseVo = new PestDiseaseVo();
                                pestDiseaseVo.setId(0);
                                pestDiseaseVo.setName("Pest/Disease name if known");
                                mPestDiseaseList.add(0, pestDiseaseVo);
                                PestDiseasAdapter pestDiseasAdapter = new PestDiseasAdapter(getActivity(),
                                        R.layout.simple_spinner_dropdown_item, R.id.title, mPestDiseaseList);
                                mSpinnerPestDiseasList.setAdapter(pestDiseasAdapter);


                            } else if (pestDiseaseRes.getStatusCode() == ApiConstants.RESPONSE_FAILURE) {
                                Toast.makeText(getActivity(), "fail", Toast.LENGTH_SHORT).show();

                                //Toast.makeText(mContext, "Error", Toast.LENGTH_SHORT).show();
                                Utils.showDialog(getActivity(), getString(R.string.app_name), pestDiseaseRes.getMessage(), false, Constants.DLG_NO_ACTION, true);
                            }
                        } catch (Exception e) {
                            // Log.d(TAG, "response jsonEx = " + e.getMessage());
                            Toast.makeText(getActivity(), "catch", Toast.LENGTH_SHORT).show();
                            e.printStackTrace();
                        }

                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        Toast.makeText(getActivity(), "Error", Toast.LENGTH_SHORT).show();
                        //Log.e("error", error.getErrorBody());
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            mProgressDialog.dismiss();
                        }
                        Utils.showDialog(getActivity(), getString(R.string.app_name), error.getMessage(), false, Constants.DLG_NO_ACTION, true);

                    }
                });
    }

    private void setData() {

        mCategoryList = new ArrayList<>();
        CategoryVo category = new CategoryVo();
        //mCategoryList.add();
        mCategoryList = categoryDao.getAllCryptoCategories();
        Log.e(TAG, "setData: " + mCategoryList.size());

    }

    private void setSoilType() {

        mSoilTypeList = new ArrayList<>();
        mSoilTypeList = soilTypeDao.getAllSoilTypes();

    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {

            case R.id.cra_ivGps:
                LocationManager manager = (LocationManager) getActivity().getSystemService(Context.LOCATION_SERVICE);
                isGpsEnabled = manager.isProviderEnabled(LocationManager.GPS_PROVIDER);
                if (isGpsEnabled) {
                    getGpsData();
                } else {
                    Utils.showDialog(getActivity(), getActivity().getString(R.string.app_name), "Please enable the GPS provider from Settings.", false, Constants.DLG_NO_ACTION, true);
                }
                break;
            case R.id.cra_ivPostCode:

                showPostCodeInput();
                break;

            case R.id.cra_ivCamera:

                if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(getActivity(),
                            new String[]{Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE},
                            REQUEST_CAMERA_PERMISSION);
                } else {
                    openCameraUpdate();
                }

                /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    checkCameraPermission();
                } else {
                    openCamera();
                }*/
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
            case R.id.txtDrillDate:
                showDatePickerDialog();
                break;
            case R.id.btnSubmit:
                validateInputs();
                break;
            case R.id.btnCancel:
                getActivity().onBackPressed();
                // getActivity().finish();
                // fhojhkogbmjoftuyirofvjdjbgv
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
    public void onResume() {
        super.onResume();
        mGoogleApiClient.connect();

        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_CREATE_REPORT, null);
    }

    @Override
    public void onPause() {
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


    private void showDatePickerDialog() {
        // Get current date
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Create DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(),
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    // Display selected date in TextView
                    String selectedDate = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    mTxtDate.setText(selectedDate);
                }, year, month, day);

        // Show DatePickerDialog
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private void validateInputs() {
        try {
            if (TextUtils.isEmpty(selectedCropType)) {
                Toast.makeText(getActivity(), "Please select crop type", Toast.LENGTH_SHORT).show();
            } else if (TextUtils.isEmpty(selectedPestDieasesType)) {
                Toast.makeText(getActivity(), "Please select Pest/Disease", Toast.LENGTH_SHORT).show();
            } else if (etFarmName.getText().toString().trim().equalsIgnoreCase("")) {
                etFarmName.setError(getString(R.string.enter_farm_name));
                etFarmName.requestFocus();
            } else if (etFieldName.getText().toString().trim().equalsIgnoreCase("")) {
                etFieldName.setError(getString(R.string.enter_field_name));
                etFieldName.requestFocus();
            } else if (etEmail.getText().toString().trim().length() < 6) {
                etEmail.setError(getString(R.string.enter_email_id));
                etEmail.requestFocus();
            } else if (!Utils.isValidEmail(etEmail.getText().toString().trim())) {
                etEmail.setError(getString(R.string.enter_valid_email));
                etEmail.requestFocus();
            } else if (etNotes.getText().toString().trim().equalsIgnoreCase("")) {
                etNotes.setError(getString(R.string.enter_notes));
                etNotes.requestFocus();
            } else if (rlGpsDataContainer.getVisibility() != View.VISIBLE && rlPostCodeDataContainer.getVisibility() != View.VISIBLE) {
                Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.provide_gps), false, Constants.DLG_NO_ACTION, true);
            } else if (rlPictureDataContainer.getVisibility() != View.VISIBLE) {
                // DENISHA
                Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.capture_or_add_picture), false, Constants.DLG_NO_ACTION, true);
            } /*else if (TextUtils.isEmpty(selectedPestDieasesType)) {
                Toast.makeText(getActivity(), "Please select Pest/Disease", Toast.LENGTH_SHORT).show();
            } else if (TextUtils.isEmpty(selectedCropType)) {
                Toast.makeText(getActivity(), "Please select crop type", Toast.LENGTH_SHORT).show();
            }*/ else {
                uploadData();
            }

            /*if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
                return false;
            }*/

        } catch (Exception e) {
            e.printStackTrace();
            // Log.d(TAG, "validation = " + e.getMessage());
        }
    }

    private void uploadData() {

        if (Utils.isNetworkAvailable(getActivity())) {

            mProgressDialog = Utils.showProgressDialog(getActivity(), getString(R.string.app_name), getString(R.string.please_wait));
            mProgressDialog.setCancelable(false);
            mProgressDialog.show();

            uploadReportToServer();

        } else {
            Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.check_internet), false, Constants.DLG_NO_ACTION, true);
        }

    }

    private void uploadReportToServer() {

        DateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        String now = formatter.format(new Date(System.currentTimeMillis()));

        CreateReportRequestVo createReportRequestVo = new CreateReportRequestVo();

        int userId = Utils.readIntFromSharedPref(getActivity(), Constants.KEY_USER_ID, 0);
        String authToken = Utils.readStringFromSharedPref(getActivity(), Constants.KEY_AUTH_TOKEN, "");

        createReportRequestVo.setUserId(userId);

        if (isTab) {
            createReportRequestVo.setDeviceType(Constants.IS_TABLET);
        } else {
            createReportRequestVo.setDeviceType(Constants.IS_PHONE);
        }

        selectedCropTypeValue = selectedCropType;
        String selectedDieaseValue = selectedPestDieasesType;

        String selectSoilTypeText = "";
        //String selectSoilType = "";
        String selectSoilType = selectedSoilTypeValue;
        if (mSoilTypeSpinner.getSelectedItem() != null) {
            // selectSoilType = "" + ((SoilTypeVo) mSoilTypeSpinner.getSelectedItem()).getmCategoryName();
            if (((SoilTypeVo) mSoilTypeSpinner.getSelectedItem()).getmCategoryName().toLowerCase().contains("other")) {
                selectSoilTypeText = mEdtSpoilDetail.getText().toString();
            }
        }

        createReportRequestVo.setFarmName(etFarmName.getText().toString().trim());
        createReportRequestVo.setFieldName(etFieldName.getText().toString().trim());
        createReportRequestVo.setEmail(etEmail.getText().toString().trim());
        createReportRequestVo.setNotes(etNotes.getText().toString().trim());
        createReportRequestVo.setPestOrDisease(selectedDieaseValue);

        /*gggggfhhh
        if (!TextUtils.isEmpty(mEtPestDieasesName.getText().toString().trim())) {
            createReportRequestVo.setPest_disease(mEtPestDieasesName.getText().toString().trim());
        } else {
            createReportRequestVo.setPest_disease("Unknown");
        }*/

        if (!TextUtils.isEmpty(selectedPestDiseasNameValue)) {
            createReportRequestVo.setPest_disease(selectedPestDiseasNameValue);
        } else {
            createReportRequestVo.setPest_disease("Unknown");
        }


        //dropdown value
        /*if (selectSoilType.equalsIgnoreCase("Select Soil Type")){
            createReportRequestVo.setSoil_type("");
        }else {
            createReportRequestVo.setSoil_type(selectSoilType);
        }*/
        createReportRequestVo.setSoil_type(selectSoilType);
        // createReportRequestVo.setSoil_type(selectedSoilTypeValue);


        createReportRequestVo.setSoil_type_text(selectSoilTypeText);
        String date = "";
        if (!TextUtils.isEmpty(mTxtDate.getText().toString())) {
//            date = mTxtDate.getText().toString();
            try {
                Date mDate = new SimpleDateFormat("dd/MM/yyyy").parse(mTxtDate.getText().toString());
                date = drilldateformatter.format(mDate);
                Log.e("DDATE", "uploadReportToServer: " + date);
            } catch (Throwable e) {
                e.printStackTrace();
            }

        }
        createReportRequestVo.setDrilling_date(date);
        createReportRequestVo.setSprays_treatments(mEdtSpray.getText().toString());
        createReportRequestVo.setOther_useful(mEdtOtherInfo.getText().toString());


        //createReportRequestVo.setCropType(cropType);
        createReportRequestVo.setCropType(selectedCropTypeValue);
        createReportRequestVo.setImage(String.valueOf(imageFile.getAbsoluteFile()));

        if (rlPostCodeDataContainer.getVisibility() == View.VISIBLE) {
            createReportRequestVo.setPostcode(etPostCode.getText().toString().trim());
        } else {
            createReportRequestVo.setLatitude(currentLatitude);
            createReportRequestVo.setLongitude(currentLongitude);
            createReportRequestVo.setPostcode(etPostCode.getText().toString().trim());
        }
        createReportRequestVo.setDatetime(now);


        Log.e(TAG, "createReportVo" + createReportRequestVo.toString());
        Log.e(TAG, "uploadReportToServer: " + imageFile.getAbsoluteFile());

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
//                .addMultipartParameter("soil_type_id", createReportRequestVo.getSoil_type_id())
                .addMultipartParameter("soil_type", createReportRequestVo.getSoil_type())
                .addMultipartParameter("soil_type_text", createReportRequestVo.getSoil_type_text())
                .addMultipartParameter("drilling_date", createReportRequestVo.getDrilling_date())
                .addMultipartParameter("sprays_treatments", createReportRequestVo.getSprays_treatments())
                .addMultipartParameter("other_useful", createReportRequestVo.getOther_useful())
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

                        if (getActivity() != null && mProgressDialog != null && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }

                        showRepsonse(response);

                    }

                    @Override
                    public void onError(ANError error) {
                        if (null != mProgressDialog && mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }

                        Utils.showDialog(getActivity(), getString(R.string.app_name), getString(R.string.something_wrong), false, Constants.DLG_NO_ACTION, true);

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
                            Log.e(TAG, "onError errorDetail : " + error.getErrorDetail());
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
                Utils.showDialog(getActivity(), getString(R.string.app_name), baseResponseVo.getMessage(), false, Constants.DLG_ACTION_REPORT_SUBMIT_SUCCESS, true);
//                FragmentManager fragmentManager = getSupportFragmentManager();
            } else if (baseResponseVo.getStatusCode() == 2) {
                Utils.showDialog(getActivity(), getString(R.string.app_name), baseResponseVo.getMessage(), false, Constants.DLG_ACTION_MAX_TRY, true);
            } else {
                Utils.showDialog(getActivity(), getString(R.string.app_name), baseResponseVo.getMessage(), false, Constants.DLG_NO_ACTION, true);
            }
        } catch (Exception ex) {
            Log.d(TAG, " createreport response ex = " + ex.getMessage());
        }

    }

    @Override
    public void onConnected(@Nullable Bundle bundle) {
        if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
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

        locality = Utils.getLocality(getActivity(), location, currentLatitude, currentLongitude);
        tvLocationName.setText(locality);
    }

    @Override
    public void onConnectionSuspended(int i) {

    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        /*
         * Google Play services can resolve some errors it detects.
         * If the error has a resolution, try sending an Intent to
         * start a Google Play services activity that can resolve
         * error.
         */
        if (connectionResult.hasResolution()) {
            try {
                // Start an Activity that tries to resolve the error
                connectionResult.startResolutionForResult(getActivity(), CONNECTION_FAILURE_RESOLUTION_REQUEST);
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

    @Override
    public void onLocationChanged(@NonNull Location location) {
        currentLatitude = location.getLatitude();
        currentLongitude = location.getLongitude();
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {
        LocationListener.super.onStatusChanged(provider, status, extras);
    }

    @Override
    public void onProviderEnabled(@NonNull String provider) {
        isGpsEnabled = true;
    }

    @Override
    public void onProviderDisabled(@NonNull String provider) {
        isGpsEnabled = false;
    }

    @Override
    public void onLocationChanged(@NonNull List<Location> locations) {
        LocationListener.super.onLocationChanged(locations);
    }

    @Override
    public void onFlushComplete(int requestCode) {
        LocationListener.super.onFlushComplete(requestCode);
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void checkPermission() {
        if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(getActivity(),
                    Manifest.permission.ACCESS_FINE_LOCATION) && ActivityCompat.shouldShowRequestPermissionRationale(getActivity(),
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

            locality = Utils.getLocality(getActivity(), location, currentLatitude, currentLongitude);
            tvLocationName.setText(locality);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(getActivity(),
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
                    if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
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

                    locality = Utils.getLocality(getActivity(), location, currentLatitude, currentLongitude);
                    tvLocationName.setText(locality);

                } else {

                    // permission denied, boo! Disable the
                    // functionality that depends on this permission.
                    // Toast.makeText(getActivity(), "You did not granted the permission for this feature.", Toast.LENGTH_LONG).show();


                }
                return;
            }
            case REQUEST_CAMERA_PERMISSION: {
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    openCameraUpdate();
                } else {
                    Toast.makeText(getActivity(), "Camera permission is required to use the camera.", Toast.LENGTH_SHORT).show();
                }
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

    private void galleryIntent() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);//
        startActivityForResult(Intent.createChooser(intent, "Select picture"), SELECT_FILE);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == SELECT_FILE) {
            if (data != null)
                onSelectFromGalleryResult(data.getData());
        } else if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK) {
            //if (data != null)
            //saveCapturedImage(data);
            saveCapturedImage(capturedImageUri);
        } else if (resultCode == RESULT_CANCELED) {
            // user cancelled Image capture
            //  Toast.makeText(getApplicationContext(),
            //"cancelled image capture", Toast.LENGTH_SHORT)
            //.show();
        } else if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
//            ivCamera.setImageURI(photoURI);
            try {
//                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), photoURI);
//                ivCamera.setImageBitmap(bitmap);
//                saveImageToGallery(bitmap);

//                File file = new File(photoURI.getPath());
//                saveGalleyImage(bitmap,file);
                if (imageFile.exists() && imageFile.length() > 0) {
                    rlPictureDataContainer.setVisibility(View.VISIBLE);
                    ivPicture.setVisibility(View.VISIBLE);
                    tvPictureName.setText(imageFile.getName());
                }
                Log.e(TAG, "camera image file len=" + imageFile.length());
//                saveCapturedImage(photoURI);
//                saveImageToStorage(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
//            saveCapturedImage(photoURI);
            // saveCapturedImage(photoURI);
        } else {
            imageFile = null;
            // failed to capture image
            Toast.makeText(getActivity(),
                            "Could not capture image", Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void onSelectFromGalleryResult(Uri fileUri) {
        Bitmap bm = null;
        if (fileUri != null) {
            try {
                bm = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), fileUri);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (null != bm) {

            try {
//                File myDir = new File(Environment.getExternalStorageDirectory().toString() + File.separator + "Android" + File.separator + "data" + File.separator + getActivity().getPackageName() + File.separator + imageDirectory);
                File myDir = new File(createDirectoryInDCIM());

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
                Log.d("TAG", "gallery image file len=" + imageFile.length());

            } catch (Exception e) {
                Log.e("TAG", "gallery image exce =" + e.getMessage());
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private String createDirectoryInDCIM() {
        String filePath = "";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            File dcimDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_DCIM);
//            File dcimDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
            File newDir = new File(dcimDir, imageDirectory);
            if (!newDir.exists()) {
                boolean wasCreated = newDir.mkdir();
                if (wasCreated) {
                    Toast.makeText(getActivity(), "Directory Created: " + newDir.getAbsolutePath(), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getActivity(), "Failed to Create Directory", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Toast.makeText(getActivity(), "Directory Already Exists: " + newDir.getAbsolutePath(), Toast.LENGTH_SHORT).show();
            }
            filePath = newDir.getAbsolutePath();
        } else {
            File dcimDir = new File(getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), imageDirectory);
//            File dcimDir = new File(getActivity().getExternalMediaDirs()[0],imageDirectory);
            if (!dcimDir.exists()) {
                boolean wasCreated = dcimDir.mkdirs();
                if (wasCreated) {
                    Toast.makeText(getActivity(), "Directory Created: " + dcimDir.getAbsolutePath(), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getActivity(), "Failed to Create Directory", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Toast.makeText(getActivity(), "Directory Already Exists: " + dcimDir.getAbsolutePath(), Toast.LENGTH_SHORT).show();
            }

            filePath = dcimDir.getAbsolutePath();
        }
        Log.e("filePath", filePath);
        return filePath;
    }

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

            InputStream inputStream = null;
            FileOutputStream outputStream = null;

            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;

            if (capturedImageUri != null) {
//                Bitmap bitmap = BitmapFactory.decodeFile(capturedImageUri.getPath(), options);
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), capturedImageUri);

                if (bitmap != null) {
                    File file = new File(capturedImageUri.getPath());

                    rlPictureDataContainer.setVisibility(View.VISIBLE);
                    tvPictureName.setText(file.getName());

                    saveGalleyImage(bitmap, file);

                    imageFile = file;

                    Log.d(TAG, "camera image file len=" + imageFile.length());
                }

                if (capturedImageUri.getScheme().equals("content")) {
                    inputStream = getActivity().getContentResolver().openInputStream(capturedImageUri);
                    File file = new File(capturedImageUri.getPath());
                    if (inputStream != null) {
                        outputStream = new FileOutputStream(file);
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                            outputStream.write(buffer, 0, bytesRead);
                        }
                        outputStream.flush();
                        Log.e("FilePath", file.getAbsolutePath());
                    }

                }
            }

        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    private void openCameraUpdate() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getActivity().getPackageManager()) != null) {
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                ex.printStackTrace();
            }
            if (photoFile != null) {
                imageFile = photoFile;
                photoURI = FileProvider.getUriForFile(getActivity(),
                        getActivity().getPackageName() + ".provider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            }

           /* else {
                File file1 = new File(capturedImageUri.getPath());
                Uri photoUri = FileProvider.getUriForFile(getActivity(), getActivity().getPackageName() + ".provider", file1);
                cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
            }*/
        }
    }

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
//        File storageDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
//        File storageDir = new File(Environment.DIRECTORY_DCIM + File.separator + imageDirectory);
        File storageDir = new File(createDirectoryInDCIM());
        if (!storageDir.exists()) {
            storageDir.mkdirs();
        }
        Log.e("FILENAME", "imageFileName: " + imageFileName);
//        rlPictureDataContainer.setVisibility(View.VISIBLE);
//        tvPictureName.setText(imageFileName);
        // imageFile = storageDir;
        // mCtvTakePhoto.setText(imageFileName);
        return File.createTempFile(
                imageFileName,
                ".jpg",
                storageDir
        );
    }

    private void openCamera() {

        File myDir = new File(Environment.getExternalStorageDirectory().toString() + File.separator + "Android" + File.separator + "data" + File.separator + getActivity().getPackageName() + File.separator + imageDirectory);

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
            Uri photoUri = FileProvider.getUriForFile(getActivity(), getActivity().getPackageName() + ".provider", file1);
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
        }
        cameraIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivityForResult(cameraIntent, CAMERA_REQUEST);
    }

}