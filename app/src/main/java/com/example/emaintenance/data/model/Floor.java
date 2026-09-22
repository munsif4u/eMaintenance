package com.example.emaintenance.data.model;

import androidx.annotation.NonNull;

public class Floor {

        private String id;
        private String siteId;
        private String floorName;
        private int floorNumber;

        public Floor() {
        }

        public Floor(String id, String siteId, int floorNumber, String floorName) {
            this.id = id;
            this.siteId = siteId;
            this.floorNumber = floorNumber;
            this.floorName = floorName;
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
        public int getFloorNumber() {
            return floorNumber;
        }
        public void setFloorNumber(int floorNumber) {
            this.floorNumber = floorNumber;
        }
        public String getFloorName() {
            return floorName;
        }
        public void setFloorName(String floorName) {
            this.floorName = floorName;
        }


        @NonNull
        @Override
        public String toString() {
            return "Floor{" +
                    "id='" + id + '\'' +
                    ", siteId='" + siteId + '\'' +
                    ", floorNumber=" + floorNumber +
                    ", floorName='" + floorName + '\'' +
                    '}';

        }
}
