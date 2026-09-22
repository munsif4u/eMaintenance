package com.example.emaintenance.data.model;

import androidx.annotation.NonNull;

public class Building {
    private String id;
    private String siteId;
    private String name;
    private String code;
    private String description;
    private int totalFloors;
    private boolean active;

    public Building() {

    }

    public Building(String id, String siteId, String name, String code, String description, int totalFloors, boolean active) {
        this.id = id;
        this.siteId = siteId;
        this.name = name;
        this.code = code;
        this.description = description;
        this.totalFloors = totalFloors;
        this.active = active;
    }
    // Getters and setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSiteId() {
        return siteId;
    }

    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTotalFloors() {
        return totalFloors;
    }

    public void setTotalFloors(int totalFloors) {
        this.totalFloors = totalFloors;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @NonNull
    @Override
    public String toString() {
        return "Building{" + "id='" + id + '\'' + ", siteId='" + siteId + '\'' + ", name='" + name + '\'' + ", code='" + code + '\'' + ", description='" + description + '\'' + ", totalFloors=" + totalFloors + ", active=" + active + '}';
    }

}
