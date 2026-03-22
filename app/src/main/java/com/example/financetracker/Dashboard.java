package com.example.financetracker;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.Button;
import android.widget.TextView;

import com.financeapp.adapters.TransactionAdapter;
import com.financeapp.database.AppDatabase;
import com.financeapp.entities.Transaction;
import com.financeapp.R;

import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvBalance, tvIncome, tvExpense;
    private RecyclerView rvRecentTransactions;
    private Button btnAddTransaction;

    private AddDatabase db;
    private TransactionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvBalance = findViewById(R.id.tvBalance);
        tvIncome = findViewById(R.id.tvIncome);
        tvExpense = findViewById(R.id.tvExpense);
        rvRecentTransactions = findViewById(R.id.rvRecentTransactions);
        btnAddTransaction = findViewById(R.id.btnAddTransaction);

        db = AddDatabase.getInstance(this);

        loadDashboard();

        btnAddTransaction.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AddEditTransactionActivity.class);
            startActivity(intent);
        });
    }

    private void loadDashboard() {
        List<TransactionsTable> transactions = db.transactionDao().getAllTransactions();

        double income = 0, expense = 0;
        for (TransactionsTable t : transactions) {
            if (t.type.equals("income")) income += t.amount;
            else expense += t.amount;
        }

        double balance = income - expense;
        tvIncome.setText("$" + income);
        tvExpense.setText("$" + expense);
        tvBalance.setText("$" + balance);

        adapter = new TransactionAdapter(transactions, this);
        rvRecentTransactions.setLayoutManager(new LinearLayoutManager(this));
        rvRecentTransactions.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboard(); // لإعادة تحميل البيانات بعد إضافة/تعديل
    }
}