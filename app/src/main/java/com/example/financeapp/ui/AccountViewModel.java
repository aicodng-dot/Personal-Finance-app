package com.example.financeapp.ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.financeapp.data.Account;
import com.example.financeapp.data.FinanceRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class AccountViewModel extends ViewModel {

    private final FinanceRepository repository;
    private final LiveData<List<Account>> accounts;

    @Inject
    public AccountViewModel(FinanceRepository repository) {
        this.repository = repository;
        this.accounts = repository.getAllAccounts();
    }

    public LiveData<List<Account>> getAccounts() {
        return accounts;
    }

    public void insertAccount(Account account) {
        repository.execute(() -> repository.insertAccount(account));
    }

    public void updateAccount(Account account) {
        repository.execute(() -> repository.updateAccount(account));
    }
}
