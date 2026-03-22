package com.example.financetracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import com.financeapp.adapters.TransactionAdapter;
import com.financeapp.database.AppDatabase;
import com.financeapp.entities.Transaction;
import com.financeapp.R;

import java.util.ArrayList;
import java.util.List;

public class TransactionListActivity extends AppCompatActivity {

    private RecyclerView rvTransactions;
    private EditText etSearch;
    private TransactionAdapter adapter;
    private List<TransactionsTable> allTransactions;

    private AddDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_list);

        rvTransactions = findViewById(R.id.rvTransactions);
        etSearch = findViewById(R.id.etSearch);

        db = AddDatabase.getInstance(this);
        allTransactions = db.transactionDao().getAllTransactions();

        adapter = new TransactionAdapter(allTransactions, this);
        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        rvTransactions.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            @Override
            public void onTextChanged(CharSequence s,int start,int before,int count){
                filter(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s){}
        });
    }

    private void filter(String text){
        List<TransactionsTable> filtered = new ArrayList<>();
        for(TransactionsTable t : allTransactions){
            if(t.note != null && t.note.toLowerCase().contains(text.toLowerCase())){
                filtered.add(t);
            }
        }
        adapter.updateList(filtered);
    }
}