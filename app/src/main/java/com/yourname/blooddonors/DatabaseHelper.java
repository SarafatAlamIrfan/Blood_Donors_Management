package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // --- DATABASE & TABLE CONSTANTS ---
    public static final String DATABASE_NAME = "BloodDonors.db";
    public static final String TABLE_NAME = "donors_table";

    // --- COLUMN CONSTANTS ---
    public static final String COL_1 = "ID";
    public static final String COL_2 = "NAME";
    public static final String COL_3 = "BLOOD_GROUP";
    public static final String COL_4 = "PHONE";
    public static final String COL_5 = "ADDRESS";
    public static final String COL_6 = "PASSWORD";
    public static final String COL_7 = "USERNAME";

    public DatabaseHelper(Context context) {
        // Version is set to 2 because we added the Username column later!
        super(context, DATABASE_NAME, null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Build the table with all 7 columns
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, NAME TEXT, BLOOD_GROUP TEXT, PHONE TEXT, ADDRESS TEXT, PASSWORD TEXT, USERNAME TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // If we change the database version, delete the old table and make a new one
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ==========================================
    //       1. SIGNUP & LOGIN METHODS
    // ==========================================

    // Register a new donor
    public boolean insertDonor(String name, String bloodGroup, String phone, String address, String password, String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, name);
        contentValues.put(COL_3, bloodGroup);
        contentValues.put(COL_4, phone);
        contentValues.put(COL_5, address);
        contentValues.put(COL_6, password);
        contentValues.put(COL_7, username);

        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1;
    }

    // Verify login credentials
    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE USERNAME=? AND PASSWORD=?", new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // ==========================================
    //       2. FORGOT PASSWORD METHODS
    // ==========================================

    // Check if the username and phone match (Identity Verification)
    public boolean checkUserVerification(String username, String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE USERNAME=? AND PHONE=?", new String[]{username, phone});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Save the newly created password
    public boolean updatePassword(String username, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_6, newPassword);

        int result = db.update(TABLE_NAME, contentValues, "USERNAME=?", new String[]{username});
        return result > 0;
    }

    // ==========================================
    //       3. DASHBOARD METHODS
    // ==========================================

    // Fetch every single user to show in the list
    public Cursor getAllDonors() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    // ==========================================
    //       4. PROFILE METHODS
    // ==========================================

    // Fetch the specific data for the person who is currently logged in
    public Cursor getDonorProfile(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE USERNAME=?", new String[]{username});
    }

    // Save changes when they edit their profile
    public boolean updateProfile(String username, String name, String phone, String address) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, name);
        contentValues.put(COL_4, phone);
        contentValues.put(COL_5, address);

        int result = db.update(TABLE_NAME, contentValues, "USERNAME=?", new String[]{username});
        return result > 0;
    }
}