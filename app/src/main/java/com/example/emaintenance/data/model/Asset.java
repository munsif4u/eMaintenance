package com.example.emaintenance.data.model;

import androidx.annotation.NonNull;

public class Asset {

        private String id;

        // Basic Info
        private String assetCode;
        private String name;
        private String type;
        private String manufacturer;
        private String modelNumber;
        private String serialNumber;
        private String description;

        // Status
        private String status;
        private String health;
        private long purchaseDate;
        private long warrantyExpiryDate;

        // Location
        private String siteId;
        private String buildingId;
        private String floorId;
        private String departmentId;
        private String roomId;

        // Audit
        private long createdAt;
        private long updatedAt;

        public Asset() {
        }

    public Asset(String id, String assetCode,
                 String name, String type,
                 String manufacturer,
                 String modelNumber,
                 String serialNumber,
                 String description,
                 String status,
                 String health,
                 long purchaseDate,
                 long warrantyExpiryDate,
                 String siteId,
                 String buildingId,
                 String floorId,
                 String departmentId,
                 String roomId,
                 long createdAt,
                 long updatedAt) {
        this.id = id;
        this.assetCode = assetCode;
        this.name = name;
        this.type = type;
        this.manufacturer = manufacturer;
        this.modelNumber = modelNumber;
        this.serialNumber = serialNumber;
        this.description = description;
        this.status = status;
        this.health = health;
        this.purchaseDate = purchaseDate;
        this.warrantyExpiryDate = warrantyExpiryDate;
        this.siteId = siteId;
        this.buildingId = buildingId;
        this.floorId = floorId;
        this.departmentId = departmentId;
        this.roomId = roomId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @NonNull
    @Override
    public String toString() {
        return "Asset{" +
                "id='" + id + '\'' +
                ", assetCode='" + assetCode + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", modelNumber='" + modelNumber + '\'' +
                ", serialNumber='" + serialNumber + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                ", health='" + health + '\'' +
                ", purchaseDate=" + purchaseDate +
                ", warrantyExpiryDate=" + warrantyExpiryDate +
                ", siteId='" + siteId + '\'' +
                ", buildingId='" + buildingId + '\'' +
                ", floorId='" + floorId + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", roomId='" + roomId + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}