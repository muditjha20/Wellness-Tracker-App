package com.example.wellness_tracker_app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HelpfulLinks extends AppCompatActivity {

    Button btn1, btn2, btn3, btn4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_helpful_links);

        btn1 = findViewById(R.id.linkButton1);
        btn2 = findViewById(R.id.linkButton2);
        btn3 = findViewById(R.id.linkButton3);
        btn4 = findViewById(R.id.linkButton4);

        btn1.setOnClickListener(v ->
                openWebsite("https://www.nimh.nih.gov")
        );

        btn2.setOnClickListener(v ->
                openWebsite("https://www.healthline.com")
        );

        btn3.setOnClickListener(v ->
                openWebsite("https://www.lifehack.org")
        );

        btn4.setOnClickListener(v ->
                openWebsite("https://www.coursera.org")
        );

        Button homeButton = findViewById(R.id.homeButton);
        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(HelpfulLinks.this, HomePage.class);
            startActivity(intent);
            finish();
        });

    }

    private void openWebsite(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}