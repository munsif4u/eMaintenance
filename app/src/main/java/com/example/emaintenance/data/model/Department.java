package com.example.emaintenance.data.model;

import androidx.annotation.NonNull;

public class Department {
    private String id;
    private String siteId;
    private String floorId;
    private String name;
    private String description;

    public Department(){

    }

    public Department(String id, String siteId, String floorId, String name, String description) {
        this.id = id;
        this.siteId = siteId;
        this.floorId = floorId;
        this.name = name;
        this.description = description;
    }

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

    public String getFloorId() {
        return floorId;
    }

    public void setFloorId(String floorId) {
        this.floorId = floorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @NonNull
    @Override
    public String toString() {
        return "Department{" +
                "id='" + id + '\'' +
                ", siteId='" + siteId + '\'' +
                ", floorId='" + floorId + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
