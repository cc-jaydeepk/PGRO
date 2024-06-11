package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;

public class LogoutRequestVo {
    @SerializedName("authToken")
    private String authToken = "";

    public String getAuthToken() {return authToken;}
    public void setAuthToken(String authToken) {this.authToken = authToken;}

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("{");
        sb.append("authToken='").append(authToken).append('\'');

        sb.append('}');
        return sb.toString();
    }
}
