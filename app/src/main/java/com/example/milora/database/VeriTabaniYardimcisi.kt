package com.example.milora.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class VeriTabaniYardimcisi(context: Context): SQLiteOpenHelper(context,"milora.sqlite",null,1) {

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("CREATE TABLE sepet(urun_id INTEGER PRIMARY KEY AUTOINCREMENT" +
                ",urun_ad TEXT ,urun_fiyat INTEGER,urun_resim TEXT);")

        db?.execSQL("CREATE TABLE favoriler(urun_id INTEGER PRIMARY KEY AUTOINCREMENT" +
                ",urun_ad TEXT,urun_fiyat INTEGER,urun_resim TEXT)")

    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS sepet")
        db?.execSQL("DROP TABLE IF EXISTS favoriler")
        onCreate(db)
    }


}