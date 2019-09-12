package com.pgro.dataBean;


import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ViningPeasWsVo implements Serializable {

    @SerializedName("ProductID")
    private int mProductID;

    @SerializedName("ProductName")
    private String mProductName;

    @SerializedName("ProductParentID")
    private int mProductParentID;

    @SerializedName("NumberofTrials")
    private String mNumberofTrials;

    @SerializedName("Breeder")
    private String mBreeder;

    @SerializedName("TSW_g")
    private String mTSW_g;

    @SerializedName("TR100MaturityAvola")
    private String mTR100MaturityAvola;

    @SerializedName("TR100YieldpercentOasis")
    private String mTR100YieldpercentOasis;

    @SerializedName("TR100PercentSizeLarge")
    private String mTR100PercentSizeLarge;

    @SerializedName("TR100PercentSizeMedium")
    private String mTR100PercentSizeMedium;

    @SerializedName("TR100PercentSizeSmall")
    private String mTR100PercentSizeSmall;

    @SerializedName("TR100PercentSizeVerySmall")
    private String mTR100PercentSizeVerySmall;

    @SerializedName("TR120YieldpercentOasis")
    private String mTR120YieldpercentOasis;

    @SerializedName("HaulmLength_cm")
    private String mHaulmLength_cm;

    @SerializedName("Disease_Downymildew")
    private String mDisease_Downymildew;

    @SerializedName("Disease_Powderymildew")
    private String mDisease_Powderymildew;

    @SerializedName("IsTitle")
    private boolean mIsTitle = false;


    public int getmProductID() {
        return mProductID;
    }

    public void setmProductID(int mProductID) {
        this.mProductID = mProductID;
    }

    public String getmProductName() {
        return mProductName;
    }

    public void setmProductName(String mProductName) {
        this.mProductName = mProductName;
    }

    public int getmProductParentID() {
        return mProductParentID;
    }

    public void setmProductParentID(int mProductParentID) {
        this.mProductParentID = mProductParentID;
    }

    public String getmNumberofTrials() {
        return mNumberofTrials;
    }

    public void setmNumberofTrials(String mNumberofTrials) {
        this.mNumberofTrials = mNumberofTrials;
    }

    public String getmBreeder() {
        return mBreeder;
    }

    public void setmBreeder(String mBreeder) {
        this.mBreeder = mBreeder;
    }

    public String getmTSW_g() {
        return mTSW_g;
    }

    public void setmTSW_g(String mTSW_g) {
        this.mTSW_g = mTSW_g;
    }

    public String getmTR100MaturityAvola() {
        return mTR100MaturityAvola;
    }

    public void setmTR100MaturityAvola(String mTR100MaturityAvola) {
        this.mTR100MaturityAvola = mTR100MaturityAvola;
    }

    public String getmTR100YieldpercentOasis() {
        return mTR100YieldpercentOasis;
    }

    public void setmTR100YieldpercentOasis(String mTR100YieldpercentOasis) {
        this.mTR100YieldpercentOasis = mTR100YieldpercentOasis;
    }

    public String getmTR100PercentSizeLarge() {
        return mTR100PercentSizeLarge;
    }

    public void setmTR100PercentSizeLarge(String mTR100PercentSizeLarge) {
        this.mTR100PercentSizeLarge = mTR100PercentSizeLarge;
    }

    public String getmTR100PercentSizeMedium() {
        return mTR100PercentSizeMedium;
    }

    public void setmTR100PercentSizeMedium(String mTR100PercentSizeMedium) {
        this.mTR100PercentSizeMedium = mTR100PercentSizeMedium;
    }

    public String getmTR100PercentSizeSmall() {
        return mTR100PercentSizeSmall;
    }

    public void setmTR100PercentSizeSmall(String mTR100PercentSizeSmall) {
        this.mTR100PercentSizeSmall = mTR100PercentSizeSmall;
    }

    public String getmTR100PercentSizeVerySmall() {
        return mTR100PercentSizeVerySmall;
    }

    public void setmTR100PercentSizeVerySmall(String mTR100PercentSizeVerySmall) {
        this.mTR100PercentSizeVerySmall = mTR100PercentSizeVerySmall;
    }

    public String getmTR120YieldpercentOasis() {
        return mTR120YieldpercentOasis;
    }

    public void setmTR120YieldpercentOasis(String mTR120YieldpercentOasis) {
        this.mTR120YieldpercentOasis = mTR120YieldpercentOasis;
    }

    public String getmHaulmLength_cm() {
        return mHaulmLength_cm;
    }

    public void setmHaulmLength_cm(String mHaulmLength_cm) {
        this.mHaulmLength_cm = mHaulmLength_cm;
    }

    public String getmDisease_Downymildew() {
        return mDisease_Downymildew;
    }

    public void setmDisease_Downymildew(String mDisease_Downymildew) {
        this.mDisease_Downymildew = mDisease_Downymildew;
    }

    public String getmDisease_Powderymildew() {
        return mDisease_Powderymildew;
    }

    public void setmDisease_Powderymildew(String mDisease_Powderymildew) {
        this.mDisease_Powderymildew = mDisease_Powderymildew;
    }

    public boolean ismIsTitle() {
        return mIsTitle;
    }

    public void setmIsTitle(boolean mIsTitle) {
        this.mIsTitle = mIsTitle;
    }

}
