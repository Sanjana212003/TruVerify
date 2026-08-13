package com.truverify.model;

public class User {

    private String customerId;
    private String name;
    private String email;
    private String mobile;
    private String username;
    private String password;
    private String dob;
    private String kycStatus;
    private String faceData;

    // ================= CUSTOMER ID =================

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    // ================= NAME =================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ================= EMAIL =================

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // ================= MOBILE =================

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    // ================= USERNAME =================

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // ================= PASSWORD =================

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // ================= DOB =================

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    // ================= KYC STATUS =================

    public String getKycStatus() {
        return kycStatus;
    }

    public void setKycStatus(String kycStatus) {
        this.kycStatus = kycStatus;
    }

    // ================= FACE DATA =================

    public String getFaceData() {
        return faceData;
    }

    public void setFaceData(String faceData) {
        this.faceData = faceData;
    }
}