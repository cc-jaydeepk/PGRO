package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;
import com.pgro.app.Constants;


public class RegisterVo {

    @SerializedName("name")
    private String name = "";

    @SerializedName("email")
    private String email = "";

    @SerializedName("password")
    private String password = "";

    @SerializedName("password_confirmation")
    private String password_confirmation = "";

    @SerializedName("phone")
    private int phone = 0;

    @SerializedName("businessname")
    private String businessname = "";

    @SerializedName("deviceId")
    private String deviceId = "";

    @SerializedName("device_type")
    private int deviceType = 0;



    @SerializedName("platformType")
    private int platformType = Constants.PLATFORM_TYPE;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBusinessname() {
        return businessname;
    }

    public void setBusinessname(String businessname) {
        this.businessname = businessname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword_confirmation() {
        return password_confirmation;
    }

    public void setPassword_confirmation(String password_confirmation) {
        this.password_confirmation = password_confirmation;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public int getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(int deviceType) {
        this.deviceType = deviceType;
    }

    public void setPlatformType(int platformType) {
        this.platformType = platformType;
    }

    public int getPlatformType() {
        return platformType;
    }

    @Override
    public String toString() {

        final StringBuilder sb = new StringBuilder("{");
        sb.append("name='").append(name).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", password='").append(password).append('\'');
        sb.append(", password_confirmation='").append(password_confirmation).append('\'');
        sb.append(", phone='").append(phone).append('\'');
        sb.append(", businessname='").append(businessname).append('\'');
        sb.append(", deviceId='").append(deviceId).append('\'');
        sb.append(", deviceType='").append(deviceType).append('\'');
        sb.append(", platformType='").append(platformType).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
