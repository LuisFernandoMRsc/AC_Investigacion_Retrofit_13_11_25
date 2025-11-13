package com.example.ac_investigacion_retrofit_13_11_25;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "ClimaDB.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE clima(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "ciudad TEXT," +
                "temperature TEXT," +
                "wind TEXT," +
                "description TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public long insertarClima(String ciudad, String temp, String wind, String desc) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("ciudad", ciudad);
        values.put("temperature", temp);
        values.put("wind", wind);
        values.put("description", desc);

        return db.insert("clima", null, values);
    }

    public boolean actualizarClima(int id, String ciudad, String temp, String wind, String desc) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("ciudad", ciudad);
        values.put("temperature", temp);
        values.put("wind", wind);
        values.put("description", desc);

        return db.update("clima", values, "id=?", new String[]{String.valueOf(id)}) > 0;
    }

    public ArrayList<Clima> obtenerClimas() {
        ArrayList<Clima> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM clima", null);

        if (cursor.moveToFirst()) {
            do {
                Clima c = new Clima();
                c.setId(cursor.getInt(0));
                c.setCiudad(cursor.getString(1));
                c.setTemperature(cursor.getString(2));
                c.setWind(cursor.getString(3));
                c.setDescription(cursor.getString(4));
                lista.add(c);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return lista;
    }
}
