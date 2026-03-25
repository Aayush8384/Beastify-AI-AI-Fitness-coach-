package com.example.beastifyai.ui.diet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.example.beastifyai.R;
import com.example.beastifyai.adapters.DietTrackerPagerAdapter;
import com.example.beastifyai.data.DemoFood;
import com.example.beastifyai.data.MealType;
import com.example.beastifyai.databinding.FragmentDietTrackerBinding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class DietTrackerFragment extends Fragment {
    private FragmentDietTrackerBinding binding;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private DietTrackerPagerAdapter pagerAdapter;
    private DietCaloriesFragment caloriesFragment;
    private DietNutrientsFragment nutrientsFragment;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDietTrackerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewPager = binding.viewPager;
        tabLayout = binding.tabLayout;

        setupViewPager();
    }

    private void setupViewPager() {
        // Create fragments
        AddFoodFragment addFoodFragment = new AddFoodFragment();
        caloriesFragment = new DietCaloriesFragment();
        nutrientsFragment = new DietNutrientsFragment();

        // Initialize adapter with fragments
        pagerAdapter = new DietTrackerPagerAdapter(requireActivity());
        
        // Add fragments to adapter
        pagerAdapter.addFragment(addFoodFragment, "Add Food");
        pagerAdapter.addFragment(caloriesFragment, "Calories");
        pagerAdapter.addFragment(nutrientsFragment, "Nutrients");

        // Set up ViewPager
        viewPager.setAdapter(pagerAdapter);

        // Set up food update listener
        addFoodFragment.setFoodUpdateListener((food, mealType) -> {
            if (caloriesFragment != null) {
                caloriesFragment.onFoodAdded(food, mealType);
            }
            if (nutrientsFragment != null) {
                nutrientsFragment.updateNutrients(food);
            }
        });

        // Set up TabLayout with ViewPager
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(pagerAdapter.getPageTitle(position));
        }).attach();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
} 