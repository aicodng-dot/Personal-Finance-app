package com.example.financeapp.ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;

import com.example.financeapp.data.FinanceRepository;
import com.example.financeapp.data.Transaction;

import java.util.Calendar;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class HomeViewModel extends ViewModel {

    private final FinanceRepository repository;
    private final LiveData<List<Transaction>> transactions;
    private final LiveData<Double> incomeValue;
    private final LiveData<Double> expenseValue;
    private final LiveData<List<com.example.financeapp.data.Account>> accounts;

    private final MediatorLiveData<String> totalBalance = new MediatorLiveData<>();
    private final MediatorLiveData<String> totalIncome = new MediatorLiveData<>();
    private final MediatorLiveData<String> totalExpense = new MediatorLiveData<>();
    private final MediatorLiveData<String> currentBalance = new MediatorLiveData<>();

    @Inject
    public HomeViewModel(FinanceRepository repository) {
        this.repository = repository;
        this.transactions = repository.getAllTransactions();

        // Calculate current month range
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        long start = calendar.getTimeInMillis();

        calendar.add(Calendar.MONTH, 1);
        calendar.add(Calendar.MILLISECOND, -1);
        long end = calendar.getTimeInMillis();

        this.incomeValue = repository.getTotalIncome(start, end);
        this.expenseValue = repository.getTotalExpense(start, end);
        this.accounts = repository.getAllAccounts();

        setupCalculations();
    }

    private void setupCalculations() {
        // Calculate Total Balance from Accounts
        totalBalance.addSource(accounts, accountList -> {
            double sum = 0;
            if (accountList != null) {
                for (com.example.financeapp.data.Account acc : accountList) {
                    sum += acc.balance;
                }
            }
            totalBalance.setValue(String.format("$%,.2f", sum));
            updateCurrentBalance();
        });

        // Calculate Total Income
        totalIncome.addSource(incomeValue, value -> {
             double val = value != null ? value : 0.0;
             totalIncome.setValue(String.format("$%,.2f", val));
             updateCurrentBalance();
        });

        // Calculate Total Expense
        totalExpense.addSource(expenseValue, value -> {
             double val = value != null ? value : 0.0;
             totalExpense.setValue(String.format("$%,.2f", val));
             updateCurrentBalance();
        });
    }

    private void updateCurrentBalance() {
         // Current Balance logic: In many apps, "Balance" on the card might just be the Total Balance.
         // However, the screenshot shows "Total Balance" ($21k), "Income" ($12k), "Expenses" ($925) and "Balance" ($11k).
         // This implies "Balance" = Income - Expenses? Or Balance for the month?
         // $12,000 - $925 = $11,075. So "Balance" here is (Income - Expense).

         Double inc = incomeValue.getValue();
         Double exp = expenseValue.getValue();
         double net = (inc != null ? inc : 0.0) - (exp != null ? exp : 0.0);
         currentBalance.setValue(String.format("$%,.2f", net));
    }

    public LiveData<List<Transaction>> getTransactions() {
        return transactions;
    }

    public LiveData<String> getTotalBalance() { return totalBalance; }
    public LiveData<String> getTotalIncome() { return totalIncome; }
    public LiveData<String> getTotalExpense() { return totalExpense; }
    public LiveData<String> getCurrentBalance() { return currentBalance; }
}
