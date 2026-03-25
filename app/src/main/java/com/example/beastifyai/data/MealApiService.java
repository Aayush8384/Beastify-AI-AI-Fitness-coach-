package com.example.beastifyai.data;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface MealApiService {
    @GET("meals")
    Call<List<Meal>> getAllMeals();

    @GET("meals/{id}")
    Call<Meal> getMealById(@Path("id") int id);

    @POST("meals")
    Call<Meal> createMeal(@Body Meal meal);

    @PUT("meals/{id}")
    Call<Meal> updateMeal(@Path("id") int id, @Body Meal meal);

    @DELETE("meals/{id}")
    Call<Void> deleteMeal(@Path("id") int id);
} 