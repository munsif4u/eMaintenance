package com.example.emaintenance.ui.operations.workorders.mywos;

import androidx.lifecycle.ViewModel;

public class MyWOsViewModel extends ViewModel {
    private String woId;
    private String title;
    private String description;
    private String location;
    private String priority;   // Low, Medium, High
    private String status;     // Pending, Active, Completed
    private String createdDate;
    private String assignedTo;

    public void WorkOrder(String woId, String title, String description,
                          String location, String priority,
                          String status, String createdDate,
                          String assignedTo) {
        this.woId = woId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.priority = priority;
        this.status = status;
        this.createdDate = createdDate;
        this.assignedTo = assignedTo;
    }

    public String getWoId() {
        return woId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getAssignedTo() {
        return assignedTo;
    }
}
