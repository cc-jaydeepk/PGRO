package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;

public class LoginRequestVo {

    @SerializedName("email")
    private String email = "";

    @SerializedName("password")
    private String password = "";



    @SerializedName("device_type")
    private int device_type = 0;

    @SerializedName("deviceId")
    private String deviceId = "";

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getDevice_type() {
        return device_type;
    }

    public void setDevice_type(int device_type) {
        this.device_type = device_type;
    }


    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("{");
        sb.append("email='").append(email).append('\'');
        sb.append(", password='").append(password).append('\'');
        sb.append(", deviceId='").append(deviceId).append('\'');
        sb.append(", device_type='").append(device_type).append('\'');
        sb.append('}');
        return sb.toString();
    }

}
