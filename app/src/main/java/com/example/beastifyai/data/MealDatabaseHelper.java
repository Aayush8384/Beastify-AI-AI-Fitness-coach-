package com.example.beastifyai.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MealDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "meals.db";
    private static final int DATABASE_VERSION = 1;

    // Table name
    public static final String TABLE_MEALS = "meals";

    // Column names
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_MEAL_NAME = "meal_name";
    public static final String COLUMN_MEAL_TYPE = "meal_type";
    public static final String COLUMN_CALORIES = "calories";
    public static final String COLUMN_NOTES = "notes";
    public static final String COLUMN_DATE = "date";

    // Create table SQL query
    private static final String CREATE_TABLE_MEALS = "CREATE TABLE " + TABLE_MEALS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_MEAL_NAME + " TEXT NOT NULL,"
            + COLUMN_MEAL_TYPE + " TEXT NOT NULL,"
            + COLUMN_CALORIES + " INTEGER NOT NULL,"
            + COLUMN_NOTES + " TEXT,"
            + COLUMN_DATE + " DATETIME DEFAULT CURRENT_TIMESTAMP"
            + ")";

    public MealDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_MEALS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEALS);
        onCreate(db);
    }

    public long insertMeal(String mealName, String mealType, int calories, String notes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_MEAL_NAME, mealName);
        values.put(COLUMN_MEAL_TYPE, mealType);
        values.put(COLUMN_CALORIES, calories);
        values.put(COLUMN_NOTES, notes);

        long result = db.insert(TABLE_MEALS, null, values);
        db.close();
        return result;
    }
} 