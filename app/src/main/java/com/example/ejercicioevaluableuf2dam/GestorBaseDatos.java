package com.example.ejercicioevaluableuf2dam;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class GestorBaseDatos extends SQLiteOpenHelper {

    public GestorBaseDatos(Context context) {
        super(context, "audio", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE media (id INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT, url TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS media");
        onCreate(db);
    }

    public void insertarAudio(String titulo, String url) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("titulo", titulo);
        valores.put("url", url);
        db.insert("media", null, valores);
    }

    public ArrayList<String> getAllAudios() {
        ArrayList<String> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM media", null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String titulo = cursor.getString(1);
                lista.add(id + ". " + titulo);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public ArrayList<String> getAudio(int id) {
        ArrayList<String> datos = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cur = db.rawQuery("SELECT * FROM media WHERE id = ?", new String[]{String.valueOf(id)});
        if (cur.moveToFirst()) {
            datos.add(cur.getString(0)); // id
            datos.add(cur.getString(1)); // titulo
            datos.add(cur.getString(2)); // url
        }
        cur.close();
        return datos;
    }
}
