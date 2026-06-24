package com.cuahangkinhmat;

import android.app.Application;
import android.database.sqlite.SQLiteDatabase;

import com.cuahangkinhmat.database.DatabaseHelper;

public class CuaHangKinhMatApplication extends Application {
    private DatabaseHelper databaseHelper;
    private SQLiteDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();

        databaseHelper = new DatabaseHelper(this);
        database = databaseHelper.getWritableDatabase();
    }

    public SQLiteDatabase getDatabase() {
        return database;
    }
}
