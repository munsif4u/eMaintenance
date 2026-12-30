package com.example.emaintenance.data.model;

import java.util.ArrayList;
import java.util.List;

public class Floor {
    private String name;
    private List<String> areas = new ArrayList<>();

    public Floor() {} // Firestore
    public Floor(String name, List<String> areas) {
        this.name = name;
        this.areas = new ArrayList<>(areas);
    }
    public String getName() { return name; }
    public List<String> getAreas() { return areas; }
}