package com.example.beastifyai.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.beastifyai.data.model.Meal;
import java.util.Date;
import java.util.List;

@Dao
public interface MealDao {
    @Insert
    void insert(Meal meal);

    @Update
    void update(Meal meal);

    @Delete
    void delete(Meal meal);

    @Query("SELECT * FROM meals WHERE date = :date")
    LiveData<List<Meal>> getMealsForDate(Date date);

    @Query("SELECT * FROM meals")
    LiveData<List<Meal>> getAllMeals();

    @Query("SELECT SUM(calories) FROM meals WHERE date = :date")
    LiveData<Integer> getTotalCaloriesForDate(Date date);

    @Query("SELECT SUM(protein) FROM meals WHERE date = :date")
    LiveData<Double> getTotalProteinForDate(Date date);

    @Query("SELECT SUM(carbs) FROM meals WHERE date = :date")
    LiveData<Double> getTotalCarbsForDate(Date date);

    @Query("SELECT SUM(fat) FROM meals WHERE date = :date")
    LiveData<Double> getTotalFatForDate(Date date);

    @Query("SELECT SUM(fiber) FROM meals WHERE date = :date")
    LiveData<Double> getTotalFiberForDate(Date date);

    @Query("SELECT SUM(sugar) FROM meals WHERE date = :date")
    LiveData<Double> getTotalSugarForDate(Date date);

    @Query("SELECT * FROM meals WHERE id = :id")
    LiveData<Meal> getMealById(int id);
} 