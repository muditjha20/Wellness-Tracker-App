package com.example.wellness_tracker_app;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class UserNutrition {
    private int userId;
    private String meals;
    private String category;
    private long date;

    public UserNutrition(int userId, String meals, String category, long date) {
        this.userId = userId;
        this.meals = meals;
        this.category = category;
        this.date = date;
    }

    public int getUserId() {
        return userId;
    }

    public String getMeals() {
        return meals;
    }

    public String getCategory() {
        return category;
    }

    public long getDate() {
        return date;
    }

    public String getReadableDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                .withZone(ZoneId.systemDefault());

        return formatter.format(Instant.ofEpochMilli(date));
    }




}
