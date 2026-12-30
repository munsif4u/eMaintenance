package com.example.emaintenance.data.model;

import java.util.List;

public class Site {
    private String id, name, address, state, ownerId;
    private List<Floor> floors;
    private List<String> categories;

    public Site() {} // Firestore
    public Site(String id, String name, String address, String state,
                List<Floor> floors, List<String> categories) {
        this.id = id; this.name = name; this.address = address; this.state = state;
        this.floors = floors; this.categories = categories;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getState() { return state; }
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public List<Floor> getFloors() { return floors; }
    public List<String> getCategories() { return categories; }
}
