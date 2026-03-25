package com.example.beastifyai.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class NutritionApiClient {
    private static final String TAG = "NutritionApiClient";
    private static final String BASE_URL = "https://platform.fatsecret.com/rest/server.api/";
    private static final String CONSUMER_KEY = "f1364ba598a342c09460cf8a263b283cb";
    private static final String CONSUMER_SECRET = "a9ae809bdf864b42881705c9e3416be5";
    private static final String OAUTH_VERSION = "1.0";
    private static final String OAUTH_SIGNATURE_METHOD = "HMAC-SHA1";
    
    private static NutritionApiClient instance;
    private final NutritionApiService apiService;
    private final String clientId;
    private final String clientSecret;

    public interface FoodSearchCallback {
        void onSuccess(List<Food> foods);
        void onError(String error);
    }

    public NutritionApiClient(Context context) {
        // Get API credentials from local.properties
        SharedPreferences prefs = context.getSharedPreferences("FatSecretPrefs", Context.MODE_PRIVATE);
        clientId = prefs.getString("fatsecret.client.id", "f1364ba598a342c09460cf8a263b283cb");
        clientSecret = prefs.getString("fatsecret.client.secret", "a9ae809bdf864b42881705c9e3416be5");

        // Set up logging
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        // Create OkHttpClient with logging
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();

        // Create Gson instance with custom date format
        Gson gson = new GsonBuilder()
                .setDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'")
                .create();

        // Create Retrofit instance
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();

        apiService = retrofit.create(NutritionApiService.class);
    }

    public static synchronized NutritionApiClient getInstance(Context context) {
        if (instance == null) {
            instance = new NutritionApiClient(context);
        }
        return instance;
    }

    public NutritionApiService getService() {
        return apiService;
    }

    public String getClientId() {
        return clientId;
    }

    public String generateSignature(String method, String url, String timestamp, String nonce) {
        try {
            List<String> parameters = new ArrayList<>();
            parameters.add("oauth_consumer_key=" + CONSUMER_KEY);
            parameters.add("oauth_nonce=" + nonce);
            parameters.add("oauth_signature_method=" + OAUTH_SIGNATURE_METHOD);
            parameters.add("oauth_timestamp=" + timestamp);
            parameters.add("oauth_version=" + OAUTH_VERSION);
            parameters.add("method=" + method);
            parameters.add("format=json");
            
            Collections.sort(parameters);
            
            StringBuilder parameterString = new StringBuilder();
            for (int i = 0; i < parameters.size(); i++) {
                if (i > 0) {
                    parameterString.append("&");
                }
                parameterString.append(parameters.get(i));
            }
            
            String signatureBaseString = method.toUpperCase() + "&" +
                URLEncoder.encode(url, "UTF-8") + "&" +
                URLEncoder.encode(parameterString.toString(), "UTF-8");
            
            String signingKey = CONSUMER_SECRET + "&";
            
            SecretKeySpec keySpec = new SecretKeySpec(signingKey.getBytes(), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(keySpec);
            
            byte[] result = mac.doFinal(signatureBaseString.getBytes());
            return Base64.encodeToString(result, Base64.NO_WRAP);
            
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException | InvalidKeyException e) {
            Log.e(TAG, "Error generating OAuth signature", e);
            return null;
        }
    }

    public String generateNonce() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public String getCurrentTimestamp() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public void searchFood(String query, FoodSearchCallback callback) {
        // For now, we'll just use the demo data
        List<FoodData.DemoFood> demoFoods = FoodData.searchDemoFoods(query);
        if (demoFoods.isEmpty()) {
            callback.onError("No food found");
        } else {
            // Convert DemoFood to Food
            List<Food> foods = new java.util.ArrayList<>();
            for (FoodData.DemoFood demoFood : demoFoods) {
                foods.add(new Food(
                    demoFood.getName(),
                        (int) demoFood.getCalories(),
                    demoFood.getProtein(),
                    demoFood.getCarbs(),
                    demoFood.getFat(),
                    demoFood.getFiber(),
                    demoFood.getSugar(),
                    "Lunch" // Default meal type
                ));
            }
            callback.onSuccess(foods);
        }
    }
} 