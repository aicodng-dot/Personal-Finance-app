package com.example.financeapp.data;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

import java.util.Currency;
import java.util.Locale;

public class PrefsManager {
    private static final String PREF_NAME = "finance_prefs";
    private static final String KEY_CURRENCY = "currency_symbol";
    private static final String KEY_THEME = "app_theme";
    private static final String KEY_IS_FIRST_RUN = "is_first_run";

    private final SharedPreferences prefs;

    public PrefsManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void init() {
        if (isFirstRun()) {
            autoDetectCurrency();
            prefs.edit().putBoolean(KEY_IS_FIRST_RUN, false).apply();
        }
    }

    private boolean isFirstRun() {
        return prefs.getBoolean(KEY_IS_FIRST_RUN, true);
    }

    private void autoDetectCurrency() {
        try {
            Locale locale = Locale.getDefault();
            Currency currency = Currency.getInstance(locale);
            String symbol = currency.getSymbol();
            setCurrency(symbol);
        } catch (Exception e) {
            setCurrency("$"); // Default fallback
        }
    }

    public void setCurrency(String symbol) {
        prefs.edit().putString(KEY_CURRENCY, symbol).apply();
    }

    public String getCurrency() {
        return prefs.getString(KEY_CURRENCY, "$");
    }

    public void setTheme(int themeMode) {
        prefs.edit().putInt(KEY_THEME, themeMode).apply();
    }

    public int getTheme() {
        // Default to MODE_NIGHT_FOLLOW_SYSTEM if not set
        return prefs.getInt(KEY_THEME, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
    }
}
