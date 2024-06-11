package com.pgro.dataBean;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class CropTypeVo implements Serializable {

    @SerializedName("name")
    private String mCategoryName;

    @SerializedName("id")
    private int id;

    @SerializedName("created_at")
    private String created_at;

    @SerializedName("status")
    private int status;

    @SerializedName("updated_at")
    private String updated_at;

    @SerializedName("status_text")
    private String status_text;


    public String getmCategoryName() {
        return mCategoryName;
    }

    public void setmCategoryName(String mCategoryName) {
        this.mCategoryName = mCategoryName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    public String getStatus_text() {
        return status_text;
    }

    public void setStatus_text(String status_text) {
        this.status_text = status_text;
    }
}
