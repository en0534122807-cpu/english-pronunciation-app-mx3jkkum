package com.generated.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "pronunciation.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_WORDS = "words";
    private static final String COL_ID = "id";
    private static final String COL_WORD = "word";
    private static final String COL_IS_FAV = "is_favorite";
    private static final String COL_TIMESTAMP = "timestamp";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_WORDS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_WORD + " TEXT UNIQUE, " +
                COL_IS_FAV + " INTEGER DEFAULT 0, " +
                COL_TIMESTAMP + " INTEGER)";
        db.execSQL(createTable);
        
        // Seed initial dictionary words
        String[] initialWords = {
            "apple", "banana", "cat", "dog", "elephant", "flower", "guitar", "house",
            "island", "jungle", "kangaroo", "lemon", "mountain", "notebook", "orange",
            "pencil", "queen", "rabbit", "sun", "tree", "umbrella", "violin", "window",
            "xylophone", "yacht", "zebra", "algorithm", "application", "browser", "computer",
            "developer", "engineering", "framework", "github", "hardware", "internet",
            "javascript", "keyboard", "laptop", "mobile", "network", "object", "python",
            "query", "repository", "software", "terminal", "usb", "virtual", "wifi",
            "beautiful", "challenge", "different", "education", "fascinating", "generator",
            "happiness", "important", "journey", "knowledge", "language", "management",
            "necessary", "opportunity", "performance", "quality", "recognition", "success",
            "technology", "understanding", "valuable", "wonderful", "xenon", "youthful", "zoology"
        };

        for (String w : initialWords) {
            ContentValues cv = new ContentValues();
            cv.put(COL_WORD, w);
            cv.put(COL_IS_FAV, 0);
            cv.put(COL_TIMESTAMP, 0);
            db.insertWithOnConflict(TABLE_WORDS, null, cv, SQLiteDatabase.CONFLICT_IGNORE);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WORDS);
        onCreate(db);
    }

    public List<String> getAllWords() {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_WORD + " FROM " + TABLE_WORDS + " ORDER BY " + COL_WORD + " ASC", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void logSearch(String word) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_WORD, word.toLowerCase().trim());
        cv.put(COL_TIMESTAMP, System.currentTimeMillis());
        // Insert or update timestamp if exists
        db.insertWithOnConflict(TABLE_WORDS, null, cv, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public List<String> getHistory() {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_WORD + " FROM " + TABLE_WORDS + " WHERE " + COL_TIMESTAMP + " > 0 ORDER BY " + COL_TIMESTAMP + " DESC", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void clearHistory() {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TIMESTAMP, 0);
        db.update(TABLE_WORDS, cv, COL_TIMESTAMP + " > 0", null);
    }

    public boolean isFavorite(String word) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_IS_FAV + " FROM " + TABLE_WORDS + " WHERE " + COL_WORD + " = ?", new String[]{word.toLowerCase().trim()});
        boolean fav = false;
        if (cursor.moveToFirst()) {
            fav = cursor.getInt(0) == 1;
        }
        cursor.close();
        return fav;
    }

    public void setFavorite(String word, boolean favorite) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_IS_FAV, favorite ? 1 : 0);
        int rows = db.update(TABLE_WORDS, cv, COL_WORD + " = ?", new String[]{word.toLowerCase().trim()});
        if (rows == 0) {
            cv.put(COL_WORD, word.toLowerCase().trim());
            cv.put(COL_TIMESTAMP, 0);
            db.insert(TABLE_WORDS, null, cv);
        }
    }

    public List<String> getFavorites() {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_WORD + " FROM " + TABLE_WORDS + " WHERE " + COL_IS_FAV + " = 1 ORDER BY " + COL_WORD + " ASC", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
