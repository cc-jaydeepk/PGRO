package com.pgro.network;


public class ApiConstants {


    // timeout config in seconds
    public static final int CONNECT_TIMEOUT = 15;
    public static final int READ_TIMEOUT = 20;
    public static final int WRITE_TIMEOUT = 50;

    //Staging URL
    //public static final String WS_BASE_URL = "https://project-in-progress.com/pgro/api/";
    //Prtiv machine URL
   // public static final String WS_BASE_URL = "http://203.109.113.162:8686/pgro/api/";
   //pip url
   // public static final String WS_BASE_URL = "http://php72.beeworks.in/pgro/api/";
    //Live URL
   //public static final String WS_BASE_URL = "http://pgroapp.org/api/";

    //Staging URL
   //public static final String WS_BASE_URL = "http://14.194.129.238:6932/pgro_staging/api/";


    //Live URL
    public static final String WS_BASE_URL = "https://pgroapp.org/api/";




    public static final String API_REGISTER = "register";
    public static final String API_LOGIN = "login";
    public static final String API_FORGOT_PASSWORD = "forgot-password";
    public static final String API_PRODUCT_UPDATE = "productupdates";
    public static final String API_UPDATE_PROFILE = "update-profile";
    public static final String API_GET_REPORTS = "getreports";
    public static final String API_CREATE_REPORT = "createreport";
    public static final String API_OTP_VERIFY = "opt-verified";
    public static final String API_RESET_PASSWORD = "reset-password";
    public static final String API_CHANGE_PASSWORD = "change-password";
    public static final String API_LOGOUT_USER = "logout";
    public static final String API_DELETE_USER = "delete/";
    public static final String API_GET_PEST_DISEASE = "getPestAndDisease";

    public static final String KEY_AUH_TOKEN = "authToken";

    // WS response status codes
    public static final int RESPONSE_SUCCESS = 1;
    public static final int RESPONSE_FAILURE = 0;
    public static final int RESPONSE_ALREADY_REGISTERED = 1001;

    //default time stamp
    public static final String DEFAULT_TIMESTAMP = "0000-00-00";

}
