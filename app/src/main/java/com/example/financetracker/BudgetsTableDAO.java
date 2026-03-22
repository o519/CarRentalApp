package com.example.financetracker;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
//import com.financeapp.entities.Budget;
import java.util.List;

@Dao
public interface BudgetsTableDAO {

    @Insert
    long insert(BudgetsTable budget);

    @Update
    void update(BudgetsTable budget);

    @Delete
    void delete(BudgetsTable budget);

    @Query("SELECT * FROM budgets WHERE month = :month AND year = :year")
    List<BudgetsTable> getBudgetsByMonthYear(int month, int year);
}