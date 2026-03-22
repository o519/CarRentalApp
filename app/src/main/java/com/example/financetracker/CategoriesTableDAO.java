package com.example.financetracker;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;

//import com.financetracker.entities.Category;
import java.util.List;

@Dao
public interface CategoriesTableDAO {

    @Insert
    long insert(CategoriesTable category);

    @Update
    void update(CategoriesTable category);

    @Delete
    void delete(CategoriesTable category);

    @Query("SELECT * FROM categories ORDER BY name ASC")
    List<CategoriesTable> getAllCategories();
}