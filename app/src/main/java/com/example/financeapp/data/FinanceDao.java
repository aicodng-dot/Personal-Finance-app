package com.example.financeapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FinanceDao {
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    LiveData<List<Transaction>> getAllTransactions();

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'INCOME' AND date >= :start AND date <= :end")
    LiveData<Double> getTotalIncome(long start, long end);

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'EXPENSE' AND date >= :start AND date <= :end")
    LiveData<Double> getTotalExpense(long start, long end);

    @Insert
    void insertTransaction(Transaction transaction);

    @Insert
    void insertAll(List<Transaction> transactions);
}
