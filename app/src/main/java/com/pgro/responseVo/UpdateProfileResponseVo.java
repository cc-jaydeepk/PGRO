package com.pgro.responseVo;

public class UpdateProfileResponseVo {

    public UpdateUser user;
    public String message;
    public int statusCode;

    public UpdateUser getUser() {return user;}
    public void setUser(UpdateUser user) {this.user = user;}

    public String getMessage() {return message;}
    public void setMessage(String message) {this.message = message;}

    public int getStatusCode() {return statusCode;}
    public void setStatusCode(int statusCode) {this.statusCode = statusCode;}
}
