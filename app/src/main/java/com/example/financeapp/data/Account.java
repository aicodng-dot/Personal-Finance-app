package com.example.financeapp.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "accounts")
public class Account {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String type; // "WALLET", "BANK"
    public double balance;
    public int iconResId;

    public Account(String name, String type, double balance, int iconResId) {
        this.name = name;
        this.type = type;
        this.balance = balance;
        this.iconResId = iconResId;
    }
}
