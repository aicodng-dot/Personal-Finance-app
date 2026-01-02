package com.example.financeapp.ui.transfer;

import androidx.lifecycle.ViewModel;

import com.example.financeapp.data.Account;
import com.example.financeapp.data.FinanceRepository;
import com.example.financeapp.data.Transaction;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class TransferViewModel extends ViewModel {

    private final FinanceRepository repository;

    @Inject
    public TransferViewModel(FinanceRepository repository) {
        this.repository = repository;
    }

    public void transfer(Account source, Account dest, double amount, long date) {
        if (source == null || dest == null) return;

        repository.execute(() -> {
            // Update source
            source.balance -= amount;
            repository.updateAccount(source);

            // Record Expense transaction on source
            // Note: We might need a "TRANSFER_OUT" type or just EXPENSE
            Transaction tOut = new Transaction(
                "Transfer to " + dest.name,
                amount,
                "EXPENSE",
                date,
                getDayName(date),
                getDateString(date),
                source.id
            );
            repository.insertTransaction(tOut);

            // Update dest
            dest.balance += amount;
            repository.updateAccount(dest);

            // Record Income transaction on dest
            Transaction tIn = new Transaction(
                "Transfer from " + source.name,
                amount,
                "INCOME",
                date,
                getDayName(date),
                getDateString(date),
                dest.id
            );
            repository.insertTransaction(tIn);

        });
    }

    // Helpers for date formatting
    private String getDayName(long date) {
        return new SimpleDateFormat("EEEE", Locale.getDefault()).format(new Date(date));
    }

    private String getDateString(long date) {
        return new SimpleDateFormat("MMM. yyyy", Locale.getDefault()).format(new Date(date));
    }
}
