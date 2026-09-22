package com.example.emaintenance.data.model;

import androidx.annotation.NonNull;

public class Site {
    private String id;
    private String name;
    private String location;


    public Site() {
    }
    public Site(String id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }



    @NonNull
    @Override
    public String toString() {
        return "Site{" +
                "id='" + id + '\'' +
                ", siteName='" + name + '\'' +
                ", siteLocation='" + location + '\'' +
                '}';
    }
}
