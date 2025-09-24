package com.example.milora.database

import android.content.ContentValues

class Sepetdao {

    fun sepeteUrunEkle(vt: VeriTabaniYardimcisi, urun_ad: String, urun_fiyat: Int, urun_resim: String) {
        val db = vt.writableDatabase
        val values = ContentValues()
        values.put("urun_ad", urun_ad)
        values.put("urun_fiyat", urun_fiyat)
        values.put("urun_resim", urun_resim)

        val cursor=db.rawQuery("SELECT * FROM sepet WHERE urun_ad=?", arrayOf(urun_ad))
        if(cursor.count==0){
            db.insertOrThrow("sepet", null, values)
            db.close()
        }


    }
    fun sepetUrunSil(vt: VeriTabaniYardimcisi, urun_id: Int): Boolean {
        val db = vt.writableDatabase
        val sonuc=db.delete("sepet", "urun_id=?", arrayOf(urun_id.toString()))
        db.close()
        return sonuc>0

    }

    fun sepetUrunleriniGetir(vt: VeriTabaniYardimcisi): ArrayList<SepetDataClass> {
        val sepetListe = ArrayList<SepetDataClass>()
        val db = vt.writableDatabase
        val cursor = db.rawQuery("SELECT * FROM sepet", null)
        while (cursor.moveToNext()) {
            val sepet = SepetDataClass(cursor.getInt(cursor.getColumnIndexOrThrow("urun_id")),
                cursor.getString(cursor.getColumnIndexOrThrow("urun_ad")),
                cursor.getInt(cursor.getColumnIndexOrThrow("urun_fiyat")),
                cursor.getString(cursor.getColumnIndexOrThrow("urun_resim")))
            sepetListe.add(sepet)
        }
        return sepetListe
    }



}