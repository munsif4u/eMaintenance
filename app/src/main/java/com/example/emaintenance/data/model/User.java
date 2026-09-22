package com.example.emaintenance.data.model;

import androidx.annotation.NonNull;

public class User {

    public static final String ROLE_USER = "USER";
    public static final String ROLE_TECHNICIAN = "TECHNICIAN";
    public static final String ROLE_ADMIN = "ADMIN";
    private String id;
    private String name;
    private String email;
    private String phone;
    private String role;      // USER, TECHNICIAN, ADMIN
    private String departmentId;
    private String siteId;

    public User() {
    }
    public User(String id,
                String name,
                String email,
                String phone,
                String role,
                String departmentId,
                String siteId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.departmentId = departmentId;
        this.siteId = siteId;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }

    public String getRole() {
        return role;
    }
    public void setId(String id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public String getDepartmentId() {
        return departmentId;
    }
    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
    public String getSiteId() {
        return siteId;
    }
    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }


    @NonNull
    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", siteId='" + siteId + '\'' +
                '}';
    }

}
