package com.example.emaintenance.data.model;

import androidx.annotation.NonNull;

public class Attachment {

    private String id;
    private String complaintId;

    private String imageUrl;
    private String uploadedBy;
    private long uploadedAt;

    public Attachment() {
    }
    public Attachment(String id, String complaintId, String imageUrl, String uploadedBy, long uploadedAt) {
        this.id = id;
        this.complaintId = complaintId;
        this.imageUrl = imageUrl;
        this.uploadedBy = uploadedBy;
        this.uploadedAt = uploadedAt;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getComplaintId() {
        return complaintId;
    }
    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
    }
    public String getImageUrl() {
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    public String getUploadedBy() {
        return uploadedBy;
    }
    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }
    public long getUploadedAt() {
        return uploadedAt;
    }
    public void setUploadedAt(long uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
    @NonNull
    @Override
    public String toString() {
        return "Attachment{" +
                "id='" + id + '\'' +
                ", complaintId='" + complaintId + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", uploadedBy='" + uploadedBy + '\'' +
                ", uploadedAt=" + uploadedAt +
                '}';
    }
}
