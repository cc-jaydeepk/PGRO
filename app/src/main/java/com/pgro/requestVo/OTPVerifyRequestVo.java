package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;

public class OTPVerifyRequestVo {
    @SerializedName("email")
    private String email = "";


    @SerializedName("otp")
    private String otp = "";

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("{");
        sb.append("email='").append(email).append('\'');
        sb.append(", otp='").append(otp).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
