package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;
import com.pgro.app.Constants;


public class RegisterVo {

    @SerializedName("name")
    private String name = "";

    @SerializedName("email")
    private String email = "";

    @SerializedName("businessname")
    private String businessname = "";

    @SerializedName("deviceId")
    private String deviceId = "";

    @SerializedName("deviceType")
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

    public int getPlatformType() {
        return platformType;
    }

    @Override
    public String toString() {

        final StringBuilder sb = new StringBuilder("{");
        sb.append("name='").append(name).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", businessname='").append(businessname).append('\'');
        sb.append(", deviceId='").append(deviceId).append('\'');
        sb.append(", deviceType='").append(deviceType).append('\'');
        sb.append(", platformType='").append(platformType).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
