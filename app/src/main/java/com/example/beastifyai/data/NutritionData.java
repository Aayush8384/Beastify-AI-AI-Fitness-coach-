package com.example.beastifyai.data;

import com.google.gson.annotations.SerializedName;

public class NutritionData {
    @SerializedName("name")
    private String name;
    
    @SerializedName("calories")
    private double calories;
    
    @SerializedName("serving_size_g")
    private double servingSize;
    
    @SerializedName("protein_g")
    private double protein;
    
    @SerializedName("carbohydrates_total_g")
    private double carbs;
    
    @SerializedName("fat_total_g")
    private double fat;
    
    @SerializedName("fiber_g")
    private double fiber;
    
    @SerializedName("sugar_g")
    private double sugar;

    public String getName() {
        return name;
    }

    public double getCalories() {
        return calories;
    }

    public double getServingSize() {
        return servingSize;
    }

    public double getProtein() {
        return protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public double getFat() {
        return fat;
    }

    public double getFiber() {
        return fiber;
    }

    public double getSugar() {
        return sugar;
    }
} 