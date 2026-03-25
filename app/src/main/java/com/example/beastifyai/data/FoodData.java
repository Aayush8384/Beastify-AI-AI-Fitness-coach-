package com.example.beastifyai.data;

import java.util.ArrayList;
import java.util.List;

public class FoodData {
    public static class DemoFood {
        private String name;
        private double calories;
        private double protein;
        private double carbs;
        private double fat;
        private double fiber;
        private double sugar;

        public DemoFood(String name, double calories, double protein, double carbs, double fat, double fiber, double sugar) {
            this.name = name;
            this.calories = calories;
            this.protein = protein;
            this.carbs = carbs;
            this.fat = fat;
            this.fiber = fiber;
            this.sugar = sugar;
        }

        public String getName() { return name; }
        public double getCalories() { return calories; }
        public double getProtein() { return protein; }
        public double getCarbs() { return carbs; }
        public double getFat() { return fat; }
        public double getFiber() {
            return fiber;
        }

        public double getSugar() {
            return sugar;
        }
    }

    public static List<DemoFood> getDemoFoods() {
        List<DemoFood> demoFoods = new ArrayList<>();
        
        // Fruits
        demoFoods.add(new DemoFood("Apple", 52, 0.3, 14, 0.2, 2.4, 10.4));
        demoFoods.add(new DemoFood("Banana", 89, 1.1, 23, 0.3, 2.6, 12.2));
        demoFoods.add(new DemoFood("Orange", 47, 0.9, 12, 0.1, 2.4, 9));
        demoFoods.add(new DemoFood("Strawberry", 32, 0.7, 7.7, 0.3, 2.0, 4.9));
        demoFoods.add(new DemoFood("Grapes", 69, 0.7, 18, 0.2, 0.9, 15.5));

// Vegetables
        demoFoods.add(new DemoFood("Carrot", 41, 0.9, 10, 0.2, 2.8, 4.7));
        demoFoods.add(new DemoFood("Broccoli", 34, 2.8, 6.6, 0.4, 2.6, 1.7));
        demoFoods.add(new DemoFood("Spinach", 23, 2.9, 3.6, 0.4, 2.2, 0.4));

// Proteins
        demoFoods.add(new DemoFood("Chicken Breast", 165, 31, 0, 3.6, 0, 0));
        demoFoods.add(new DemoFood("Salmon", 208, 22, 0, 13, 0, 0));
        demoFoods.add(new DemoFood("Egg", 68, 6, 0.6, 4.8, 0, 0.6));

// Grains
        demoFoods.add(new DemoFood("Brown Rice", 112, 2.6, 23, 0.9, 1.8, 0.4));
        demoFoods.add(new DemoFood("Oatmeal", 68, 2.5, 12, 1.5, 1.7, 0.5));

// Dairy
        demoFoods.add(new DemoFood("Greek Yogurt", 100, 10, 3.6, 5, 0, 3.2));
        demoFoods.add(new DemoFood("Milk", 103, 8, 12, 2.4, 0, 12));


        return demoFoods;
    }

    public static List<DemoFood> searchDemoFoods(String query) {
        List<DemoFood> results = new ArrayList<>();
        String lowercaseQuery = query.toLowerCase();
        
        for (DemoFood food : getDemoFoods()) {
            if (food.getName().toLowerCase().contains(lowercaseQuery)) {
                results.add(food);
            }
        }
        
        return results;
    }
} 