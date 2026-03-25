package com.example.beastifyai;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GoalActivity extends AppCompatActivity {
    private RadioGroup goalGroup;
    private Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goal);

        // Initialize UI elements
        goalGroup = findViewById(R.id.goalGroup);
        nextButton = findViewById(R.id.nextButton);


        // Handle next button click
        nextButton.setOnClickListener(v -> {
            int selectedId = goalGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(GoalActivity.this, "Please select a goal!", Toast.LENGTH_SHORT).show();
            } else {
                RadioButton selectedRadioButton = findViewById(selectedId);
                String goal = selectedRadioButton.getText().toString();

                SharedPreferences sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("goal", goal);  // Save as string
                editor.apply();
                // Pass goal data if needed
                Intent intent = new Intent(GoalActivity.this, MaintenanceActivity.class);

                startActivity(intent);
            }
        });
    }
}
