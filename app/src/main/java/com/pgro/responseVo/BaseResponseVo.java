package com.pgro.responseVo;


import com.google.gson.annotations.SerializedName;

public class BaseResponseVo {

    @SerializedName("message")
    private String message = "";

    @SerializedName("statusCode")
    private int statusCode = 0;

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
