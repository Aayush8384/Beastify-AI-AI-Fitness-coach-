package com.example.beastifyai.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.beastifyai.data.FoodSearchResponse;
import com.example.beastifyai.data.NutritionApiClient;
import com.example.beastifyai.data.NutritionApiService;
import com.example.beastifyai.databinding.FragmentAddMealBinding;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddMealFragment extends Fragment {

    private FragmentAddMealBinding binding;
    private NutritionApiService nutritionApiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAddMealBinding.inflate(inflater, container, false);
        
        // Initialize nutrition API service
        nutritionApiService = NutritionApiClient.getInstance(requireContext()).getService();

        // Set up search button click listener
        setupSearchButton();

        return binding.getRoot();
    }

    private void setupSearchButton() {
        binding.searchButton.setOnClickListener(v -> {
            String query = binding.searchEditText.getText().toString().trim();
            if (!query.isEmpty()) {
                searchFood(query);
            } else {
                Toast.makeText(requireContext(), "Please enter a food item", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void searchFood(String query) {
        try {
            binding.progressBar.setVisibility(View.VISIBLE);
            
            String timestamp = String.valueOf(System.currentTimeMillis() / 1000);
            String nonce = String.valueOf(System.nanoTime());

            String signature = NutritionApiClient.getInstance(requireContext()).generateSignature(
                "foods.search",
                query,
                timestamp,
                nonce
            );

            nutritionApiService.searchFood(
                "foods.search",
                query,
                "json",
                NutritionApiClient.getInstance(requireContext()).getClientId(),
                "HMAC-SHA1",
                timestamp,
                nonce,
                "1.0",
                signature
            ).enqueue(new Callback<FoodSearchResponse>() {
                @Override
                public void onResponse(@NonNull Call<FoodSearchResponse> call, @NonNull Response<FoodSearchResponse> response) {
                    binding.progressBar.setVisibility(View.GONE);
                    if (response.isSuccessful() && response.body() != null) {
                        handleFoodSearchResponse(response.body());
                    } else {
                        Toast.makeText(requireContext(), 
                            "Error searching food: " + response.code(), 
                            Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(@NonNull Call<FoodSearchResponse> call, @NonNull Throwable t) {
                    binding.progressBar.setVisibility(View.GONE);
                    Toast.makeText(requireContext(), 
                        "Network error: " + t.getMessage(), 
                        Toast.LENGTH_SHORT).show();
                }
            });
        } catch (Exception e) {
            binding.progressBar.setVisibility(View.GONE);
            Toast.makeText(requireContext(), "Error searching food: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void handleFoodSearchResponse(FoodSearchResponse response) {
        if (response.getFoods() != null && response.getFoods().getFood() != null) {
            // Get the first food item's nutrition data
            FoodSearchResponse.Food food = response.getFoods().getFood().get(0);
            if (food.getServing() != null) {
                FoodSearchResponse.Servings serving = food.getServing();
                // Handle the food data as needed
                Toast.makeText(requireContext(), 
                    food.getFoodName() + " found!", 
                    Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
} 