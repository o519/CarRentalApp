package com.example.financetracker;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import java.util.List;

@Dao
public interface TransactionsTableDAO {

    @Insert
    long insert(TransactionsTable transaction);

    @Update
    void update(TransactionsTable transaction);

    @Delete
    void delete(TransactionsTable transaction);

    @Query("SELECT * FROM transactions ORDER BY date DESC")
    List<TransactionsTable> getAllTransactions();

    @Query("SELECT * FROM transactions WHERE id = :id LIMIT 1")
    TransactionsTable getTransactionById(int id);

    @Query("SELECT * FROM transactions WHERE type = :type ORDER BY date DESC")
    List<TransactionsTable> getTransactionsByType(String type);

    @Query("SELECT * FROM transactions WHERE categoryId = :categoryId ORDER BY date DESC")
    List<TransactionsTable> getTransactionsByCategory(int categoryId);

    @Query("SELECT * FROM transactions WHERE date BETWEEN :fromDate AND :toDate ORDER BY date DESC")
    List<TransactionsTable> getTransactionsByDateRange(String fromDate, String toDate);
}