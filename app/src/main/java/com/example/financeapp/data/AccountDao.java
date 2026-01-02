package com.example.financeapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AccountDao {
    @Query("SELECT * FROM accounts")
    LiveData<List<Account>> getAllAccounts();

    @Query("SELECT * FROM accounts WHERE id = :id")
    Account getAccountById(int id);

    @Insert
    void insertAccount(Account account);

    @Insert
    void insertAll(List<Account> accounts);

    @Update
    void updateAccount(Account account);
}
