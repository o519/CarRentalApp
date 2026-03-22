package com.example.financetracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.financetracker.AddDatabase;
import com.example.financetracker.CategoriesTable;
import com.example. financetracker.adapters.BudgetAdapter;
import com.example. financetracker.database.AppDatabase;
import com.example. financetracker.entities.Budget;
import com.example. financetracker.entities.Category;
import com.financetracker.R;

import java.util.List;

public class BudgetsActivity extends AppCompatActivity {

    private Spinner spinnerCategoryBudget;
    private EditText etBudgetAmount;
    private Button btnSetBudget;
    private RecyclerView rvBudgets;

    private AddDatabase db;
    private List<CategoriesTable> categories;
    private List<Budget> budgets;
    private BudgetAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budgets);

        spinnerCategoryBudget = findViewById(R.id.spinnerCategoryBudget);
        etBudgetAmount = findViewById(R.id.etBudgetAmount);
        btnSetBudget = findViewById(R.id.btnSetBudget);
        rvBudgets = findViewById(R.id.rvBudgets);

        db = AddDatabase.getInstance(this);
        loadCategories();

        btnSetBudget.setOnClickListener(v -> {
            int categoryPos = spinnerCategoryBudget.getSelectedItemPosition();
            int categoryId = categories.get(categoryPos).id;
            double amount = Double.parseDouble(etBudgetAmount.getText().toString());

            Budget b = new Budget();
            b.categoryId = categoryId;
            b.limitAmount = amount;
            b.month = java.time.LocalDate.now().getMonthValue();
            b.year = java.time.LocalDate.now().getYear();

            db.budgetDao().insert(b);
            loadBudgets();
        });

        loadBudgets();
    }

    private void loadCategories(){
        categories = db.categoryDao().getAllCategories();
        String[] names = categories.stream().map(c -> c.name).toArray(String[]::new);
        spinnerCategoryBudget.setAdapter(new android.widget.ArrayAdapter<>(this, android.R.layout.simple_spinner_item, names));
    }

    private void loadBudgets(){
        budgets = db.budgetDao().getBudgetsByMonthYear(java.time.LocalDate.now().getMonthValue(), java.time.LocalDate.now().getYear());
        adapter = new BudgetAdapter(budgets, this);
        rvBudgets.setLayoutManager(new LinearLayoutManager(this));
        rvBudgets.setAdapter(adapter);
    }
}