package com.example;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;

public class eMaintenance extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
    }
}
