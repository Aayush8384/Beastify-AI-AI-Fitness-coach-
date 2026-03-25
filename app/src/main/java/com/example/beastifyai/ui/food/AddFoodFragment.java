package com.example.beastifyai.ui.food;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beastifyai.R;
import com.example.beastifyai.data.AppDatabase;
import com.example.beastifyai.data.Food;
import com.example.beastifyai.data.FoodAdapter;
import com.example.beastifyai.data.FoodDao;
import com.example.beastifyai.data.FoodData;
import com.example.beastifyai.data.NutritionApiClient;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class AddFoodFragment extends Fragment implements FoodAdapter.OnFoodClickListener {

    private RecyclerView foodRecyclerView;
    private FoodAdapter foodAdapter;
    private FoodDao foodDao;
    private NutritionApiClient nutritionApiClient;
    private MaterialButton searchButton;
    private TextInputEditText searchEditText;
    private String mealType;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mealType = getArguments().getString("mealType", "Lunch");
        } else {
            mealType = "Lunch";
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_food, container, false);

        initializeViews(view);
        setupRecyclerView();
        setupNutritionClient();
        setupClickListeners();

        return view;
    }

    private void initializeViews(View view) {
        foodRecyclerView = view.findViewById(R.id.foodRecyclerView);
        searchButton = view.findViewById(R.id.searchButton);
        searchEditText = view.findViewById(R.id.searchEditText);
    }

    private void setupRecyclerView() {
        LinearLayoutManager layoutManager = new LinearLayoutManager(requireContext());
        foodRecyclerView.setLayoutManager(layoutManager);
        foodAdapter = new FoodAdapter(new ArrayList<>(), this);
        foodRecyclerView.setAdapter(foodAdapter);
        foodRecyclerView.setHasFixedSize(true);
    }

    private void setupNutritionClient() {
        Context context = requireContext();
        foodDao = AppDatabase.getDatabase(context).foodDao();
        nutritionApiClient = new NutritionApiClient(context);
    }

    private void setupClickListeners() {
        searchButton.setOnClickListener(v -> {
            String query = searchEditText.getText().toString();
            if (!query.isEmpty()) {
                searchFood(query);
            }
        });
    }

    @Override
    public void onFoodClick(Food food) {
        saveFoodToDatabase(food);
    }

    private void searchFood(String query) {
        List<FoodData.DemoFood> demoFoods = FoodData.searchDemoFoods(query);
        if (!demoFoods.isEmpty()) {
            FoodData.DemoFood demoFood = demoFoods.get(0);
            Food newFood = new Food(
                demoFood.getName(),
                (int) demoFood.getCalories(),
                demoFood.getProtein(),
                demoFood.getCarbs(),
                demoFood.getFat(),
                demoFood.getFiber(),
                demoFood.getSugar(),
                mealType
            );
            saveFoodToDatabase(newFood);
        } else {
            nutritionApiClient.searchFood(query, new NutritionApiClient.FoodSearchCallback() {
                @Override
                public void onSuccess(List<Food> foods) {
                    if (getActivity() == null) return;
                    getActivity().runOnUiThread(() -> {
                        if (!foods.isEmpty()) {
                            saveFoodToDatabase(foods.get(0));
                        }
                    });
                }
                @Override
                public void onError(String error) {
                    // No error handling for speed
                }
            });
        }
    }

    private void saveFoodToDatabase(Food food) {
        new Thread(() -> {
            foodDao.insert(food);
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(requireContext(), "Food added", Toast.LENGTH_SHORT).show();
                    searchEditText.setText("");
                });
            }
        }).start();
    }
} 