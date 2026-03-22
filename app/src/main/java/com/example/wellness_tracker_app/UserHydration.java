package com.example.wellness_tracker_app;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 *  This is a normal java class for getting hydration logs.
 *
 * @author Yushiro Murakami
 */
public class UserHydration {
    private int userId;
    private int cups;
    private long date;

    public UserHydration(int userId, int cups, long date){
        this.userId = userId;
        this.cups = cups;
        this.date = date;
    }

    public int getUserId() { return userId; }

    public int getCups() {
        return cups;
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
