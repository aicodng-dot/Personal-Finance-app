package com.example.financeapp.ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.example.financeapp.data.Account;
import com.example.financeapp.data.Category;
import com.example.financeapp.data.FinanceRepository;
import com.example.financeapp.data.Transaction;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class AddTransactionViewModel extends ViewModel {

    private final FinanceRepository repository;
    private final LiveData<List<Account>> accounts;
    private final LiveData<List<Category>> allCategories;

    @Inject
    public AddTransactionViewModel(FinanceRepository repository) {
        this.repository = repository;
        this.accounts = repository.getAllAccounts();
        this.allCategories = repository.getAllCategories();
    }

    public void checkAndSeedCategories() {
        // Simple check: if categories are empty, seed them.
        // Note: getAllCategories returns LiveData, so we can't synchronously check here easily without observing.
        // However, standard practice might be to seed on App start.
        // For this specific scope, we rely on the repository or a fire-and-forget seed if we suspect empty.
        // Let's just blindly try to seed if we want to be safe, but that duplicates data if not careful.
        // Better approach: The repository could have a 'seed if empty' method.
        // Or we rely on the UI observing it and calling seed.
    }

    public LiveData<List<Account>> getAccounts() {
        return accounts;
    }

    public LiveData<List<Category>> getCategories(boolean isIncome) {
        return Transformations.map(allCategories, categories -> {
            if (categories == null) return new ArrayList<>();
            List<Category> filtered = new ArrayList<>();
            for (Category c : categories) {
                if (c.isIncome == isIncome) {
                    filtered.add(c);
                }
            }
            return filtered;
        });
    }

    public void saveTransaction(String title, double amount, String type, long date, Account account, Category category) {
        if (account == null) return;

        repository.execute(() -> {
            // Update account balance
            if ("INCOME".equals(type)) {
                account.balance += amount;
            } else {
                account.balance -= amount;
            }
            repository.updateAccount(account);

            // Create Transaction
            String dayName = new SimpleDateFormat("EEEE", Locale.getDefault()).format(new Date(date));
            String dateString = new SimpleDateFormat("MMM. yyyy", Locale.getDefault()).format(new Date(date));

            Transaction transaction = new Transaction(
                title.isEmpty() ? (category != null ? category.name : type) : title,
                amount,
                type,
                date,
                dayName,
                dateString,
                account.id
            );
            repository.insertTransaction(transaction);
        });
    }
}
