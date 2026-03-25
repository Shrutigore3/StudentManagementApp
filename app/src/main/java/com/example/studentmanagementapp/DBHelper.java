package com.example.studentmanagementapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "StudentManagement.db";
    public static final int DB_VERSION = 2;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Student Login Table
        db.execSQL("CREATE TABLE IF NOT EXISTS Student(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "email TEXT, password TEXT, gender TEXT, userId TEXT, enrollmentNo TEXT)");

        // Staff Table
        db.execSQL("CREATE TABLE IF NOT EXISTS Staff(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "staffCode TEXT, password TEXT)");

        // Student Profile Table (NEW)
        db.execSQL("CREATE TABLE IF NOT EXISTS StudentProfile(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "userId TEXT," +
                "name TEXT," +
                "phone TEXT," +
                "course TEXT," +
                "year TEXT," +
                "profileImage TEXT," +
                "sem1 TEXT," +
                "sem2 TEXT," +
                "sem3 TEXT," +
                "sem4 TEXT," +
                "sem5 TEXT," +
                "sem6 TEXT" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS Student");
        db.execSQL("DROP TABLE IF EXISTS Staff");
        db.execSQL("DROP TABLE IF EXISTS StudentProfile");
        onCreate(db);
    }

    // Register Student
    public boolean addStudent(String email, String password, String gender, String userId, String enrollmentNo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("password", password);
        cv.put("gender", gender);
        cv.put("userId", userId);
        cv.put("enrollmentNo", enrollmentNo);
        long result = db.insert("Student", null, cv);
        return result != -1;
    }

    // Register Staff
    public boolean addStaff(String staffCode, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("staffCode", staffCode);
        cv.put("password", password);
        long result = db.insert("Staff", null, cv);
        return result != -1;
    }

    // Student Login
    public boolean checkStudent(String userId, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM Student WHERE userId=? AND password=?",
                new String[]{userId, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Staff Login
    public boolean checkStaff(String staffCode, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM Staff WHERE staffCode=? AND password=?",
                new String[]{staffCode, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Save Student Profile
    public boolean saveStudentProfile(String userId, String name, String phone,
                                      String course, String year,
                                      String profileImage,
                                      String sem1, String sem2, String sem3,
                                      String sem4, String sem5, String sem6) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("userId", userId);
        cv.put("name", name);
        cv.put("phone", phone);
        cv.put("course", course);
        cv.put("year", year);
        cv.put("profileImage", profileImage);
        cv.put("sem1", sem1);
        cv.put("sem2", sem2);
        cv.put("sem3", sem3);
        cv.put("sem4", sem4);
        cv.put("sem5", sem5);
        cv.put("sem6", sem6);

        long result = db.insert("StudentProfile", null, cv);
        return result != -1;
    }

    // Get Student Profile
    public Cursor getStudentProfile(String userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM StudentProfile WHERE userId=?",
                new String[]{userId});
    }
}