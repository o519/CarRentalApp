package com.example.financetracker;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.ForeignKey;
import androidx.annotation.NonNull;

@Entity(tableName = "transactions",
        foreignKeys = @ForeignKey(entity = CategoriesTable.class,
                parentColumns = "id",
                childColumns = "categoryId",
                onDelete = ForeignKey.SET_NULL))
public class TransactionsTable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "amount")
    public double amount;

    @ColumnInfo(name = "type") // "income" أو "expense"
    @NonNull
    public String type;

    @ColumnInfo(name = "categoryId")
    public Integer categoryId; // يمكن أن يكون null إذا الحذف

    @ColumnInfo(name = "date")
    @NonNull
    public String date; // يمكن استخدام String أو long حسب اختيارك

    @ColumnInfo(name = "note")
    public String note;
}