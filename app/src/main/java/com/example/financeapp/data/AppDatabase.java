package com.example.financeapp.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Transaction.class, Category.class, Account.class}, version = 3, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract FinanceDao financeDao();
    public abstract CategoryDao categoryDao();
    public abstract AccountDao accountDao();
}
