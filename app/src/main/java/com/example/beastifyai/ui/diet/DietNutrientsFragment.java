package com.example.beastifyai.ui.diet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.beastifyai.R;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.example.beastifyai.data.DemoFood;
import com.example.beastifyai.databinding.FragmentDietNutrientsBinding;
import java.util.HashMap;
import java.util.Map;

public class DietNutrientsFragment extends Fragment {
    private FragmentDietNutrientsBinding binding;
    private TextView proteinTotal, proteinGoal, proteinLeft;
    private TextView carbsTotal, carbsGoal, carbsLeft;
    private TextView fatTotal, fatGoal, fatLeft;
    private TextView fiberTotal, fiberGoal, fiberLeft;
    private TextView sugarTotal, sugarGoal, sugarLeft;

    private LinearProgressIndicator proteinProgress;
    private LinearProgressIndicator carbsProgress;
    private LinearProgressIndicator fatProgress;
    private LinearProgressIndicator fiberProgress;
    private LinearProgressIndicator sugarProgress;

    private Map<String, Integer> currentNutrients;
    private static final Map<String, Integer> NUTRIENT_GOALS = new HashMap<String, Integer>() {{
        put("protein", 140);
        put("carbs", 349);
        put("fat", 93);
        put("fiber", 38);
        put("sugar", 105);
    }};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDietNutrientsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        currentNutrients = new HashMap<String, Integer>() {{
            put("protein", 0);
            put("carbs", 0);
            put("fat", 0);
            put("fiber", 0);
            put("sugar", 0);
        }};
        updateNutrientData();
    }

    private void initViews(View view) {
        // Initialize TextViews
        proteinTotal = view.findViewById(R.id.proteinTotal);
        proteinGoal = view.findViewById(R.id.proteinGoal);
        proteinLeft = view.findViewById(R.id.proteinLeft);

        carbsTotal = view.findViewById(R.id.carbsTotal);
        carbsGoal = view.findViewById(R.id.carbsGoal);
        carbsLeft = view.findViewById(R.id.carbsLeft);

        fatTotal = view.findViewById(R.id.fatTotal);
        fatGoal = view.findViewById(R.id.fatGoal);
        fatLeft = view.findViewById(R.id.fatLeft);

        fiberTotal = view.findViewById(R.id.fiberTotal);
        fiberGoal = view.findViewById(R.id.fiberGoal);
        fiberLeft = view.findViewById(R.id.fiberLeft);

        sugarTotal = view.findViewById(R.id.sugarTotal);
        sugarGoal = view.findViewById(R.id.sugarGoal);
        sugarLeft = view.findViewById(R.id.sugarLeft);

        // Initialize Progress Indicators
        proteinProgress = view.findViewById(R.id.proteinProgress);
        carbsProgress = view.findViewById(R.id.carbsProgress);
        fatProgress = view.findViewById(R.id.fatProgress);
        fiberProgress = view.findViewById(R.id.fiberProgress);
        sugarProgress = view.findViewById(R.id.sugarProgress);
    }

    private void updateNutrientData() {
        // Update with current values instead of zeros
        updateNutrientProgress(proteinProgress, proteinTotal, proteinLeft, 
            currentNutrients.get("protein"), NUTRIENT_GOALS.get("protein"));
        updateNutrientProgress(carbsProgress, carbsTotal, carbsLeft, 
            currentNutrients.get("carbs"), NUTRIENT_GOALS.get("carbs"));
        updateNutrientProgress(fatProgress, fatTotal, fatLeft, 
            currentNutrients.get("fat"), NUTRIENT_GOALS.get("fat"));
        updateNutrientProgress(fiberProgress, fiberTotal, fiberLeft, 
            currentNutrients.get("fiber"), NUTRIENT_GOALS.get("fiber"));
        updateNutrientProgress(sugarProgress, sugarTotal, sugarLeft, 
            currentNutrients.get("sugar"), NUTRIENT_GOALS.get("sugar"));
    }

    private void updateNutrientProgress(LinearProgressIndicator progressBar,
                                      TextView totalView,
                                      TextView leftView,
                                      int current,
                                      int goal) {
        int progress = (int) ((float) current / goal * 100);
        progressBar.setProgress(progress);
        totalView.setText(String.valueOf(current));
        leftView.setText(String.format("%d g", goal - current));
    }

    public void updateNutrients(DemoFood food) {
        if (food == null || binding == null) return;
        
        // Update current nutrient totals
        currentNutrients.put("protein", currentNutrients.get("protein") + (int)food.getProtein());
        currentNutrients.put("carbs", currentNutrients.get("carbs") + (int)food.getCarbs());
        currentNutrients.put("fat", currentNutrients.get("fat") + (int)food.getFat());
        // Assuming fiber and sugar are part of DemoFood, otherwise remove these lines
        currentNutrients.put("fiber", currentNutrients.get("fiber") + (int)food.getFiber());
        currentNutrients.put("sugar", currentNutrients.get("sugar") + (int)food.getSugar());

        // Update the UI with new values
        updateNutrientProgress(proteinProgress, proteinTotal, proteinLeft, 
            currentNutrients.get("protein"), NUTRIENT_GOALS.get("protein"));
        updateNutrientProgress(carbsProgress, carbsTotal, carbsLeft, 
            currentNutrients.get("carbs"), NUTRIENT_GOALS.get("carbs"));
        updateNutrientProgress(fatProgress, fatTotal, fatLeft, 
            currentNutrients.get("fat"), NUTRIENT_GOALS.get("fat"));
        updateNutrientProgress(fiberProgress, fiberTotal, fiberLeft, 
            currentNutrients.get("fiber"), NUTRIENT_GOALS.get("fiber"));
        updateNutrientProgress(sugarProgress, sugarTotal, sugarLeft, 
            currentNutrients.get("sugar"), NUTRIENT_GOALS.get("sugar"));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
} 