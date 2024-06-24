package com.pgro.dataBean;

import com.google.gson.annotations.SerializedName;

public class SoilTypeVo {

    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String mCategoryName;

    @SerializedName("status_text")
    private String status_text;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getmCategoryName() {
        return mCategoryName;
    }

    public void setmCategoryName(String mCategoryName) {
        this.mCategoryName = mCategoryName;
    }

    public String getStatus_text() {
        return status_text;
    }

    public void setStatus_text(String status_text) {
        this.status_text = status_text;
    }
}
