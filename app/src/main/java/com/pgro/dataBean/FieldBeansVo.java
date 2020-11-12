package com.pgro.dataBean;


import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class FieldBeansVo implements Serializable {

    @SerializedName("ProductID")
    private int mProductID;

    @SerializedName("ProductName")
    private String mProductName;

    @SerializedName("ProductParentID")
    private int mProductParentID;

    @SerializedName("UKAgent")
    private String mUKAgent;

    @SerializedName("YieldasPercentControl")
    private int mYieldasPercentControl;

    @SerializedName("Agronomic_char_Flowercolour")
    private String mAgronomic_char_Flowercolour;

    @SerializedName("Agronomic_char_Earlinessofripe")
    private int mAgronomic_char_Earlinessofripe;

    @SerializedName("Agronomic_char_shortnessofstraw")
    private int mAgronomic_char_shortnessofstraw;

    @SerializedName("Agronomic_char_standingabilityharvest")
    private int mAgronomic_char_standingabilityharvest;

    @SerializedName("ResistancetoDownymildew")
    private int mResistancetoDownymildew;

    @SerializedName("ResistancetoRust")
    private int mResistancetoRust;

    @SerializedName("Seedcharacters_Thousandseedweight")
    private int mSeedcharacters_Thousandseedweight;

    @SerializedName("Seedcharacters_ProteinContent")
    private double mSeedcharacters_ProteinContent;

    @SerializedName("Yearfirstlisted")
    private int mYearfirstlisted;

    private boolean isProduct = true;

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

    public String getmUKAgent() {
        return mUKAgent;
    }

    public void setmUKAgent(String mUKAgent) {
        this.mUKAgent = mUKAgent;
    }

    public int getmYieldasPercentControl() {
        return mYieldasPercentControl;
    }

    public void setmYieldasPercentControl(int mYieldasPercentControl) {
        this.mYieldasPercentControl = mYieldasPercentControl;
    }

    public String getmAgronomic_char_Flowercolour() {
        return mAgronomic_char_Flowercolour;
    }

    public void setmAgronomic_char_Flowercolour(String mAgronomic_char_Flowercolour) {
        this.mAgronomic_char_Flowercolour = mAgronomic_char_Flowercolour;
    }

    public int getmAgronomic_char_Earlinessofripe() {
        return mAgronomic_char_Earlinessofripe;
    }

    public void setmAgronomic_char_Earlinessofripe(int mAgronomic_char_Earlinessofripe) {
        this.mAgronomic_char_Earlinessofripe = mAgronomic_char_Earlinessofripe;
    }

    public int getmAgronomic_char_shortnessofstraw() {
        return mAgronomic_char_shortnessofstraw;
    }

    public void setmAgronomic_char_shortnessofstraw(int mAgronomic_char_shortnessofstraw) {
        this.mAgronomic_char_shortnessofstraw = mAgronomic_char_shortnessofstraw;
    }

    public int getmAgronomic_char_standingabilityharvest() {
        return mAgronomic_char_standingabilityharvest;
    }

    public void setmAgronomic_char_standingabilityharvest(int mAgronomic_char_standingabilityharvest) {
        this.mAgronomic_char_standingabilityharvest = mAgronomic_char_standingabilityharvest;
    }

    public int getmResistancetoDownymildew() {
        return mResistancetoDownymildew;
    }

    public void setmResistancetoDownymildew(int mResistancetoDownymildew) {
        this.mResistancetoDownymildew = mResistancetoDownymildew;
    }

    public int getmResistancetoRust() {
        return mResistancetoRust;
    }

    public void setmResistancetoRust(int mResistancetoRust) {
        this.mResistancetoRust = mResistancetoRust;
    }

    public int getmSeedcharacters_Thousandseedweight() {
        return mSeedcharacters_Thousandseedweight;
    }

    public void setmSeedcharacters_Thousandseedweight(int mSeedcharacters_Thousandseedweight) {
        this.mSeedcharacters_Thousandseedweight = mSeedcharacters_Thousandseedweight;
    }

    public double getmSeedcharacters_ProteinContent() {
        return mSeedcharacters_ProteinContent;
    }

    public void setmSeedcharacters_ProteinContent(double mSeedcharacters_ProteinContent) {
        this.mSeedcharacters_ProteinContent = mSeedcharacters_ProteinContent;
    }

    public int getmYearfirstlisted() {
        return mYearfirstlisted;
    }

    public void setmYearfirstlisted(int mYearfirstlisted) {
        this.mYearfirstlisted = mYearfirstlisted;
    }


    public boolean isProduct() {
        return isProduct;
    }

    public void setProduct(boolean product) {
        isProduct = product;
    }
}
