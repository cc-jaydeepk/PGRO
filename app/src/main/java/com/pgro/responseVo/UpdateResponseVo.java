package com.pgro.responseVo;


import com.google.gson.annotations.SerializedName;
import com.pgro.dataBean.CategoryVo;
import com.pgro.dataBean.CombiningPeasVo;
import com.pgro.dataBean.CropTypeVo;
import com.pgro.dataBean.FieldBeansVo;
import com.pgro.dataBean.SoilTypeVo;
import com.pgro.dataBean.ViningPeasWsVo;

import java.util.ArrayList;

public class UpdateResponseVo {

    @SerializedName("timestamps")
    private String timestamps = "";

    @SerializedName("message")
    private String message = "";

    @SerializedName("statusCode")
    private int statusCode = 0;

    @SerializedName("categories")
    private ArrayList<CategoryVo> categoryVoList;

    @SerializedName("combiningPeas")
    private ArrayList<CombiningPeasVo> combiningPeasVoList;

    @SerializedName("fieldbeans")
    private ArrayList<FieldBeansVo> fieldBeansVoList;

    @SerializedName("viningPeas")
    private ArrayList<ViningPeasWsVo> viningPeasVoList;

    @SerializedName("cropType")
    private ArrayList<CropTypeVo> cropTypeVoList;


    @SerializedName("soilType")
    private ArrayList<SoilTypeVo> soilTypeVoList;

    public ArrayList<SoilTypeVo> getSoilTypeVoList() {
        return soilTypeVoList;
    }

    public void setSoilTypeVoList(ArrayList<SoilTypeVo> soilTypeVoList) {
        this.soilTypeVoList = soilTypeVoList;
    }

    public ArrayList<CropTypeVo> getCropTypeVoList() {
        return cropTypeVoList;
    }

    public void setCropTypeVoList(ArrayList<CropTypeVo> cropTypeVoList) {
        this.cropTypeVoList = cropTypeVoList;
    }

    public ArrayList<CategoryVo> getCategoryVoList() {
        return categoryVoList;
    }

    public void setCategoryVoList(ArrayList<CategoryVo> categoryVoList) {
        this.categoryVoList = categoryVoList;
    }

    public ArrayList<CombiningPeasVo> getCombiningPeasVoList() {
        return combiningPeasVoList;
    }

    public void setCombiningPeasVoList(ArrayList<CombiningPeasVo> combiningPeasVoList) {
        this.combiningPeasVoList = combiningPeasVoList;
    }

    public ArrayList<FieldBeansVo> getFieldBeansVoList() {
        return fieldBeansVoList;
    }

    public void setFieldBeansVoList(ArrayList<FieldBeansVo> fieldBeansVoList) {
        this.fieldBeansVoList = fieldBeansVoList;
    }

    public ArrayList<ViningPeasWsVo> getViningPeasVoList() {
        return viningPeasVoList;
    }

    public void setViningPeasVoList(ArrayList<ViningPeasWsVo> viningPeasVoList) {
        this.viningPeasVoList = viningPeasVoList;
    }


    public String getTimestamps() {
        return timestamps;
    }

    public void setTimestamps(String timestamps) {
        this.timestamps = timestamps;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }
}
