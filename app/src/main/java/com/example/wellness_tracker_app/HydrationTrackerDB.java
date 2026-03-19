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
    private static final String TABLE_NAME = "hydration_logs";
    private static final String USERNAME = "username";
    private static final String CUPS = "cups";
    private static final String DATE = "date";


    /*
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_NAME + " ("
                + ID_COL + " INTEGER PRIMARY KEY AUTOINCREMENT, "   //uniquely identifies the table.
                + NAME_COL + " TEXT,"    //column name and type.
                + AGE_COL + " INTEGER)";

        db.execSQL(query);    //execute the SQL query. Cannot be used for SELECT/INSERT/UPDATE/DELETE.
    }
     */

    public HydrationTrackerDB(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " ("
                + ID_COL + " INTEGER PRIMARY KEY AUTOINCREMENT, "   //uniquely identifies the table.
        +USERNAME + " TEXT, " +
                CUPS + " INTEGER, " +
                DATE + " INTEGER)";
        db.execSQL(createTable);
        Log.d("HydrationTrackerDB", "Table created");
    }
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public UserHydration saveHydration(String username, int cups) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        long currentTime = System.currentTimeMillis();
        values.put(USERNAME, username);
        values.put(CUPS, cups);
        values.put(DATE, currentTime);

        Log.d("HydrationTrackerDB", "Inserting data: " + username + ", " + cups + ", " + currentTime);
        db.insert(TABLE_NAME, null, values);
        db.close();
        return new UserHydration(username, cups, currentTime);
    }

    /**
     *  This method gets the hydration logs with the given username.
     *
     * @param username the given username.
     * @return the list of hydration logs.
     */
    public List<UserHydration> getHydration(String username) {
        if (username == null) {
            return new ArrayList<>();
        }

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + USERNAME + " = ?", new String[]{username});
        List<UserHydration> hydration = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(USERNAME));
                int cups = cursor.getInt(cursor.getColumnIndexOrThrow(CUPS));
                long date = cursor.getLong(cursor.getColumnIndexOrThrow(DATE));
                UserHydration userHydration = new UserHydration(name, cups, date);
                hydration.add(userHydration);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return hydration;
    }
}
