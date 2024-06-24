package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;

public class ChangePasswordReqVo {

    @SerializedName("old_password")
    private String old_password = "";

    @SerializedName("password")
    private String password = "";

    @SerializedName("password_confirmation")
    private String password_confirmation = "";

    public String getOld_password() {
        return old_password;
    }

    public void setOld_password(String old_password) {
        this.old_password = old_password;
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

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("{");
        sb.append("old_password='").append(old_password).append('\'');
        sb.append(", password='").append(password).append('\'');
        sb.append(", password_confirmation='").append(password_confirmation).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
