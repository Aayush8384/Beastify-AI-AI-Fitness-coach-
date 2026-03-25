package com.example.beastifyai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class NameActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_name);

        EditText etName = findViewById(R.id.etName);
        Button btnNextName = findViewById(R.id.btnNextName);

        btnNextName.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            Intent intent = new Intent(NameActivity.this, AgeActivity.class);
            intent.putExtra("USER_NAME", name);
            startActivity(intent);
        });
    }
}
