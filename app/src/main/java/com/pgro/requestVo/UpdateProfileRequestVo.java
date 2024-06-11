package com.pgro.requestVo;

import com.google.gson.annotations.SerializedName;
import com.pgro.app.Constants;

public class UpdateProfileRequestVo {

    @SerializedName("name")
    private String name = "";

    @SerializedName("email")
    private String email = "";



    @SerializedName("phone")
    private String phone = "";

    @SerializedName("email_me")
    private int email_me = 0;

    @SerializedName("call_me")
    private int call_me = 0;

    @SerializedName("text_me")
    private int text_me = 0;

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}

    public int getEmail_me() {return email_me;}
    public void setEmail_me(int email_me) {this.email_me = email_me;}

    public int getCall_me() {return call_me;}
    public void setCall_me(int call_me) {this.call_me = call_me;}

    public int getText_me() {return text_me;}
    public void setText_me(int text_me) {this.text_me = text_me;}

    @Override
    public String toString() {

        final StringBuilder sb = new StringBuilder("{");
        sb.append("name='").append(name).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", phone='").append(phone).append('\'');
        sb.append(", email_me='").append(email_me).append('\'');
        sb.append(", call_me='").append(call_me).append('\'');
        sb.append(", text_me='").append(text_me).append('\'');

        sb.append('}');
        return sb.toString();
    }
}
