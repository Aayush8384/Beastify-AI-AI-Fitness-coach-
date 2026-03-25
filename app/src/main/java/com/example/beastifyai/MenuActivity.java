package com.example.beastifyai;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MenuActivity extends AppCompatActivity {

    private static final String TAG = "MenuActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        try {
        // Find the option containers
            CardView dietTrackingOption = findViewById(R.id.dietTrackingOption);
            CardView exerciseOption = findViewById(R.id.exerciseOption);
            CardView aiCoachOption = findViewById(R.id.aiCoachOption);

            if (dietTrackingOption == null) {
                Log.e(TAG, "dietTrackingOption is null");
                Toast.makeText(this, "Error: dietTrackingOption not found", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
            if (exerciseOption == null) {
                Log.e(TAG, "exerciseOption is null");
                Toast.makeText(this, "Error: exerciseOption not found", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
            if (aiCoachOption == null) {
                Log.e(TAG, "aiCoachOption is null");
                Toast.makeText(this, "Error: aiCoachOption not found", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

        // Set click listeners for each option
        dietTrackingOption.setOnClickListener(v -> {
                try {
            Intent intent = new Intent(MenuActivity.this, DietTrackingActivity.class);
            startActivity(intent);
                } catch (Exception e) {
                    Log.e(TAG, "Error starting diet tracking", e);
                    Toast.makeText(MenuActivity.this, "Error starting diet tracking: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
        });

        exerciseOption.setOnClickListener(v -> {
                try {
            Intent intent = new Intent(MenuActivity.this, ExerciseActivity.class);
            startActivity(intent);
                } catch (Exception e) {
                    Log.e(TAG, "Error starting exercise", e);
                    Toast.makeText(MenuActivity.this, "Error starting exercise: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
        });

        aiCoachOption.setOnClickListener(v -> {
                try {
            Intent intent = new Intent(MenuActivity.this, AiCoachActivity.class);
            startActivity(intent);
                } catch (Exception e) {
                    Log.e(TAG, "Error starting AI coach", e);
                    Toast.makeText(MenuActivity.this, "Error starting AI coach: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
        });
        } catch (Exception e) {
            Log.e(TAG, "Error initializing menu", e);
            Toast.makeText(this, "Error initializing menu: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            finish();
        }
    }
} 