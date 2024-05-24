package com.pgro.responseVo;

public class LoginResponse {

    private User user;
    private String authToken;
    private String message;
    private int statusCode;

    public User getUser() {return user;}
    public void setUser(User value) {this.user = value;}

    public String getAuthToken() {return authToken;}
    public void setAuthToken(String value) {this.authToken = value;}

    public String getMessage() {return message;}
    public void setMessage(String value) {this.message = value;}

    public int getStatusCode() {return statusCode;}
    public void setStatusCode(int statusCode) {this.statusCode = statusCode;}

}
