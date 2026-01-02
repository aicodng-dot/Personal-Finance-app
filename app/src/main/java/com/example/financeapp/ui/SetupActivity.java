package com.example.financeapp.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.financeapp.R;
import com.example.financeapp.data.Account;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SetupActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "FinanceAppPrefs";
    private static final String KEY_IS_FIRST_RUN = "isFirstRun";

    private AccountViewModel viewModel;
    private EditText editAmount;
    private FloatingActionButton fabNext;
    private TextView btnSkip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean isFirstRun = prefs.getBoolean(KEY_IS_FIRST_RUN, true);

        if (!isFirstRun) {
            navigateToMain();
            return;
        }

        setContentView(R.layout.activity_setup);

        viewModel = new ViewModelProvider(this).get(AccountViewModel.class);

        // Initialize Views
        editAmount = findViewById(R.id.edit_amount);
        fabNext = findViewById(R.id.fab_next);
        btnSkip = findViewById(R.id.btn_skip);

        // Set Click Listeners
        fabNext.setOnClickListener(v -> {
            String amountStr = editAmount.getText().toString().trim();
            double amount = 0;

            if (!TextUtils.isEmpty(amountStr)) {
                try {
                    amount = Double.parseDouble(amountStr);
                } catch (NumberFormatException e) {
                    editAmount.setError("Invalid amount");
                    return;
                }
            }

            saveAndNavigate(prefs, amount);
        });

        btnSkip.setOnClickListener(v -> {
            saveAndNavigate(prefs, 0.0);
        });
    }

    private void saveAndNavigate(SharedPreferences prefs, double amount) {
        // Save Wallet Account
        viewModel.insertAccount(new Account("Wallet", "Cash", amount, R.drawable.ic_wallet));

        // Create default "My Bank" account
        viewModel.insertAccount(new Account("My bank", "Savings account", 0.00, R.drawable.ic_bank));

        // Update Prefs
        prefs.edit().putBoolean(KEY_IS_FIRST_RUN, false).apply();

        navigateToMain();
    }

    private void navigateToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
