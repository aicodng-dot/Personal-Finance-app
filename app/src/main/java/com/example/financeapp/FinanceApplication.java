package com.example.financeapp;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;

import com.example.financeapp.data.PrefsManager;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class FinanceApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();

        // Initialize PrefsManager and apply theme
        PrefsManager prefsManager = new PrefsManager(this);
        prefsManager.init(); // Handles first-run currency detection

        int themeMode = prefsManager.getTheme();
        AppCompatDelegate.setDefaultNightMode(themeMode);
    }
}
