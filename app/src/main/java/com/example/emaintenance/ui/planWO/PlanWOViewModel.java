package com.example.emaintenance.ui.planWO;

public class PlanWOViewModel {
    String month, date, year, wo_category, asset_type, asset_type_value;

    public PlanWOViewModel(String month, String date, String year, String wo_category, String asset_type, String asset_type_value) {
        this.month = month;
        this.date = date;
        this.year = year;
        this.wo_category = wo_category;
        this.asset_type = asset_type;
        this.asset_type_value = asset_type_value;

    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getWo_category() {
        return wo_category;
    }

    public void setWo_category(String wo_category) {
        this.wo_category = wo_category;
    }

    public String getAsset_type() {
        return asset_type;
    }

    public void setAsset_type(String asset_type) {
        this.asset_type = asset_type;
    }

    public String getAsset_type_value() {
        return asset_type_value;
    }

    public void setAsset_type_value(String asset_type_value) {
        this.asset_type_value = asset_type_value;
    }
}
