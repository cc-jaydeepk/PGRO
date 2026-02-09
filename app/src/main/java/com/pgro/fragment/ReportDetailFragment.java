package com.pgro.fragment;

import android.graphics.Typeface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.pgro.app.R;
import com.pgro.app.Constants;
import com.pgro.customview.CustomTextView;
import com.pgro.dao.SoilTypeDao;
import com.pgro.dataBean.SoilTypeVo;
import com.pgro.requestVo.CreateReportRequestVo;
import com.pgro.util.Utils;
import com.pgro.view.ReportDetailActivity;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.logging.Logger;


public class ReportDetailFragment extends Fragment {
    private Typeface face = null;
    private Typeface faceRegular = null;
    private Typeface faceBold = null;

    private ImageView ivBack, ivPestImage;
    private TextView mTvDate, tvLocationTag, tvPostCode, tvLatLong, tvLocationName, tvPestDiseaseName, tvFarmName, tvFieldName, tvEmail, tvNotes, tvSoilType, tvSoilDetail,
            tvDrillDate, tvSprayTreat, tvOtherInfo, tvPestDiseseEdt, tvCropTypeEdt;
    private CreateReportRequestVo reportResponseVo;
    private DisplayImageOptions options;

    public CustomTextView mTxtPestDisease, mTxtDate, mTxtFarmType, mTxtFieldType, mTxtSentTO, mTxtNotesType, mTxtSoilType, mTxtSoilDeatil,
            mTxtDrillDate, mTxtSprayTreat, mTxtOtherInfo, mTxtPestDiseaseName, mTxtCropType;

