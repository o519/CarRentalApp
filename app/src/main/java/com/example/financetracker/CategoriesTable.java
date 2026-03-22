package com.example.financetracker;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "categories")
public class CategoriesTable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "name")
    public String name;

    @ColumnInfo(name = "icon")
    public String icon; // اسم ملف أيقونة أو resource

    @ColumnInfo(name = "color")
    public String color; // لون فئة مثل "#FF0000"
}