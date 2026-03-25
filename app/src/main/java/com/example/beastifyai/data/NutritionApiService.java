package com.example.beastifyai.data;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

import java.util.Map;

public interface NutritionApiService {
    @GET("foods.search")
    Call<FoodSearchResponse> searchFood(
        @Query("method") String method,
        @Query("search_expression") String searchExpression,
        @Query("format") String format,
        @Query("oauth_consumer_key") String consumerKey,
        @Query("oauth_signature_method") String signatureMethod,
        @Query("oauth_timestamp") String timestamp,
        @Query("oauth_nonce") String nonce,
        @Query("oauth_version") String version,
        @Query("oauth_signature") String signature
    );

    @GET("food.get")
    Call<FoodDetailsResponse> getFoodDetails(
        @Query("food_id") String foodId,
        @QueryMap Map<String, String> queryParams
    );
} 