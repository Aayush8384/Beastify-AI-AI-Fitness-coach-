package com.example.beastifyai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.beastifyai.InfoActivity;

public class AgeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_age);

        EditText etAge = findViewById(R.id.etAge);
        Button btnNextAge = findViewById(R.id.btnNextAge);

        // Get name from previous screen
        //String userName = getIntent().getStringExtra("USER_NAME");

        btnNextAge.setOnClickListener(v -> {
            String agestr = etAge.getText().toString().trim();
            int age = Integer.parseInt(agestr);
            Intent intent = new Intent(AgeActivity.this, InfoActivity.class);
            //intent.putExtra("USER_NAME", userName);
            intent.putExtra("age", age);
            startActivity(intent);
        });
    }
}
