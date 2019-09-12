package com.pgro.requestVo;


import com.google.gson.annotations.SerializedName;
import com.pgro.app.Constants;

public class GetUpdateRequestVo {

    @SerializedName("timestamp")
    private String timestamp = "";

    @SerializedName("userId")
    private int userId = 0;

    @SerializedName("deviceId")
    private String deviceId = "";

    @SerializedName("deviceType")
    private int deviceType = Constants.IS_PHONE;


    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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

    @Override
    public String toString() {

        final StringBuilder sb = new StringBuilder("{");
        sb.append("timestamp='").append(timestamp).append('\'');
        sb.append(", userId='").append(userId).append('\'');
        sb.append(", deviceId='").append(deviceId).append('\'');
        sb.append(", deviceType='").append(deviceType).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
