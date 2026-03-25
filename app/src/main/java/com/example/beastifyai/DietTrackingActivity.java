package com.example.beastifyai;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.beastifyai.ui.diet.DietTrackerFragment;

public class DietTrackingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diet_tracking);

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, new DietTrackerFragment())
                .commit();
        }
    }
}