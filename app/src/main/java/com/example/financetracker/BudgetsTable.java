package com.example.financetracker;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "budgets")
public class BudgetsTable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "month")
    public int month; // 1-12

    @ColumnInfo(name = "year")
    public int year;

    @ColumnInfo(name = "categoryId")
    public Integer categoryId; // null إذا ميزانية عامة

    @ColumnInfo(name = "limitAmount")
    public double limitAmount;
}