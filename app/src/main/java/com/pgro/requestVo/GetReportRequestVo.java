package com.pgro.requestVo;


import com.google.gson.annotations.SerializedName;

public class GetReportRequestVo {

    @SerializedName("userId")
    private int userId;

    @SerializedName("deviceType")
    private int deviceType;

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


    @Override
    public String toString() {

        final StringBuilder sb = new StringBuilder("{");
        sb.append("userId='").append(userId).append('\'');
        sb.append(", deviceType='").append(deviceType).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
