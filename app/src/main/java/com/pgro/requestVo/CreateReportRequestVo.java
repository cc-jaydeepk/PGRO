package com.pgro.requestVo;


import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class CreateReportRequestVo implements Serializable {

    @SerializedName("userId")
    private int userId;

    @SerializedName("deviceType")
    private int deviceType;

    @SerializedName("farmName")
    private String farmName;

    @SerializedName("fieldName")
    private String fieldName;

    @SerializedName("pestOrDisease")
    private String pestOrDisease;

    @SerializedName("email")
    private String email;

    @SerializedName("notes")
    private String notes;

    @SerializedName("postcode")
    private String postcode;

    @SerializedName("latitude")
    private double latitude;

    @SerializedName("longitude")
    private double longitude;

    @SerializedName("imageUrl")
    private String imageUrl;

    @SerializedName("datetime")
    private String datetime;

    @SerializedName("pest_disease")
    private String pest_disease;

    @SerializedName("cropType")
    private String cropType;


    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(int deviceType) {
        this.deviceType = deviceType;
    }

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getPestOrDisease() {
        return pestOrDisease;
    }

    public void setPestOrDisease(String pestOrDisease) {
        this.pestOrDisease = pestOrDisease;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }


    public String getPest_disease() {
        return pest_disease;
    }

    public void setPest_disease(String pest_disease) {
        this.pest_disease = pest_disease;
    }

    public String getCropType() {
        return cropType;
    }

    public void setCropType(String cropType) {
        this.cropType = cropType;
    }

    @Override
    public String toString() {

        final StringBuilder sb = new StringBuilder("{");
        sb.append("userId='").append(userId).append('\'');
        sb.append(", deviceType='").append(deviceType).append('\'');
        sb.append(", farmName='").append(farmName).append('\'');
        sb.append(", fieldName='").append(fieldName).append('\'');
        sb.append(", pestOrDisease='").append(pestOrDisease).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", notes='").append(notes).append('\'');
        sb.append(", postcode='").append(postcode).append('\'');
        sb.append(", latitude='").append(latitude).append('\'');
        sb.append(", longitude='").append(longitude).append('\'');
        sb.append(", imageUrl='").append(imageUrl).append('\'');
        sb.append(", datetime='").append(datetime).append('\'');
        sb.append(", pest_disease='").append(pest_disease).append('\'');
        sb.append(", cropType='").append(cropType).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
