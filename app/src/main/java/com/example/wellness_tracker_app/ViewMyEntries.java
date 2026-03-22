package com.example.wellness_tracker_app;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewMyEntries extends AppCompatActivity {
    private int userId = 1;

    private String originalResult = "";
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


        TextView tvResult = findViewById(R.id.tvResult);
        EditText editText = findViewById(R.id.editTextText);
        Button btnHydration = findViewById(R.id.btnHydration);
        Button btnDailyWorkout = findViewById(R.id.btnDailyWorkout);
        Button btnNutrition = findViewById(R.id.btnNutrition);
        Button btnHome = findViewById(R.id.btnHome);

        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
                String keyword = s.toString();
                tvResult.setText(filter(keyword));
            }
        });

        btnHydration.setOnClickListener(v -> {
            originalResult = getHydrationLogs();
            tvResult.setText(originalResult);
        });

//        btnDailyWorkout.setOnClickListener(v -> {
//            originalResult = getDailyWorkoutLogs();
//            tvResult.setText(originalResult);
//        });
//
//        btnNutrition.setOnClickListener(v -> {
//            originalResult = getNutritionLogs();
//            tvResult.setText(originalResult);
//        });


        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomePage.class);
            startActivity(intent);
        });
    }

    private String getHydrationLogs() {
        HydrationTrackerDB helper = new HydrationTrackerDB(this);
        String result = "";
        for (UserHydration userHydration : helper.getHydration(userId)) {
            result += userHydration.getCups() + " cups of water at " + userHydration.getReadableDate() + "\n";
        }
        return result;
    }
//
//    private String getDailyWorkoutLogs() {
//        DailyWorkoutTrackerDB helper = new DailyWorkoutTrackerDB(this);
//        String result = "";
//        for (UserDailyWorkout userDailyWorkout : helper.getDailyWorkout(userId)) {
//            result += userDailyWorkout.getType() + " at " + userDailyWorkout.getReadableDate() + "\n";
//        }
//        return result;
//    }
//
//    private String getNutritionLogs() {
//        NutritionTrackerDB helper = new NutritionTrackerDB(this);
//        String result = "";
//        for (UserNutrition userNutrition : helper.getNutrition(userId)) {
//            result += userNutrition.getMeals() + " at " + userNutrition.getReadableDate() + "\n";
//        }
//        return result;
//    }


    private String filter(String keyword) {
        // If non keyword is given, the return the original result.
        if (keyword.isEmpty()) {
            return originalResult;
        }

        String[] lines = originalResult.split("\n");
        String result = "";
        for (String line : lines) {
            if (line.contains(keyword)) {
                result += line + "\n";
            }
        }
        return result;
    }

}