package com.pgro.responseVo;

public class UpdateUser {
    private int id;
    private String name;
    private String email;
    private String businessName;
    private String phone;
    private String status;
    private String device_type;
    private String platform_type;
    private String device_token;
    private int email_me;
    private int call_me;
    private int text_me;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getBusinessName() {return businessName;}
    public void setBusinessName(String businessName) {this.businessName = businessName;}

    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}

    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}

    public String getDevice_type() {return device_type;}
    public void setDevice_type(String device_type) {this.device_type = device_type;}

    public String getPlatform_type() {return platform_type;}
    public void setPlatform_type(String platform_type) {this.platform_type = platform_type;}

    public String getDevice_token() {return device_token;}
    public void setDevice_token(String device_token) {this.device_token = device_token;}

    public int getEmail_me() {return email_me;}
    public void setEmail_me(int email_me) {this.email_me = email_me;}

    public int getCall_me() {return call_me;}
    public void setCall_me(int call_me) {this.call_me = call_me;}

    public int getText_me() {return text_me;}
    public void setText_me(int text_me) {this.text_me = text_me;}
}
