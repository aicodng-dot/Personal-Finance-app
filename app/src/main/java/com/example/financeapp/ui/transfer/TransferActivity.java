package com.example.financeapp.ui.transfer;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.financeapp.R;
import com.example.financeapp.data.Account;
import com.example.financeapp.ui.AccountViewModel;

import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class TransferActivity extends AppCompatActivity {

    private TransferViewModel viewModel;
    private AccountViewModel accountViewModel;
    private List<Account> accounts;

    private Account sourceAccount;
    private Account destAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transfer);

        viewModel = new ViewModelProvider(this).get(TransferViewModel.class);
        accountViewModel = new ViewModelProvider(this).get(AccountViewModel.class);

        EditText editAmount = findViewById(R.id.edit_amount);
        TextView textSource = findViewById(R.id.text_source);
        TextView textDest = findViewById(R.id.text_dest);
        Button btnSave = findViewById(R.id.btn_save);
        Button btnCancel = findViewById(R.id.btn_cancel);

        accountViewModel.getAccounts().observe(this, list -> {
            accounts = list;
            if (accounts != null && !accounts.isEmpty()) {
                // Default selection logic:
                // Source = Wallet (if exists) or first account
                // Dest = Bank (if exists) or second account

                for (Account acc : accounts) {
                    if ("Wallet".equalsIgnoreCase(acc.name)) sourceAccount = acc;
                    if ("My bank".equalsIgnoreCase(acc.name) || "Bank".equalsIgnoreCase(acc.name)) destAccount = acc;
                }

                if (sourceAccount == null) sourceAccount = accounts.get(0);
                if (destAccount == null && accounts.size() > 1) destAccount = accounts.get(1);

                if (sourceAccount != null) textSource.setText(sourceAccount.name);
                if (destAccount != null) textDest.setText(destAccount.name);
            }
        });

        btnSave.setOnClickListener(v -> {
            String amountStr = editAmount.getText().toString();
            if (amountStr.isEmpty()) {
                editAmount.setError("Required");
                return;
            }

            double amount = Double.parseDouble(amountStr);
            if (sourceAccount != null && destAccount != null) {
                viewModel.transfer(sourceAccount, destAccount, amount, System.currentTimeMillis());
                finish();
            } else {
                Toast.makeText(this, "Accounts not loaded", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancel.setOnClickListener(v -> finish());
    }
}
