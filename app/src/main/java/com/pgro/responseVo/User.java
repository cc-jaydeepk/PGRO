package com.pgro.responseVo;

public class User {


    private int id;
    private String name;
    private String email;
    private String businessName;
    private String uuid;
    private String phone;
    private int emailMe;
    private int callMe;
    private int textMe;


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

    public int getEmailMe() {return emailMe;}
    public void setEmailMe(int emailMe) {this.emailMe = emailMe;}

    public int getCallMe() {return callMe;}
    public void setCallMe(int callMe) {this.callMe = callMe;}

    public int getTextMe() {return textMe;}
    public void setTextMe(int textMe) {this.textMe = textMe;}


}
