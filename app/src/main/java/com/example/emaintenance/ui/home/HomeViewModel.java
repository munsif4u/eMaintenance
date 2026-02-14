package com.example.emaintenance.ui.home;

public class HomeViewModel {

    String wo_priority, wo_time, wo_status, wo_category, wo_description, user, departmentName, floorName;

    public HomeViewModel(String wo_priority, String wo_time, String wo_status, String wo_category, String wo_description, String user, String departmentName, String floorName) {
        this.wo_priority = wo_priority;
        this.wo_time = wo_time;
        this.wo_status = wo_status;
        this.wo_category = wo_category;
        this.wo_description = wo_description;
        this.user = user;
        this.departmentName = departmentName;
        this.floorName = floorName;
    }

    public String getWo_priority() {
        return wo_priority;
    }

    public void setWo_priority(String wo_priority) {
        this.wo_priority = wo_priority;
    }

    public String getWo_time() {
        return wo_time;
    }

    public void setWo_time(String wo_time) {
        this.wo_time = wo_time;
    }

    public String getWo_status() {
        return wo_status;
    }

    public void setWo_status(String wo_status) {
        this.wo_status = wo_status;
    }

    public String getWo_category() {
        return wo_category;
    }

    public void setWo_category(String wo_category) {
        this.wo_category = wo_category;
    }

    public String getWo_description() {
        return wo_description;
    }

    public void setWo_description(String wo_description) {
        this.wo_description = wo_description;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getDepartment() {
        return departmentName;
    }

    public void setDepartment(String department) {
        this.departmentName = department;
    }

    public String getFloor() {
        return floorName;
    }

    public void setFloor(String floor) {
        this.floorName = floor;
    }
}
