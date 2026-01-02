package com.example.financeapp.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.financeapp.R;
import com.example.financeapp.data.PrefsManager;

public class SettingsActivity extends AppCompatActivity {

    private PrefsManager prefsManager;
    private TextView tvCurrentCurrency;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        prefsManager = new PrefsManager(this);

        setupToolbar();
        setupCurrency();
        setupTheme();
    }

    private void setupToolbar() {
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }

    private void setupCurrency() {
        tvCurrentCurrency = findViewById(R.id.tv_current_currency);
        updateCurrencyDisplay();

        findViewById(R.id.layout_currency).setOnClickListener(v -> showCurrencyDialog());
    }

    private void updateCurrencyDisplay() {
        tvCurrentCurrency.setText(prefsManager.getCurrency());
    }

    private void showCurrencyDialog() {
        final String[] currencies = {"$", "€", "£", "¥", "₹", "TZS", "KES", "UGX", "RWF"};

        new AlertDialog.Builder(this, R.style.Theme_FinanceApp_Dialog)
                .setTitle(getString(R.string.select_currency))
                .setItems(currencies, (dialog, which) -> {
                    prefsManager.setCurrency(currencies[which]);
                    updateCurrencyDisplay();
                })
                .show();
    }

    private void setupTheme() {
        int currentTheme = prefsManager.getTheme();

        if (currentTheme == AppCompatDelegate.MODE_NIGHT_NO) {
            findViewById(R.id.rb_light).performClick();
        } else if (currentTheme == AppCompatDelegate.MODE_NIGHT_YES) {
            findViewById(R.id.rb_dark).performClick();
        } else {
            findViewById(R.id.rb_system).performClick();
        }

        findViewById(R.id.radio_group_theme).setOnCheckedChangeListener((group, checkedId) -> {
            int mode;
            if (checkedId == R.id.rb_light) {
                mode = AppCompatDelegate.MODE_NIGHT_NO;
            } else if (checkedId == R.id.rb_dark) {
                mode = AppCompatDelegate.MODE_NIGHT_YES;
            } else {
                mode = AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM;
            }

            prefsManager.setTheme(mode);
            AppCompatDelegate.setDefaultNightMode(mode);
        });
    }
}
