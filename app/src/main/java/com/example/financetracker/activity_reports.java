package com.example.financetracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.utils.ColorTemplate;

import com.financeapp.database.AppDatabase;
import com.financeapp.entities.Transaction;
import com.financeapp.entities.Category;
import com.financeapp.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class ReportsActivity extends AppCompatActivity {

    private PieChart pieChart;
    private BarChart barChart;
    private AddDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        pieChart = findViewById(R.id.pieChart);
        barChart = findViewById(R.id.barChart);
        db = AddDatabase.getInstance(this);

        loadPieChart();
        loadBarChart();
    }

    private void loadPieChart() {
        List<TransactionsTable> transactions = db.transactionDao().getAllTransactions();
        double income = 0, expense = 0;
        for (TransactionsTable t : transactions) {
            if(t.type.equals("income")) income += t.amount;
            else expense += t.amount;
        }

        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry((float) income, "Income"));
        entries.add(new PieEntry((float) expense, "Expense"));

        PieDataSet dataSet = new PieDataSet(entries, "Income vs Expense");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);
        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.invalidate();
    }

    private void loadBarChart() {
        List<TransactionsTable> transactions = db.transactionDao().getAllTransactions();
        List<CategoriesTable> categories = db.categoryDao().getAllCategories();

        Map<String, Float> categoryTotals = new HashMap<>();
        for(CategoriesTable c : categories) categoryTotals.put(c.name, 0f);

        for(TransactionsTable t : transactions){
            if(t.type.equals("expense") && t.categoryId != null){
                CategoriesTable c = db.categoryDao().getAllCategories().stream()
                        .filter(cat -> cat.id == t.categoryId)
                        .findFirst().orElse(null);
                if(c != null){
                    categoryTotals.put(c.name, categoryTotals.get(c.name) + (float)t.amount);
                }
            }
        }

        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();
        int i = 0;
        for(Map.Entry<String, Float> entry : categoryTotals.entrySet()){
            entries.add(new BarEntry(i, entry.getValue()));
            labels.add(entry.getKey());
            i++;
        }

        BarDataSet dataSet = new BarDataSet(entries, "Expenses by Category");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        BarData data = new BarData(dataSet);
        barChart.setData(data);
        barChart.invalidate();
    }
}