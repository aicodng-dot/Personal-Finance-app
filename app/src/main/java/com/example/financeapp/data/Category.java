package com.example.financeapp.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categories")
public class Category {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String iconName;
    public String colorHex;
    public boolean isIncome;

    public Category(String name, String iconName, String colorHex, boolean isIncome) {
        this.name = name;
        this.iconName = iconName;
        this.colorHex = colorHex;
        this.isIncome = isIncome;
    }
}
