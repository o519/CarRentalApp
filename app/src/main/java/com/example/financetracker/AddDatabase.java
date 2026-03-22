package com.example.financetracker;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

import com.example.financetracker.BudgetsTable;
import com.example.financetracker.BudgetsTableDAO;
import com.example.financetracker.CategoriesTable;
import com.example.financetracker.CategoriesTableDAO;
import com.example.financetracker.SettingsTable;
import com.example.financetracker.TransactionsTable;
import com.example.financetracker.TransactionsTableDAO;

@Database(entities = {TransactionsTable.class, CategoriesTable.class, BudgetsTable.class, SettingsTable.class}, version = 1, exportSchema = false)
public abstract class AddDatabase extends RoomDatabase {

    private static AddDatabase INSTANCE;

    public abstract TransactionsTableDAO transactionDao();
    public abstract CategoriesTableDAO categoryDao();
    public abstract BudgetsTableDAO budgetDao();

    public static synchronized AddDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AddDatabase.class, "finance_db")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries() // فقط للتجربة، لاحقًا استبدلها بـ AsyncTask أو Executors
                    .build();
        }
        return INSTANCE;
    }
}