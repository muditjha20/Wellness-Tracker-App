package com.example.wellness_tracker_app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class HydrationTrackerDB extends SQLiteOpenHelper {
    // Define the database name and column name.
    private static final String ID_COL = "id";
    private static final String DATABASE_NAME = "hydration_tracker_db";
    private static final String USER_ID = "user_id";
    private static final String TABLE_NAME = "hydration_logs";
    private static final String CUPS = "cups";
    private static final String DATE = "date";

    public HydrationTrackerDB(Context context) {
        super(context, DATABASE_NAME, null, 2);
    }

    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                ID_COL + " INTEGER PRIMARY KEY AUTOINCREMENT, " +  //uniquely identifies the table.
                USER_ID + " INTEGER, " +
                CUPS + " INTEGER, " +
                DATE + " INTEGER)";
        db.execSQL(createTable);
        Log.d("HydrationTrackerDB", "Table created");
    }
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
        Log.d("HydrationTrackerDB", "Table upgraded");
    }

    /**
     *  This method saves the hydration log.
     *
     * @param userId the given user ID.
     * @param cups the number of cups drunk.
     * @return the hydration log.
     */
    public UserHydration saveHydration(int userId, int cups) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        long currentTime = System.currentTimeMillis();
        values.put(USER_ID, userId);
        values.put(CUPS, cups);
        values.put(DATE, currentTime);

        Log.d("HydrationTrackerDB", "Inserting data: " + userId + ", " + cups + ", " + currentTime);
        db.insert(TABLE_NAME, null, values);
        db.close();
        return new UserHydration(userId, cups, currentTime);
    }

    /**
     *  This method gets the hydration logs with the given username.
     *
     * @param userId the given user ID.
     * @return the list of hydration logs.
     */
    public List<UserHydration> getHydration(int userId) {

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + USER_ID + " = ?", new String[]{String.valueOf(userId)});
        List<UserHydration> hydration = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                int cups = cursor.getInt(cursor.getColumnIndexOrThrow(CUPS));
                long date = cursor.getLong(cursor.getColumnIndexOrThrow(DATE));
                UserHydration userHydration = new UserHydration(userId, cups, date);
                hydration.add(userHydration);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return hydration;
    }
}
