package com.pgro.dataBean;


import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class CategoryVo implements Serializable {


    @SerializedName("categoryName")
    private String mCategoryName;

    @SerializedName("categoryID")
    private int mCategoryId;

    @SerializedName("categoryParentID")
    private int mCategoryParentID;

    @SerializedName("haschild")
    private int mHasChild = 0;

    @SerializedName("description")
    private String mDiscription;

    @SerializedName("imageUrls")
    private String imageUrls;



    public String getmCropType() {
        return mCropType;
    }

    public void setmCropType(String mCropType) {
        this.mCropType = mCropType;
    }


    @SerializedName("hasProduct")
    private int mHasProduct = 0;

    @SerializedName("ProductId")
    private int mProductId;

    @SerializedName("CropTypeId")
    private int mCropTypeId;

    @SerializedName("pestOrDiseases")
    private String pestOrDiseases;

    @SerializedName("cropType")
    private String mCropType;

    @SerializedName("sortOrder")
    private int mSortOrder = 0;

    private boolean mIsHeader = false;

    private boolean mIsFirstChild = false;
    private boolean mIsLastChild = false;



    public String getmCategoryName() {
        return mCategoryName;
    }

    public void setmCategoryName(String mCategoryName) {
        this.mCategoryName = mCategoryName;
    }

    public int getmCategoryId() {
        return mCategoryId;
    }

    public void setmCategoryId(int mCategoryId) {
        this.mCategoryId = mCategoryId;
    }

    public int getmCategoryParentID() {
        return mCategoryParentID;
    }

    public void setmCategoryParentID(int mCategoryParentID) {
        this.mCategoryParentID = mCategoryParentID;
    }

    public int ismHasChild() {
        return mHasChild;
    }

    public void setmHasChild(int mHasChild) {
        this.mHasChild = mHasChild;
    }

    public String getmDiscription() {
        return mDiscription;
    }

    public void setmDiscription(String mDiscription) {
        this.mDiscription = mDiscription;
    }

    public int ismHasProduct() {
        return mHasProduct;
    }

    public void setmHasProduct(int mHasProduct) {
        this.mHasProduct = mHasProduct;
    }

    public int getmProductId() {
        return mProductId;
    }

    public void setmProductId(int mProductId) {
        this.mProductId = mProductId;
    }

    public int getmCropTypeId() {
        return mCropTypeId;
    }

    public void setmCropTypeId(int mCropTypeId) {
        this.mCropTypeId = mCropTypeId;
    }

    public String getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(String imageUrls) {
        this.imageUrls = imageUrls;
    }

    public int getmHasChild() {
        return mHasChild;
    }

    public boolean ismIsHeader() {
        return mIsHeader;
    }

    public void setmIsHeader(boolean mIsHeader) {
        this.mIsHeader = mIsHeader;
    }

    public boolean ismIsFirstChild() {
        return mIsFirstChild;
    }

    public void setmIsFirstChild(boolean mIsFirstChild) {
        this.mIsFirstChild = mIsFirstChild;
    }

    public boolean ismIsLastChild() {
        return mIsLastChild;
    }

    public void setmIsLastChild(boolean mIsLastChild) {
        this.mIsLastChild = mIsLastChild;
    }

    public String getPestOrDiseases() {
        return pestOrDiseases;
    }

    public void setPestOrDiseases(String pestOrDiseases) {
        this.pestOrDiseases = pestOrDiseases;
    }

    public int getmSortOrder() {
        return mSortOrder;
    }

    public void setmSortOrder(int mSortOrder) {
        this.mSortOrder = mSortOrder;
    }

}
