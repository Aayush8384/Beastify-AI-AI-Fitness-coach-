package com.example.beastifyai;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WorkoutActivity extends AppCompatActivity {

    private CheckBox[] checkboxes;
    private CheckBox lastChecked = null;  // Declare lastChecked
    private Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);

        checkboxes = new CheckBox[]{
                findViewById(R.id.day1),
                findViewById(R.id.day2),
                findViewById(R.id.day3),
                findViewById(R.id.day4),
                findViewById(R.id.day5),
                findViewById(R.id.day6),
                findViewById(R.id.day7),
                findViewById(R.id.day0)
        };

        nextButton = findViewById(R.id.nextButton);

        // Ensure only one checkbox is selected at a time
        for (CheckBox checkbox : checkboxes) {
            checkbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    if (lastChecked != null && lastChecked != buttonView) {
                        lastChecked.setChecked(false);
                    }
                    lastChecked = (CheckBox) buttonView;
                }
            });
        }

        // Next button functionality
        nextButton.setOnClickListener(v -> {
            if (lastChecked == null) {
                Toast.makeText(WorkoutActivity.this, "Please select a workout day!", Toast.LENGTH_SHORT).show();
            } else {
                // Save the selected workout day text
                String selectedWorkout = lastChecked.getText().toString();

                SharedPreferences sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("workout", selectedWorkout);  // Save as string
                editor.apply();

                // Navigate to next screen
                Intent intent = new Intent(WorkoutActivity.this, GoalActivity.class);
                startActivity(intent);
            }
        });
    }
}
