package com.example.beastifyai.data;

public class DemoFood {
    private String name;
    private int calories;
    private double protein;
    private double carbs;
    private double fat;
    private double fiber;
    private double sugar;

    public DemoFood(String name, int calories, double protein, double carbs, double fat, double fiber, double sugar) {
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.sugar = sugar;
        this.fiber = fiber;
    }

    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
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