package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;

public class ForgotPassRequestVo {
    @SerializedName("email")
    private String email = "";

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }



    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("{");
        sb.append("email='").append(email).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
