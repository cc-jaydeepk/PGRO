package com.pgro.responseVo;

public class User {


    private int id;
    private String name;
    private String email;
    private String businessName;
    private String uuid;
    private String phone;
    private int email_me;
    private int call_me;
    private int text_me;



    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() { return name; }
    public void setName(String value) { this.name = value; }

    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String value) { this.businessName = value; }

    public String getUUID() { return uuid; }
    public void setUUID(String value) { this.uuid = value; }

    public String getPhone() { return phone; }
    public void setPhone(String value) { this.phone = value; }

    public String getUuid() {return uuid;}
    public void setUuid(String uuid) {this.uuid = uuid;}

    public int getEmail_me() {return email_me;}
    public void setEmail_me(int email_me) {this.email_me = email_me;}

    public int getCall_me() {return call_me;}
    public void setCall_me(int call_me) {this.call_me = call_me;}

    public int getText_me() {return text_me;}
    public void setText_me(int text_me) {this.text_me = text_me;}



}
