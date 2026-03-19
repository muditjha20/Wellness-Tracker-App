package com.example.wellness_tracker_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Activity class for Hydration Log functionality.
 *
 * @author Yushiro Murakami
 */
public class HydrationTracker extends AppCompatActivity {

    String username = "Mike";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hydration_tracker);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SeekBar seekBar = findViewById(R.id.seekBar);
        Button btnSave = findViewById(R.id.btnSave);
        TextView tvResult = findViewById(R.id.tvResult);
        HydrationTrackerDB helper = new HydrationTrackerDB(this);


        btnSave.setOnClickListener(v -> {

            int cups = seekBar.getProgress();
            UserHydration userHydration = helper.saveHydration(username, cups);
            String result = "You drunk " + userHydration.getCups() + " cups of water at " + userHydration.getDate();
            tvResult.setText(result);
        });

        Button btnHome = findViewById(R.id.btnHome);
        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomePage.class);
            startActivity(intent);
        });

    }
}