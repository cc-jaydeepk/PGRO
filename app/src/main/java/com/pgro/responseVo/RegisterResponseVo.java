package com.pgro.responseVo;


import com.google.gson.annotations.SerializedName;

public class RegisterResponseVo {

    @SerializedName("userId")
    private int userId = 0;

    @SerializedName("authToken")
    private String authToken = "";

    @SerializedName("message")
    private String message = "";

    @SerializedName("statusCode")
    private int statusCode = 0;


    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getAuthToken() {
        return authToken;
    }

    public void setAuthToken(String authToken) {
        this.authToken = authToken;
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

    @Override
    public String toString() {
        return super.toString();
    }
}
