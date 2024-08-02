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


    @SerializedName("image")
    private String image;

    @SerializedName("imageUrl")
    private String imageUrl;

    @SerializedName("datetime")
    private String datetime;

    @SerializedName("pest_disease")
    private String pest_disease;

    @SerializedName("cropType")
    private String cropType;

    @SerializedName("drilling_date")
    private String drilling_date;

    public String getDrilling_date() {
        return drilling_date;
    }

    public void setDrilling_date(String drilling_date) {
        this.drilling_date = drilling_date;
    }

    public String getSoil_type_text() {
        return soil_type_text;
    }

    public void setSoil_type_text(String soil_type_text) {
        this.soil_type_text = soil_type_text;
    }

    @SerializedName("soil_type_text")
    private String soil_type_text;



    public String getOther_useful() {
        return other_useful;
    }

    public void setOther_useful(String other_useful) {
        this.other_useful = other_useful;
    }

    @SerializedName("other_useful")
    private String other_useful;

    public String getSprays_treatments() {
        return sprays_treatments;
    }

    public void setSprays_treatments(String sprays_treatments) {
        this.sprays_treatments = sprays_treatments;
    }

    @SerializedName("sprays_treatments")
    private String sprays_treatments;

    /*public String getSoil_type_id() {
        return soil_type_id;
    }

    public void setSoil_type_id(String soil_type_id) {
        this.soil_type_id = soil_type_id;
    }*/

    /*@SerializedName("soil_type_id")
    private String soil_type_id;*/

    @SerializedName("soil_type")
    private String soil_type;

    public String getSoil_type() {
        return soil_type;
    }

    public void setSoil_type(String soil_type) {
        this.soil_type = soil_type;
    }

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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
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
        sb.append(", image='").append(image).append('\'');
        sb.append(", datetime='").append(datetime).append('\'');
        sb.append(", pest_disease='").append(pest_disease).append('\'');
        sb.append(", drilling_date='").append(drilling_date).append('\'');
//        sb.append(", soil_type_id='").append(soil_type_id).append('\'');
        sb.append(", soil_type='").append(soil_type).append('\'');
        sb.append(", cropType='").append(cropType).append('\'');
        sb.append(", soil_type_text='").append(soil_type_text).append('\'');
        sb.append(", sprays_treatments='").append(sprays_treatments).append('\'');
        sb.append(", other_useful='").append(other_useful).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
