package com.example.black_bird;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "BlackBird.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_MITRA = "mitra_ojol";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Membuat tabel database saat aplikasi pertama kali diinstal
        String createTable = "CREATE TABLE " + TABLE_MITRA + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nama TEXT, " +
                "no_hp TEXT, " +
                "plat TEXT, " +
                "password TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MITRA);
        onCreate(db);
    }

    // Fungsi untuk menyimpan data dari form ke dalam Database
    public boolean simpanDataMitra(String nama, String noHp, String plat, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("nama", nama);
        contentValues.put("no_hp", noHp);
        contentValues.put("plat", plat);
        contentValues.put("password", password);

        long result = db.insert(TABLE_MITRA, null, contentValues);
        // Jika result -1 berarti gagal, jika tidak berarti sukses
        return result != -1;
    }
}