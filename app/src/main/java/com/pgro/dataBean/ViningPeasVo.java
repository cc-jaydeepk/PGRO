package com.pgro.dataBean;


import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ViningPeasVo implements Serializable {

    @SerializedName("ProductID")
    private int mProductID;

    @SerializedName("ProductName")
    private String mProductName;

    @SerializedName("ProductParentID")
    private int mProductParentID;

    @SerializedName("NumberofTrials_noc")
    private String mNumberofTrials_noc;

    @SerializedName("Breeder_noc")
    private String mBreeder_noc;

    @SerializedName("TSW_g_noc")
    private String mTSW_g_noc;

    @SerializedName("TR100MaturityAvola_noc")
    private int mTR100MaturityAvola_noc = -100;

    @SerializedName("TR100YieldpercentOasis_noc")
    private String mTR100YieldpercentOasis_noc;

    @SerializedName("TR100PercentSizeLarge_noc")
    private String mTR100PercentSizeLarge_noc;

    @SerializedName("TR100PercentSizeMedium_noc")
    private String mTR100PercentSizeMedium_noc;

    @SerializedName("TR100PercentSizeSmall_noc")
    private String mTR100PercentSizeSmall_noc;

    @SerializedName("TR100PercentSizeVerySmall_noc")
    private String mTR100PercentSizeVerySmall_noc;

    @SerializedName("TR120YieldpercentOasis_noc")
    private String mTR120YieldpercentOasis_noc;

    @SerializedName("HaulmLength_cm_noc")
    private String mHaulmLength_cm_noc;

    @SerializedName("Disease_Downymildew_noc")
    private String mDisease_Downymildew_noc;

    @SerializedName("Disease_Powderymildew_noc")
    private String mDisease_Powderymildew_noc;

    private boolean isProduct = true;

    //==========================================


    @SerializedName("NumberofTrials_hol")
    private String mNumberofTrials_hol;

    @SerializedName("Breeder_hol")
    private String mBreeder_hol;

    @SerializedName("TSW_g_hol")
    private String mTSW_g_hol;

    @SerializedName("TR100MaturityAvola_hol")
    private int mTR100MaturityAvola_hol = -100;

    @SerializedName("TR100YieldpercentOasis_hol")
    private String mTR100YieldpercentOasis_hol;

    @SerializedName("TR100PercentSizeLarge_hol")
    private String mTR100PercentSizeLarge_hol;

    @SerializedName("TR100PercentSizeMedium_hol")
    private String mTR100PercentSizeMedium_hol;

    @SerializedName("TR100PercentSizeSmall_hol")
    private String mTR100PercentSizeSmall_hol;

    @SerializedName("TR100PercentSizeVerySmall_hol")
    private String mTR100PercentSizeVerySmall_hol;

    @SerializedName("TR120YieldpercentOasis_hol")
    private String mTR120YieldpercentOasis_hol;

    @SerializedName("HaulmLength_cm_hol")
    private String mHaulmLength_cm_hol;

    @SerializedName("Disease_Downymildew_hol")
    private String mDisease_Downymildew_hol;

    @SerializedName("Disease_Powderymildew_hol")
    private String mDisease_Powderymildew_hol;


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


    public String getmNumberofTrials_noc() {
        return mNumberofTrials_noc;
    }

    public void setmNumberofTrials_noc(String mNumberofTrials_noc) {
        this.mNumberofTrials_noc = mNumberofTrials_noc;
    }

    public String getmBreeder_noc() {
        return mBreeder_noc;
    }

    public void setmBreeder_noc(String mBreeder_noc) {
        this.mBreeder_noc = mBreeder_noc;
    }

    public String getmTSW_g_noc() {
        return mTSW_g_noc;
    }

    public void setmTSW_g_noc(String mTSW_g_noc) {
        this.mTSW_g_noc = mTSW_g_noc;
    }

    public int getmTR100MaturityAvola_noc() {
        return mTR100MaturityAvola_noc;
    }

    public void setmTR100MaturityAvola_noc(int mTR100MaturityAvola_noc) {
        this.mTR100MaturityAvola_noc = mTR100MaturityAvola_noc;
    }

    public String getmTR100YieldpercentOasis_noc() {
        return mTR100YieldpercentOasis_noc;
    }

    public void setmTR100YieldpercentOasis_noc(String mTR100YieldpercentOasis_noc) {
        this.mTR100YieldpercentOasis_noc = mTR100YieldpercentOasis_noc;
    }

    public String getmTR100PercentSizeLarge_noc() {
        return mTR100PercentSizeLarge_noc;
    }

    public void setmTR100PercentSizeLarge_noc(String mTR100PercentSizeLarge_noc) {
        this.mTR100PercentSizeLarge_noc = mTR100PercentSizeLarge_noc;
    }

    public String getmTR100PercentSizeMedium_noc() {
        return mTR100PercentSizeMedium_noc;
    }

    public void setmTR100PercentSizeMedium_noc(String mTR100PercentSizeMedium_noc) {
        this.mTR100PercentSizeMedium_noc = mTR100PercentSizeMedium_noc;
    }

    public String getmTR100PercentSizeSmall_noc() {
        return mTR100PercentSizeSmall_noc;
    }

    public void setmTR100PercentSizeSmall_noc(String mTR100PercentSizeSmall_noc) {
        this.mTR100PercentSizeSmall_noc = mTR100PercentSizeSmall_noc;
    }

    public String getmTR100PercentSizeVerySmall_noc() {
        return mTR100PercentSizeVerySmall_noc;
    }

    public void setmTR100PercentSizeVerySmall_noc(String mTR100PercentSizeVerySmall_noc) {
        this.mTR100PercentSizeVerySmall_noc = mTR100PercentSizeVerySmall_noc;
    }

    public String getmTR120YieldpercentOasis_noc() {
        return mTR120YieldpercentOasis_noc;
    }

    public void setmTR120YieldpercentOasis_noc(String mTR120YieldpercentOasis_noc) {
        this.mTR120YieldpercentOasis_noc = mTR120YieldpercentOasis_noc;
    }

    public String getmHaulmLength_cm_noc() {
        return mHaulmLength_cm_noc;
    }

    public void setmHaulmLength_cm_noc(String mHaulmLength_cm_noc) {
        this.mHaulmLength_cm_noc = mHaulmLength_cm_noc;
    }

    public String getmDisease_Downymildew_noc() {
        return mDisease_Downymildew_noc;
    }

    public void setmDisease_Downymildew_noc(String mDisease_Downymildew_noc) {
        this.mDisease_Downymildew_noc = mDisease_Downymildew_noc;
    }

    public String getmDisease_Powderymildew_noc() {
        return mDisease_Powderymildew_noc;
    }

    public void setmDisease_Powderymildew_noc(String mDisease_Powderymildew_noc) {
        this.mDisease_Powderymildew_noc = mDisease_Powderymildew_noc;
    }

    public String getmNumberofTrials_hol() {
        return mNumberofTrials_hol;
    }

    public void setmNumberofTrials_hol(String mNumberofTrials_hol) {
        this.mNumberofTrials_hol = mNumberofTrials_hol;
    }

    public String getmBreeder_hol() {
        return mBreeder_hol;
    }

    public void setmBreeder_hol(String mBreeder_hol) {
        this.mBreeder_hol = mBreeder_hol;
    }

    public String getmTSW_g_hol() {
        return mTSW_g_hol;
    }

    public void setmTSW_g_hol(String mTSW_g_hol) {
        this.mTSW_g_hol = mTSW_g_hol;
    }

    public int getmTR100MaturityAvola_hol() {
        return mTR100MaturityAvola_hol;
    }

    public void setmTR100MaturityAvola_hol(int mTR100MaturityAvola_hol) {
        this.mTR100MaturityAvola_hol = mTR100MaturityAvola_hol;
    }

    public String getmTR100YieldpercentOasis_hol() {
        return mTR100YieldpercentOasis_hol;
    }

    public void setmTR100YieldpercentOasis_hol(String mTR100YieldpercentOasis_hol) {
        this.mTR100YieldpercentOasis_hol = mTR100YieldpercentOasis_hol;
    }

    public String getmTR100PercentSizeLarge_hol() {
        return mTR100PercentSizeLarge_hol;
    }

    public void setmTR100PercentSizeLarge_hol(String mTR100PercentSizeLarge_hol) {
        this.mTR100PercentSizeLarge_hol = mTR100PercentSizeLarge_hol;
    }

    public String getmTR100PercentSizeMedium_hol() {
        return mTR100PercentSizeMedium_hol;
    }

    public void setmTR100PercentSizeMedium_hol(String mTR100PercentSizeMedium_hol) {
        this.mTR100PercentSizeMedium_hol = mTR100PercentSizeMedium_hol;
    }

    public String getmTR100PercentSizeSmall_hol() {
        return mTR100PercentSizeSmall_hol;
    }

    public void setmTR100PercentSizeSmall_hol(String mTR100PercentSizeSmall_hol) {
        this.mTR100PercentSizeSmall_hol = mTR100PercentSizeSmall_hol;
    }

    public String getmTR100PercentSizeVerySmall_hol() {
        return mTR100PercentSizeVerySmall_hol;
    }

    public void setmTR100PercentSizeVerySmall_hol(String mTR100PercentSizeVerySmall_hol) {
        this.mTR100PercentSizeVerySmall_hol = mTR100PercentSizeVerySmall_hol;
    }

    public String getmTR120YieldpercentOasis_hol() {
        return mTR120YieldpercentOasis_hol;
    }

    public void setmTR120YieldpercentOasis_hol(String mTR120YieldpercentOasis_hol) {
        this.mTR120YieldpercentOasis_hol = mTR120YieldpercentOasis_hol;
    }

    public String getmHaulmLength_cm_hol() {
        return mHaulmLength_cm_hol;
    }

    public void setmHaulmLength_cm_hol(String mHaulmLength_cm_hol) {
        this.mHaulmLength_cm_hol = mHaulmLength_cm_hol;
    }

    public String getmDisease_Downymildew_hol() {
        return mDisease_Downymildew_hol;
    }

    public void setmDisease_Downymildew_hol(String mDisease_Downymildew_hol) {
        this.mDisease_Downymildew_hol = mDisease_Downymildew_hol;
    }

    public String getmDisease_Powderymildew_hol() {
        return mDisease_Powderymildew_hol;
    }

    public void setmDisease_Powderymildew_hol(String mDisease_Powderymildew_hol) {
        this.mDisease_Powderymildew_hol = mDisease_Powderymildew_hol;
    }

    public boolean ismIsTitle() {
        return mIsTitle;
    }

    public void setmIsTitle(boolean mIsTitle) {
        this.mIsTitle = mIsTitle;
    }

    public boolean isProduct() {
        return isProduct;
    }

    public void setProduct(boolean product) {
        isProduct = product;
    }
}