    private SoilTypeDao soilTypeDao;
    String datetime = null;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        soilTypeDao = new SoilTypeDao(getActivity());
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_report_detail, container, false);

        /*if (getIntent().getExtras() != null) {
            reportResponseVo = (CreateReportRequestVo) getArguments().getSerializable("reportVo");
        }*/

        face = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Light.ttf");
        faceRegular = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Regular.ttf");
        faceBold = Typeface.createFromAsset(getActivity().getAssets(), "font/Montserrat-Bold.ttf");

        Bundle bundle = getArguments();
        if (bundle != null) {
            reportResponseVo = (CreateReportRequestVo) getArguments().getSerializable("reportVo");
        }
        initView(rootView);

        return rootView;
    }

    private void initView(View rootView) {
        options = new DisplayImageOptions.Builder()
                .showImageForEmptyUri(R.drawable.ic_pgro_small)
                .showImageOnFail(R.drawable.ic_pgro_small)
                .cacheInMemory(true)
                .cacheOnDisk(true)
                .imageScaleType(ImageScaleType.EXACTLY_STRETCHED)
                .considerExifParams(true)
                .build();

        //ivBack = (ImageView) findViewById(R.id.ahl_ivBack);
        ivPestImage = (ImageView) rootView.findViewById(R.id.rda_ivPestImage);
        mTvDate = (TextView) rootView.findViewById(R.id.rda_tvDate);
        tvLatLong = (TextView) rootView.findViewById(R.id.rda_tvLatLong);
        tvLocationName = (TextView) rootView.findViewById(R.id.rda_tvLocationName);
        tvLocationTag = (TextView) rootView.findViewById(R.id.rda_tvLocationTag);
        tvPostCode = (TextView) rootView.findViewById(R.id.rda_tvPostCode);
        tvPestDiseaseName = (TextView) rootView.findViewById(R.id.rda_tvpest_disese);
        tvPestDiseseEdt = (TextView) rootView.findViewById(R.id.rda_tvPestDiseseEdt);
        tvCropTypeEdt = (TextView) rootView.findViewById(R.id.rda_tvCropTypeEdt);
        tvFarmName = (TextView) rootView.findViewById(R.id.rda_tvFarmName);
        tvFieldName = (TextView) rootView.findViewById(R.id.rda_tvFieldName);
        tvEmail = (TextView) rootView.findViewById(R.id.rda_tvEmail);
        tvNotes = (TextView) rootView.findViewById(R.id.rda_tvNotes);
        tvSoilType = (TextView) rootView.findViewById(R.id.rda_tvSoilType);
        tvSoilDetail = (TextView) rootView.findViewById(R.id.rda_tvSoilDetail);
        tvDrillDate = (TextView) rootView.findViewById(R.id.rda_tvDrillDate);
        tvSprayTreat = (TextView) rootView.findViewById(R.id.rda_tvSprayTreat);
        tvOtherInfo = (TextView) rootView.findViewById(R.id.rda_tvOtherInfo);
        mTxtPestDisease = (CustomTextView) rootView.findViewById(R.id.txt_pest_disease);
        mTxtPestDiseaseName = (CustomTextView) rootView.findViewById(R.id.txtPestDiseaseName);
        mTxtCropType = (CustomTextView) rootView.findViewById(R.id.txtCropType);
        mTxtDate = (CustomTextView) rootView.findViewById(R.id.txtDate);
        mTxtFarmType = (CustomTextView) rootView.findViewById(R.id.txtFarmType);
        mTxtFieldType = (CustomTextView) rootView.findViewById(R.id.txtFieldType);
        mTxtSentTO = (CustomTextView) rootView.findViewById(R.id.txtSentTO);
        mTxtNotesType = (CustomTextView) rootView.findViewById(R.id.txtNotesType);
        mTxtSoilType = (CustomTextView) rootView.findViewById(R.id.txtSoilType);
        mTxtSoilDeatil = (CustomTextView) rootView.findViewById(R.id.txtSoilDeatil);
        mTxtDrillDate = (CustomTextView) rootView.findViewById(R.id.txtDrillDate);
        mTxtSprayTreat = (CustomTextView) rootView.findViewById(R.id.txtSprayTreat);
        mTxtOtherInfo = (CustomTextView) rootView.findViewById(R.id.txtOtherInfo);

        mTxtPestDisease.setTypeface(face);
        mTxtPestDiseaseName.setTypeface(face);
        mTxtCropType.setTypeface(face);
        mTxtDate.setTypeface(face);
        tvLocationTag.setTypeface(face);
        tvPostCode.setTypeface(face);
        tvLocationName.setTypeface(face);
        mTxtFarmType.setTypeface(face);
        tvPestDiseaseName.setTypeface(faceBold);
        tvPestDiseseEdt.setTypeface(faceBold);
        tvCropTypeEdt.setTypeface(faceBold);
        mTvDate.setTypeface(faceBold);
        tvLatLong.setTypeface(faceBold);
        tvFarmName.setTypeface(face);
        mTxtFieldType.setTypeface(face);
        tvFieldName.setTypeface(face);
        mTxtSentTO.setTypeface(face);
        tvEmail.setTypeface(face);
        mTxtNotesType.setTypeface(face);
        tvNotes.setTypeface(face);
        mTxtSoilType.setTypeface(face);
        tvSoilType.setTypeface(face);
        mTxtSoilDeatil.setTypeface(face);
        tvSoilDetail.setTypeface(face);
        mTxtDrillDate.setTypeface(face);
        tvDrillDate.setTypeface(face);
        mTxtSprayTreat.setTypeface(face);
        tvSprayTreat.setTypeface(face);
        mTxtOtherInfo.setTypeface(face);
        tvOtherInfo.setTypeface(face);


        //ImageLoader.getInstance().displayImage(reportResponseVo.getImageUrl(), ivPestImage, options);
//        ImageLoader.getInstance().displayImage(reportResponseVo.getImage(), ivPestImage, options);
        Glide.with(getActivity())
                .load(reportResponseVo.getImageUrl())
                .error(R.drawable.iv_default_img)
                .into(ivPestImage);

        if (reportResponseVo != null) {
            Log.e("SSS", "initView: " + reportResponseVo);


            DateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat d = new SimpleDateFormat("dd-MM-yyyy");

            String datetimeReport = null;
            try {
                Date convertedDate = inputFormat.parse(reportResponseVo.getDatetime());
                datetimeReport = d.format(convertedDate);
            } catch (ParseException e) {

            }

            mTvDate.setText(datetimeReport);

            if (!reportResponseVo.getPostcode().trim().equalsIgnoreCase("")) {
                tvLocationTag.setText("Postcode:");
                tvLatLong.setVisibility(View.GONE);
                tvLocationName.setVisibility(View.GONE);
                tvPostCode.setVisibility(View.VISIBLE);
                tvPostCode.setText(reportResponseVo.getPostcode());
            } else {
                tvLatLong.setText(reportResponseVo.getLatitude() + ", " + reportResponseVo.getLongitude());
                String locality = Utils.getLocalitFromLatLong(getActivity(), reportResponseVo.getLatitude(), reportResponseVo.getLongitude());
                tvLocationName.setText(locality);
            }

            tvPestDiseaseName.setText(reportResponseVo.getPestOrDisease());
            tvPestDiseseEdt.setText(reportResponseVo.getPest_disease());
            tvCropTypeEdt.setText(reportResponseVo.getCropType());
            tvFarmName.setText(reportResponseVo.getFarmName());
            tvFieldName.setText(reportResponseVo.getFieldName());
            tvEmail.setText(reportResponseVo.getEmail());
            tvNotes.setText(reportResponseVo.getNotes());

            mTxtPestDisease.setVisibility(View.GONE);
            tvPestDiseaseName.setVisibility(View.GONE);
            //tvDrillDate.setText(reportResponseVo.getDrilling_date());
            /*try {

                int soilTypeID = Integer.parseInt(reportResponseVo.getSoil_type_id());
                tvSoilType.setText(getSoilTypeTextfromID(soilTypeID));
            }
            catch (Throwable e)
            {
                e.printStackTrace();
            }*/
//            tvSoilType.setText(reportResponseVo.getSoil_type_id());
            tvSoilType.setText(reportResponseVo.getSoil_type());
            Log.e("ds", "initView: " + reportResponseVo.getSoil_type());
            tvSoilDetail.setText(reportResponseVo.getSoil_type_text());

            /*if (reportResponseVo.getDrilling_date().equalsIgnoreCase("0000-00-00")) {
                formatdate(reportResponseVo.getDrilling_date());
                tvDrillDate.setText("");
            } else {
                formatdate(reportResponseVo.getDrilling_date());
                tvDrillDate.setText(datetime);
            }*/

            Log.e("DRILL", "initView: " + reportResponseVo.getDrilling_date());

            String drillDateValue = reportResponseVo.getDrilling_date();

            if (reportResponseVo.getDrilling_date().contains("0000-00-00")) {
                //formatdate(reportResponseVo.getDrilling_date());
                tvDrillDate.setText("");
            } else {
                formatdate(reportResponseVo.getDrilling_date());
                tvDrillDate.setText(datetime);
            }

            /*formatdate(reportResponseVo.getDrilling_date());
            tvDrillDate.setText(datetime);*/

            tvSprayTreat.setText(reportResponseVo.getSprays_treatments());
            tvOtherInfo.setText(reportResponseVo.getOther_useful());
        }
    }

    public String formatdate(String fdate) {

        DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat d = new SimpleDateFormat("dd-MM-yyyy");
        try {
            Date convertedDate = inputFormat.parse(fdate);
            datetime = d.format(convertedDate);
            Log.e("DDDDD", "formatdate: " + datetime);

        } catch (ParseException e) {
            e.printStackTrace();
        }
        return datetime;

    }


    public String getSoilTypeTextfromID(int soilTypeId) {
        String soilType = "";
        ArrayList<SoilTypeVo> mSoilTypeList = new ArrayList<>();
        mSoilTypeList = soilTypeDao.getAllSoilTypes();

        if (mSoilTypeList != null) {
            for (int i = 0; i < mSoilTypeList.size(); i++) {
                if (mSoilTypeList.get(i).getId() == soilTypeId) {
                    soilType = mSoilTypeList.get(i).getmCategoryName();
                    break;
                }
            }
        }
        return soilType;
    }

    @Override
    public void onResume() {
        super.onResume();
        FirebaseAnalytics mFirebaseAnalytics = FirebaseAnalytics.getInstance(getActivity());
        mFirebaseAnalytics.setCurrentScreen(getActivity(), Constants.ANALYTICS_REPORT_DETAIL, null);
    }
}