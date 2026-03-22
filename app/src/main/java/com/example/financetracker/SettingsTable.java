package com.example.financetracker;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

import org.jspecify.annotations.NonNull;

@Entity(tableName = "settings")
public class SettingsTable {

    @PrimaryKey
    @NonNull
    public String key;

    @ColumnInfo(name = "value")
    public String value;
}