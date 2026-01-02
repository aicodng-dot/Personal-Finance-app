package com.example.financeapp.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.financeapp.R;
import com.example.financeapp.data.Account;

import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ManageAccountsActivity extends AppCompatActivity {

    private AccountViewModel viewModel;
    private AccountAdapter adapter;
    private TextView totalBalance;
    private Observer<List<Account>> accountObserver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_accounts);

        viewModel = new ViewModelProvider(this).get(AccountViewModel.class);

        RecyclerView recyclerView = findViewById(R.id.recycler_accounts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AccountAdapter(account -> {
            // Step A: Save to database (async)
            viewModel.updateAccount(account);

            // Step B: Immediately calculate and update total balance UI
            updateTotalBalance(adapter.getAccounts());
        });
        recyclerView.setAdapter(adapter);

        totalBalance = findViewById(R.id.text_total_balance);

        accountObserver = accounts -> {
            if (accounts != null) {
                adapter.setAccounts(accounts);
                updateTotalBalance(accounts);
            }
        };

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.getAccounts().observe(this, accountObserver);
    }

    @Override
    protected void onPause() {
        super.onPause();
        viewModel.getAccounts().removeObserver(accountObserver);
    }

    private void updateTotalBalance(List<Account> accounts) {
        if (accounts == null) return;
        double sum = 0;
        for(Account a : accounts) sum += a.balance;
        // Format with 2 decimal places
        totalBalance.setText(String.format(java.util.Locale.US, "$%,.2f", sum));
    }
}
