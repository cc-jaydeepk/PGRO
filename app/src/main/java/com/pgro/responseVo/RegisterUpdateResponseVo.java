package com.pgro.responseVo;

public class RegisterUpdateResponseVo {


    private RegisterUser user;
    private String authToken;
    private String message;

    private int userId;
    private int statusCode;

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public RegisterUser getUser() {
        return user;
    }

    public void setUser(RegisterUser user) {
        this.user = user;
    }

    public String getAuthToken() { return authToken; }
    public void setAuthToken(String value) { this.authToken = value; }

    public String getMessage() { return message; }
    public void setMessage(String value) { this.message = value; }

    public int getStatusCode() {return statusCode;}

    public void setStatusCode(int statusCode) {this.statusCode = statusCode;}


}
