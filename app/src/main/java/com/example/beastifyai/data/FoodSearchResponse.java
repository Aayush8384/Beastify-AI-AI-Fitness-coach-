package com.example.beastifyai.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class FoodSearchResponse {
    @SerializedName("foods")
    private Foods foods;

    public Foods getFoods() {
        return foods;
    }

    public static class Foods {
        @SerializedName("food")
        private List<Food> food;

        public List<Food> getFood() {
            return food;
        }
    }

    public static class Food {
        @SerializedName("food_id")
        private String foodId;
        
        @SerializedName("food_name")
        private String foodName;
        
        @SerializedName("food_type")
        private String foodType;
        
        @SerializedName("food_url")
        private String foodUrl;
        
        @SerializedName("brand_name")
        private String brandName;
        
        @SerializedName("servings")
        private Servings servings;

        public String getFoodId() {
            return foodId;
        }

        public String getFoodName() {
            return foodName;
        }

        public String getFoodType() {
            return foodType;
        }

        public String getFoodUrl() {
            return foodUrl;
        }

        public String getBrandName() {
            return brandName;
        }

        public Servings getServing() {
            return servings;
        }
    }

    public static class Servings {
        @SerializedName("serving")
        private List<Serving> serving;

        public List<Serving> getServing() {
            return serving;
        }
    }

    public static class Serving {
        @SerializedName("serving_id")
        private String servingId;
        
        @SerializedName("serving_description")
        private String servingDescription;
        
        @SerializedName("serving_url")
        private String servingUrl;
        
        @SerializedName("metric_serving_amount")
        private double metricServingAmount;
        
        @SerializedName("metric_serving_unit")
        private String metricServingUnit;
        
        @SerializedName("number_of_units")
        private double numberOfUnits;
        
        @SerializedName("measurement_description")
        private String measurementDescription;
        
        @SerializedName("calories")
        private String calories;
        
        @SerializedName("carbohydrate")
        private String carbohydrate;
        
        @SerializedName("protein")
        private String protein;
        
        @SerializedName("fat")
        private String fat;
        
        @SerializedName("saturated_fat")
        private String saturatedFat;
        
        @SerializedName("polyunsaturated_fat")
        private String polyunsaturatedFat;
        
        @SerializedName("monounsaturated_fat")
        private String monounsaturatedFat;
        
        @SerializedName("trans_fat")
        private String transFat;
        
        @SerializedName("cholesterol")
        private String cholesterol;
        
        @SerializedName("sodium")
        private String sodium;
        
        @SerializedName("potassium")
        private String potassium;
        
        @SerializedName("fiber")
        private String fiber;
        
        @SerializedName("sugar")
        private String sugar;
        
        @SerializedName("vitamin_a")
        private String vitaminA;
        
        @SerializedName("vitamin_c")
        private String vitaminC;
        
        @SerializedName("calcium")
        private String calcium;
        
        @SerializedName("iron")
        private String iron;

        public String getServingId() {
            return servingId;
        }

        public String getServingDescription() {
            return servingDescription;
        }

        public String getServingUrl() {
            return servingUrl;
        }

        public double getMetricServingAmount() {
            return metricServingAmount;
        }

        public String getMetricServingUnit() {
            return metricServingUnit;
        }

        public double getNumberOfUnits() {
            return numberOfUnits;
        }

        public String getMeasurementDescription() {
            return measurementDescription;
        }

        public String getCalories() {
            return calories;
        }

        public String getCarbohydrate() {
            return carbohydrate;
        }

        public String getProtein() {
            return protein;
        }

        public String getFat() {
            return fat;
        }

        public String getSaturatedFat() {
            return saturatedFat;
        }

        public String getPolyunsaturatedFat() {
            return polyunsaturatedFat;
        }

        public String getMonounsaturatedFat() {
            return monounsaturatedFat;
        }

        public String getTransFat() {
            return transFat;
        }

        public String getCholesterol() {
            return cholesterol;
        }

        public String getSodium() {
            return sodium;
        }

        public String getPotassium() {
            return potassium;
        }

        public String getFiber() {
            return fiber;
        }

        public String getSugar() {
            return sugar;
        }

        public String getVitaminA() {
            return vitaminA;
        }

        public String getVitaminC() {
            return vitaminC;
        }

        public String getCalcium() {
            return calcium;
        }

        public String getIron() {
            return iron;
        }
    }
} 