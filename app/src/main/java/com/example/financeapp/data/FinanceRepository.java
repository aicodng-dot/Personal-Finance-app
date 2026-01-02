package com.example.financeapp.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import javax.inject.Inject;

public class FinanceRepository {
    private final FinanceDao financeDao;
    private final CategoryDao categoryDao;
    private final AccountDao accountDao;
    private final java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();

    @Inject
    public FinanceRepository(FinanceDao financeDao, CategoryDao categoryDao, AccountDao accountDao) {
        this.financeDao = financeDao;
        this.categoryDao = categoryDao;
        this.accountDao = accountDao;
    }

    public void execute(Runnable runnable) {
        executor.execute(runnable);
    }

    // Transactions
    public LiveData<List<Transaction>> getAllTransactions() {
        return financeDao.getAllTransactions();
    }

    public LiveData<Double> getTotalIncome(long start, long end) {
        return financeDao.getTotalIncome(start, end);
    }

    public LiveData<Double> getTotalExpense(long start, long end) {
        return financeDao.getTotalExpense(start, end);
    }

    public void insertTransaction(Transaction transaction) {
        financeDao.insertTransaction(transaction);
    }

    // Categories
    public LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    public void insertCategory(Category category) {
        categoryDao.insertCategory(category);
    }

    public void deleteCategory(Category category) {
        categoryDao.deleteCategory(category);
    }

    // Accounts
    public LiveData<List<Account>> getAllAccounts() {
        return accountDao.getAllAccounts();
    }

    public void insertAccount(Account account) {
        accountDao.insertAccount(account);
    }

    public void updateAccount(Account account) {
        accountDao.updateAccount(account);
    }
}
