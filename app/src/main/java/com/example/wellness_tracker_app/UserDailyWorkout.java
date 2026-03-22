package com.example.wellness_tracker_app;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class UserDailyWorkout {
    private int userId;
    private String note;
    private String type;
    private long date;

    public UserDailyWorkout(int userId, String note, String type, long date) {
        this.userId = userId;
        this.note = note;
        this.type = type;
        this.date = date;
    }

    public int getUserId() {
        return userId;
    }

    public String getNote() {
        return note;
    }

    public String getType() {
        return type;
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
