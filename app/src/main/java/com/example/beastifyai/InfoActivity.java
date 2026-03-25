package com.example.beastifyai;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class InfoActivity extends AppCompatActivity {

    private int age;
    private Spinner genderSpinner;
    private EditText heightInput, weightInput;
    private Button nextButton;
    private String selectedGender = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);

        Intent goalIntent = getIntent();
        if (goalIntent != null) {
            age = goalIntent.getIntExtra("age", -1);}

        // Initialize Views
        genderSpinner = findViewById(R.id.genderSpinner);
        heightInput = findViewById(R.id.editText_height);
        weightInput = findViewById(R.id.editText_weight);
        nextButton = findViewById(R.id.btn_submit);

        // Set up Gender Dropdown
        String[] genderOptions = {"Select Gender", "Male", "Female", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, genderOptions);
        genderSpinner.setAdapter(adapter);

        genderSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedGender = genderOptions[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedGender = "";
            }
        });

        // Handle Next Button Click
        nextButton.setOnClickListener(v -> {
            String heightstr = heightInput.getText().toString();
            String weightstr = weightInput.getText().toString();

            if (selectedGender.equals("Select Gender") || heightstr.isEmpty() || weightstr.isEmpty()) {
                Toast.makeText(InfoActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
            } else {
                int height = Integer.parseInt(heightstr);
                int weight = Integer.parseInt(weightstr);
                SharedPreferences sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putInt("height", height);
                editor.putInt("age", age);
                editor.putInt("weight", weight);
                editor.putString("gender", selectedGender);
                editor.apply();

                // Proceed to next activity (replace NextActivity with your actual next screen)
                Intent intent = new Intent(InfoActivity.this, WorkoutActivity.class);
//                intent.putExtra("height", height);
//                intent.putExtra("weight", weight);
//                intent.putExtra("gender", genderOptions);
//                intent.putExtra("directToMaintenance", true);
                startActivity(intent);
            }
        });
    }
}
