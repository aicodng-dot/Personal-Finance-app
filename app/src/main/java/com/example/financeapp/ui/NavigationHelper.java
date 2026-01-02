package com.example.financeapp.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

public class NavigationHelper {

    public static void setupSettingsNavigation(Activity activity, View settingsIcon) {
        if (settingsIcon != null) {
            settingsIcon.setOnClickListener(v -> {
                Intent intent = new Intent(activity, SettingsActivity.class);
                activity.startActivity(intent);
            });
        }
    }
}
