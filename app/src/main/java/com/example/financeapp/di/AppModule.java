package com.example.financeapp.di;

import android.content.Context;

import androidx.room.Room;

import com.example.financeapp.data.AccountDao;
import com.example.financeapp.data.AppDatabase;
import com.example.financeapp.data.CategoryDao;
import com.example.financeapp.data.FinanceDao;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {

    @Provides
    @Singleton
    public static AppDatabase provideDatabase(@ApplicationContext Context context) {
        return Room.databaseBuilder(context, AppDatabase.class, "finance_db")
                .fallbackToDestructiveMigration()
                .build();
    }

    @Provides
    public static FinanceDao provideFinanceDao(AppDatabase database) {
        return database.financeDao();
    }

    @Provides
    public static CategoryDao provideCategoryDao(AppDatabase database) {
        return database.categoryDao();
    }

    @Provides
    public static AccountDao provideAccountDao(AppDatabase database) {
        return database.accountDao();
    }
}
