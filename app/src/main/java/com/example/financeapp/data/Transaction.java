package com.example.financeapp.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "transactions")
public class Transaction {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public double amount;
    public String type; // INCOME or EXPENSE
    public long date;
    public String dayName; // e.g. "Friday"
    public String dateString; // e.g. "Dec. 2025"
    public int accountId;

    public Transaction(String title, double amount, String type, long date, String dayName, String dateString, int accountId) {
        this.title = title;
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.dayName = dayName;
        this.dateString = dateString;
        this.accountId = accountId;
    }
}
