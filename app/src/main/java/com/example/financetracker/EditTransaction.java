package com.example.financetracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.financetracker.database.AppDatabase;
import com.financetracker.entities.Transaction;
import com.financetracker.entities.Category;
import com.financetracker.R;

import java.util.List;

public class AddEditTransactionActivity extends AppCompatActivity {

    private EditText etAmount, etNote;
    private Spinner spinnerType, spinnerCategory;
    private Button btnSave;

    private AddDatabase db;
    private List<CategoriesTable> categories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_transaction);

        etAmount = findViewById(R.id.etAmount);
        etNote = findViewById(R.id.etNote);
        spinnerType = findViewById(R.id.spinnerType);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSave = findViewById(R.id.btnSave);

        db = AddDatabase.getInstance(this);
        categories = db.categoryDao().getAllCategories();

        // Adapter لفئة
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                categories.stream().map(c -> c.name).toArray(String[]::new));
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        btnSave.setOnClickListener(v -> saveTransaction());
    }

    private void saveTransaction() {
        String amountStr = etAmount.getText().toString();
        if(amountStr.isEmpty()){
            Toast.makeText(this,"Enter amount",Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        String type = spinnerType.getSelectedItem().toString().toLowerCase();
        int categoryPos = spinnerCategory.getSelectedItemPosition();
        int categoryId = categories.get(categoryPos).id;
        String note = etNote.getText().toString();

        TransactionsTable t = new TransactionsTable();
        t.amount = amount;
        t.type = type;
        t.categoryId = categoryId;
        t.note = note;
        t.date = java.time.LocalDate.now().toString(); // التاريخ اليوم

        db.transactionDao().insert(t);
        Toast.makeText(this,"Transaction saved",Toast.LENGTH_SHORT).show();
        finish();
    }
}