package com.example.beastifyai.ui.diet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beastifyai.R;
import com.example.beastifyai.adapters.DemoFoodAdapter;
import com.example.beastifyai.data.DemoFood;
import com.example.beastifyai.data.MealType;
import com.example.beastifyai.databinding.FragmentAddFoodBinding;
import com.example.beastifyai.interfaces.FoodUpdateListener;

import java.util.ArrayList;
import java.util.List;

public class AddFoodFragment extends Fragment implements DemoFoodAdapter.OnFoodClickListener {
    private FragmentAddFoodBinding binding;
    private FoodUpdateListener foodUpdateListener;
    private DemoFoodAdapter demoFoodAdapter;
    private Spinner mealTypeSpinner;

    public void setFoodUpdateListener(FoodUpdateListener listener) {
        this.foodUpdateListener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAddFoodBinding.inflate(inflater, container, false);
        setupViews();
        return binding.getRoot();
    }

    private void setupViews() {
        try {
            // Setup meal type spinner
            mealTypeSpinner = binding.mealTypeSpinner;
            
            MealType[] mealTypes = MealType.values();
            
            ArrayAdapter<MealType> spinnerAdapter = new ArrayAdapter<>(
                requireContext(),
                R.layout.spinner_item_meal_type,  // Using our custom layout
                mealTypes
            );
            spinnerAdapter.setDropDownViewResource(R.layout.spinner_item_meal_type);  // Using same layout for dropdown
            mealTypeSpinner.setAdapter(spinnerAdapter);

            // Setup RecyclerView for demo foods
            RecyclerView demoFoodRecyclerView = binding.demoFoodRecyclerView;
            demoFoodRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            demoFoodAdapter = new DemoFoodAdapter(createDemoFoods(), this);
            demoFoodRecyclerView.setAdapter(demoFoodAdapter);
        } catch (Exception e) {
            Toast.makeText(requireContext(), 
                "Critical Error in setupViews: " + e.getClass().getSimpleName() + " - " + e.getMessage(), 
                Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private List<DemoFood> createDemoFoods() {
        List<DemoFood> demoFoods = new ArrayList<>();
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

    @Override
    public void onFoodClick(DemoFood food) {
        try {
            if (foodUpdateListener == null) {
                Toast.makeText(requireContext(), 
                    "Error: Food update listener is null", 
                    Toast.LENGTH_LONG).show();
                return;
            }

            Toast.makeText(requireContext(), 
                "Debug: Checking meal type selection", 
                Toast.LENGTH_SHORT).show();

            Object selectedItem = mealTypeSpinner.getSelectedItem();
            if (selectedItem == null) {
                Toast.makeText(requireContext(), 
                    "Please select a meal type first", 
                    Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(requireContext(), 
                "Debug: Selected item class: " + selectedItem.getClass().getSimpleName(), 
                Toast.LENGTH_SHORT).show();

            try {
                MealType selectedMealType = (MealType) selectedItem;
                Toast.makeText(requireContext(), 
                    "Debug: Successfully cast to MealType", 
                    Toast.LENGTH_SHORT).show();

                foodUpdateListener.onFoodAdded(food, selectedMealType);
                
                Toast.makeText(requireContext(), 
                    food.getName() + " added to " + selectedMealType.getDisplayName(), 
                    Toast.LENGTH_SHORT).show();
            } catch (ClassCastException e) {
                Toast.makeText(requireContext(), 
                    "Error: Could not convert selected item to MealType: " + e.getMessage(), 
                    Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(requireContext(), 
                "Critical Error in onFoodClick: " + e.getClass().getSimpleName() + " - " + e.getMessage(), 
                Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
} 