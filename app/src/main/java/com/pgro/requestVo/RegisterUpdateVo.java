package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;
import com.pgro.app.Constants;


public class RegisterUpdateVo {

    @SerializedName("name")
    private String name = "";

    @SerializedName("email")
    private String email = "";

    @SerializedName("password")
    private String password = "";

    @SerializedName("password_confirmation")
    private String password_confirmation = "";

    @SerializedName("deviceId")
    private String deviceId = "";


    @SerializedName("platformType")
    private int platformType = Constants.PLATFORM_TYPE;

    @SerializedName("device_type")
    private int device_type = 0;

    @SerializedName("email_me")
    private int email_me = 0;

    @SerializedName("call_me")
    private int call_me = 0;

    @SerializedName("text_me")
    private int text_me = 0;

    public int getEmail_me() {
        return email_me;
    }

    public void setEmail_me(int email_me) {
        this.email_me = email_me;
    }

    public int getCall_me() {
        return call_me;
    }

    public void setCall_me(int call_me) {
        this.call_me = call_me;
    }

    public int getText_me() {
        return text_me;
    }

    public void setText_me(int text_me) {
        this.text_me = text_me;
    }
/* @SerializedName("email_me")
    private Boolean email_me = false;

    @SerializedName("call_me")
    private Boolean call_me = false;

    @SerializedName("text_me")
    private Boolean text_me = false;*/

    @SerializedName("phone")
    private String phone = "0";



    @SerializedName("business_name")
    private String business_name = "0";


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

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setPlatformType(int platformType) {
        this.platformType = platformType;
    }

    public int getPlatformType() {
        return platformType;
    }

    public int getDevice_type() {
        return device_type;
    }

    public void setDevice_type(int device_type) {
        this.device_type = device_type;
    }



    public String getBusiness_name() {
        return business_name;
    }

    public void setBusiness_name(String business_name) {
        this.business_name = business_name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }




   /* public int getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(int deviceType) {
        this.deviceType = deviceType;
    }*/


    @Override
    public String toString() {

        final StringBuilder sb = new StringBuilder("{");
        sb.append("name='").append(name).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", password='").append(password).append('\'');
        sb.append(", password_confirmation='").append(password_confirmation).append('\'');
        sb.append(", deviceId='").append(deviceId).append('\'');
        sb.append(", platformType='").append(platformType).append('\'');
        sb.append(", device_type='").append(device_type).append('\'');
        sb.append(", email_me='").append(email_me).append('\'');
        sb.append(", call_me='").append(call_me).append('\'');
        sb.append(", text_me='").append(text_me).append('\'');
        sb.append(", business_name='").append(business_name).append('\'');
        sb.append(", phone='").append(phone).append('\'');


        sb.append('}');
        return sb.toString();
    }
}
