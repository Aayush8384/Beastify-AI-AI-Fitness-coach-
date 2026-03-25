package com.example.beastifyai;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ExerciseActivity extends AppCompatActivity {
    private TextView workoutDaysText;
    private RecyclerView exerciseList;
    private String workoutDays;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise);

        // Initialize views
        workoutDaysText = findViewById(R.id.workoutDaysText);
        exerciseList = findViewById(R.id.exerciseList);

        // Get workout days from shared preferences
        SharedPreferences prefs = getSharedPreferences("UserData", MODE_PRIVATE);
        workoutDays = prefs.getString("workout", "0 days");

        // Set workout days text
        workoutDaysText.setText("Your workout plan for " + workoutDays);

        // Set up RecyclerView
        exerciseList.setLayoutManager(new LinearLayoutManager(this));
        
        // Generate and display workout plan based on days
        generateWorkoutPlan();
    }

    private void generateWorkoutPlan() {
        String[] exercises;
        String[] descriptions;

        switch (workoutDays) {
            case "1 day":
                exercises = new String[]{"Full Body Workout"};
                descriptions = new String[]{"A complete workout hitting all major muscle groups in one session."};
                break;
            case "2 days":
                exercises = new String[]{
                        "Upper Body", "Lower Body"
                };
                descriptions = new String[]{
                        "Focus on chest, back, shoulders, arms.",
                        "Focus on quadriceps, hamstrings, calves, and core."
                };
                break;

            case "3 days":
                exercises = new String[]{"Push Day", "Pull Day", "Leg Day"};
                descriptions = new String[]{
                        "Chest, shoulders, and triceps exercises.",
                        "Back and biceps focused exercises.",
                        "Leg-focused training including squats and deadlifts."
                };
                break;
            case "4 days":
                exercises = new String[]{"Upper Body", "Lower Body", "Upper Body", "Lower Body"};
                descriptions = new String[]{
                        "First Upper Body workout (chest, back, shoulders, arms).",
                        "First Lower Body workout (legs, glutes, core).",
                        "Second Upper Body workout (different variations).",
                        "Second Lower Body workout (different angles)."
                };
                break;

            case "5 days":
                exercises = new String[]{"Push Day", "Pull Day", "Leg Day", "Upper Body", "Lower Body"};
                descriptions = new String[]{
                        "Chest, shoulders, and triceps exercises.",
                        "Back and biceps focused exercises.",
                        "Leg-focused training with squats and deadlifts.",
                        "Upper body strength with variation.",
                        "Lower body strength and endurance."
                };
                break;

            case "6 days":
                exercises = new String[]{"Push Day", "Pull Day", "Leg Day", "Upper Body", "Lower Body", "Core & Cardio"};
                descriptions = new String[]{
                        "Chest, shoulders, triceps training.",
                        "Back and biceps session.",
                        "Leg strength and stability exercises.",
                        "Upper body functional training.",
                        "Lower body hypertrophy.",
                        "Core strengthening and cardiovascular endurance."
                };
                break;
            case "7 days":
                exercises = new String[]{"Push Day", "Pull Day", "Leg Day", "Push Day", "Pull Day", "Leg Day", "Cardio Day"};
                descriptions = new String[]{
                        "First Push workout (chest, shoulders, triceps).",
                        "First Pull workout (back, biceps).",
                        "First Leg workout (quads, glutes, hamstrings).",
                        "Second Push workout (different angles/intensity).",
                        "Second Pull workout (focus on rear delts, traps).",
                        "Second Leg workout (hamstring/glute focused).",
                        "Full cardio session for endurance."
                };
                break;

            default:
                exercises = new String[]{
                    "Light Cardio",
                    "Basic Stretching",
                    "Mobility Work"
                };
                descriptions = new String[]{
                    "30 minutes of walking or light jogging",
                    "Full body stretching routine",
                    "Joint mobility and flexibility exercises"
                };
                break;
        }

        // Create and set adapter
        ExerciseAdapter adapter = new ExerciseAdapter(this, exercises, descriptions);
        exerciseList.setAdapter(adapter);
    }
} 