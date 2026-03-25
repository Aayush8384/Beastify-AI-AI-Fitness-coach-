package com.example.beastifyai.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface FoodDao {
    @Query("SELECT * FROM foods WHERE mealType = :mealType")
    List<Food> getFoodsByMealType(String mealType);

    @Query("SELECT * FROM foods")
    List<Food> getAllFoods();

    @Insert
    void insert(Food food);

    @Update
    void update(Food food);

    @Delete
    void delete(Food food);
} 