package com.example.wellness_tracker_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewMyEntries extends AppCompatActivity {
    String username = "Mike";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_my_entries);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        HydrationTrackerDB hyd = new HydrationTrackerDB(this);

        TextView tvWorkout = findViewById(R.id.tvShowWorkout);
        TextView tvNutrition = findViewById(R.id.tvShowNutrition);
        TextView tvHydration = findViewById(R.id.tvShowHydration);

        tvHydration.setText(getHydrationLogs());


        Button btnHome = findViewById(R.id.btnHome);
        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomePage.class);
            startActivity(intent);
        });
    }

    private String getHydrationLogs() {
        HydrationTrackerDB hyd = new HydrationTrackerDB(this);
        String result = "";
        for (UserHydration userHydration : hyd.getHydration(username)) {
            result += userHydration.getCups() + " cups of water at " + userHydration.getReadableDate();
        }
        return result;
    }
}