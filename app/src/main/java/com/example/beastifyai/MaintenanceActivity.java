package com.example.beastifyai;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MaintenanceActivity extends AppCompatActivity {

    private TextView tvResult;
    private TextView tvWorkoutBMR;
    private TextView tvGoalBMR;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maintenance);

        try {
        tvResult = findViewById(R.id.tvResult);
        tvWorkoutBMR = findViewById(R.id.tvWorkoutBMR);
        tvGoalBMR = findViewById(R.id.tvGoalBMR);
        btnNext = findViewById(R.id.btnNext);

        SharedPreferences sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE);
            String workout = sharedPreferences.getString("workout", "0 days");
            int age = sharedPreferences.getInt("age", 0);
            int height = sharedPreferences.getInt("height", 0);
            int weight = sharedPreferences.getInt("weight", 0);
            String gender = sharedPreferences.getString("gender", "Select Gender");
            String goal = sharedPreferences.getString("goal", "Maintaining current physique (Maintenance)");

            // Validation for missing or zero values
            if (age == 0 || height == 0 || weight == 0 || gender.equals("Select Gender")) {
                Toast.makeText(this, "Please complete your profile information first!", Toast.LENGTH_LONG).show();
                startActivity(new Intent(this, InfoActivity.class));
                finish();
                return;
            }

            // Calculating maintenance calories (BMR)
            double bmr, bmrmaintain;
            if (gender.equalsIgnoreCase("Male")) {
                bmr = (10 * weight) + (6.25 * height) - (5 * age) + 5;
                bmrmaintain = bmr * 1.2;
            } else {
                bmr = (10 * weight) + (6.25 * height) - (5 * age) - 161;
                bmrmaintain = bmr * 1.2;
            }

            double bmrafterworkout;
            if (workout.equalsIgnoreCase("0 days")) {
                bmrafterworkout = bmr * 1.2;
            } else if (workout.equalsIgnoreCase("1 day") || workout.equalsIgnoreCase("2 days")) {
                bmrafterworkout = bmr * 1.375;
            } else if (workout.equalsIgnoreCase("3 days") || workout.equalsIgnoreCase("4 days") || workout.equalsIgnoreCase("5 days")) {
            bmrafterworkout = bmr * 1.55;
            } else if (workout.equalsIgnoreCase("6 days") || workout.equalsIgnoreCase("7 days")) {
                bmrafterworkout = bmr * 1.725;
            } else {
                bmrafterworkout = bmr;
            }

            // Normalize goal string for comparison
            String normalizedGoal = goal.trim();
            double goalBMR = 0;
            if (normalizedGoal.equalsIgnoreCase("Shedding fat while preserving muscle (Cutting)")) {
                goalBMR = bmrafterworkout - 400;
            } else if (normalizedGoal.equalsIgnoreCase("Shedding fat and gaining muscle (Body Recomposition)")) {
                goalBMR = bmrafterworkout - 150;
            } else if (normalizedGoal.equalsIgnoreCase("Maintaining current physique (Maintenance)")) {
                goalBMR = bmrafterworkout;
            } else if (normalizedGoal.equalsIgnoreCase("Building muscle and increasing weight (Bulking)")) {
                goalBMR = bmrafterworkout + 400;
            } else {
                // Fallback: set to bmrafterworkout and show a debug Toast
                goalBMR = bmrafterworkout;
                Toast.makeText(this, "Goal string not matched: '" + normalizedGoal + "'", Toast.LENGTH_LONG).show();
            }

            // Debug Toast to show calculation values
            Toast.makeText(this, "age: " + age + ", height: " + height + ", weight: " + weight + ", gender: " + gender + ", goal: " + goal + ", goalBMR: " + goalBMR, Toast.LENGTH_LONG).show();

            // Save goalBMR to SharedPreferences for use in other activities
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("goalBMR", String.valueOf(Math.round(goalBMR)));
            editor.apply();

                tvResult.setText("Your Maintenance Calories: " + Math.round(bmrmaintain) + " kcal/day");
            tvWorkoutBMR.setText("Your new Maintenance Calories Considering Calories Burned In Workout: " + Math.round(bmrafterworkout) + " kcal/day");
            tvGoalBMR.setText("Your Goal calories are: " + Math.round(goalBMR) + " kcal/day");

        // Handle button click to move to the next screen
        btnNext.setOnClickListener(v -> {
                try {
            Intent intent = new Intent(MaintenanceActivity.this, MenuActivity.class);
            startActivity(intent);
                    finish();
                } catch (Exception e) {
                    Toast.makeText(this, "Error starting menu activity", Toast.LENGTH_SHORT).show();
                    e.printStackTrace();
                }
            });

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing activity", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
}
