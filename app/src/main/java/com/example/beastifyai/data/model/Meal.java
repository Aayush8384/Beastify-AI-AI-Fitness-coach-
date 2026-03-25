package com.example.beastifyai.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.beastifyai.data.db.DateConverter;
import com.example.beastifyai.data.db.MealTypeConverter;

import java.util.Date;

@Entity(tableName = "meals")
public class Meal {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private int calories;
    private double protein;
    private double carbs;
    private double fat;
    private double fiber;
    private double sugar;
    private String notes;
    
    @TypeConverters(DateConverter.class)
    private Date date;

    @TypeConverters(MealTypeConverter.class)
    private MealType type;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }

    public double getProtein() { return protein; }
    public void setProtein(double protein) { this.protein = protein; }

    public double getCarbs() { return carbs; }
    public void setCarbs(double carbs) { this.carbs = carbs; }

    public double getFat() { return fat; }
    public void setFat(double fat) { this.fat = fat; }

    public double getFiber() { return fiber; }
    public void setFiber(double fiber) { this.fiber = fiber; }

    public double getSugar() { return sugar; }
    public void setSugar(double sugar) { this.sugar = sugar; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public MealType getType() { return type; }
    public void setType(MealType type) { this.type = type; }
} 