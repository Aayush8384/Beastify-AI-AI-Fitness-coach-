package com.example.beastifyai.ui.diet;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.beastifyai.R;
import com.example.beastifyai.data.DemoFood;
import com.example.beastifyai.data.MealType;
import com.example.beastifyai.databinding.FragmentDietCaloriesBinding;
import com.example.beastifyai.interfaces.FoodUpdateListener;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class DietCaloriesFragment extends Fragment implements FoodUpdateListener {
    private FragmentDietCaloriesBinding binding;
    private PieChart caloriesPieChart;
    private int totalCaloriesGoal;
    private Map<MealType, Integer> mealCalories;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDietCaloriesBinding.inflate(inflater, container, false);
        initViews();
        loadGoalCalories();
        initializeMealCalories();
        setupPieChart();
        updateCalorieDisplay();
        return binding.getRoot();
    }

    private void loadGoalCalories() {
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE);
        String goalBMRStr = sharedPreferences.getString("goalBMR", "2000");
        totalCaloriesGoal = Integer.parseInt(goalBMRStr);
    }

    private void initViews() {
        caloriesPieChart = binding.caloriesPieChart;
    }

    private void initializeMealCalories() {
        mealCalories = new EnumMap<>(MealType.class);
        for (MealType mealType : MealType.values()) {
            mealCalories.put(mealType, 0);
        }
    }

    private void setupPieChart() {
        caloriesPieChart.setDrawHoleEnabled(true);
        caloriesPieChart.setHoleColor(Color.TRANSPARENT);
        caloriesPieChart.setTransparentCircleColor(Color.TRANSPARENT);
        caloriesPieChart.setTransparentCircleAlpha(0);
        caloriesPieChart.setDescription(null);
        caloriesPieChart.setDrawEntryLabels(false);
        caloriesPieChart.getLegend().setEnabled(false);
    }

    @Override
    public void onFoodAdded(DemoFood food, MealType mealType) {
        int calories = food.getCalories();
        mealCalories.put(mealType, mealCalories.get(mealType) + calories);
        updateCalorieDisplay();
    }

    private void updateCalorieDisplay() {
        int totalCalories = 0;
        for (int calories : mealCalories.values()) {
            totalCalories += calories;
        }

        // Update total calories and goal display
        binding.totalCalories.setText(String.valueOf(totalCalories));
        binding.goalCaloriesValue.setText(String.valueOf(totalCaloriesGoal));

        // Update meal calorie displays
        binding.breakfastCalories.setText(String.format("%d cal", mealCalories.get(MealType.BREAKFAST)));
        binding.lunchCalories.setText(String.format("%d cal", mealCalories.get(MealType.LUNCH)));
        binding.dinnerCalories.setText(String.format("%d cal", mealCalories.get(MealType.DINNER)));
        binding.snacksCalories.setText(String.format("%d cal", mealCalories.get(MealType.SNACKS)));

        // Update pie chart
        List<PieEntry> entries = new ArrayList<>();
        if (totalCalories > 0) {
            for (Map.Entry<MealType, Integer> entry : mealCalories.entrySet()) {
                if (entry.getValue() > 0) {
                    entries.add(new PieEntry(entry.getValue(), entry.getKey().getDisplayName()));
                }
            }
        } else {
            // Show empty state with equal segments
            entries.add(new PieEntry(1f, "Breakfast"));
            entries.add(new PieEntry(1f, "Lunch"));
            entries.add(new PieEntry(1f, "Dinner"));
            entries.add(new PieEntry(1f, "Snacks"));
        }

        PieDataSet dataSet = new PieDataSet(entries, "Calories");
        dataSet.setColors(
            getResources().getColor(R.color.progress_blue),
            getResources().getColor(R.color.accent_orange),
            Color.parseColor("#4CAF50"),
            Color.parseColor("#9C27B0")
        );
        dataSet.setDrawValues(false);

        PieData pieData = new PieData(dataSet);
        caloriesPieChart.setData(pieData);
        caloriesPieChart.invalidate();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
} 