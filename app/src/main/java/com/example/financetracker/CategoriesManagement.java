package com.example.financetracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.financetracker.adapters.CategoryAdapter;
import com.financetracker.database.AppDatabase;
import com.financetracker.entities.Category;
import com.financetracker.R;

import java.util.List;

public class CategoriesActivity extends AppCompatActivity {

    private EditText etCategoryName;
    private Button btnAddCategory;
    private RecyclerView rvCategories;
    private AddDatabase db;
    private CategoryAdapter adapter;
    private List<CategoriesTable> categories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        etCategoryName = findViewById(R.id.etCategoryName);
        btnAddCategory = findViewById(R.id.btnAddCategory);
        rvCategories = findViewById(R.id.rvCategories);
        db = AddDatabase.getInstance(this);

        loadCategories();

        btnAddCategory.setOnClickListener(v -> {
            String name = etCategoryName.getText().toString();
            if(!name.isEmpty()){
                CategoriesTable c = new CategoriesTable();
                c.name = name;
                db.categoryDao().insert(c);
                etCategoryName.setText("");
                loadCategories();
            }
        });
    }

    private void loadCategories(){
        categories = db.categoryDao().getAllCategories();
        adapter = new CategoryAdapter(categories, this);
        rvCategories.setLayoutManager(new LinearLayoutManager(this));
        rvCategories.setAdapter(adapter);
    }
}