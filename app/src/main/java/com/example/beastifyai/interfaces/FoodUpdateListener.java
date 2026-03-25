package com.example.beastifyai.interfaces;

import com.example.beastifyai.data.DemoFood;
import com.example.beastifyai.data.MealType;

public interface FoodUpdateListener {
    void onFoodAdded(DemoFood food, MealType mealType);
} 