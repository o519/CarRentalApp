package com.example.financetracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.financeapp.database.AppDatabase;
import com.financeapp.entities.Transaction;
import com.financeapp.entities.Category;
import com.financeapp.entities.Budget;
import com.financetracker.R;

public class SettingsActivity extends AppCompatActivity {

    private EditText etCurrency;
    private Spinner spinnerTheme;
    private Button btnResetData;
    private AddDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        etCurrency = findViewById(R.id.etCurrency);
        spinnerTheme = findViewById(R.id.spinnerTheme);
        btnResetData = findViewById(R.id.btnResetData);
        db = AddDatabase.getInstance(this);

        btnResetData.setOnClickListener(v -> {
            db.transactionDao().getAllTransactions().forEach(db.transactionDao()::delete);
            db.categoryDao().getAllCategories().forEach(db.categoryDao()::delete);
            db.budgetDao().getBudgetsByMonthYear(1,1).forEach(db.budgetDao()::delete);
            Toast.makeText(this,"All data reset",Toast.LENGTH_SHORT).show();
        });
    }
}