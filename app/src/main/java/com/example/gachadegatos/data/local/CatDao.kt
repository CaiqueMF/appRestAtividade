package com.example.gachadegatos.data.local

import android.content.ContentValues
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import com.example.gachadegatos.data.model.CatImage

class CatDao(private val dbHelper: CatDatabaseHelper) {

    fun insert(cat: CatImage) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("id", cat.id)
            put("url", cat.url)
            put("width", cat.width)
            put("height", cat.height)
        }

        db.insertWithOnConflict(
            "favorite_cats",
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
    }

    fun getAll(): List<CatImage> {
        val db = dbHelper.readableDatabase
        val cursor: Cursor = db.rawQuery(
            "SELECT * FROM favorite_cats",
            null
        )

        val cats = mutableListOf<CatImage>()

        cursor.use {
            while (it.moveToNext()) {
                cats.add(
                    CatImage(
                        id = it.getString(it.getColumnIndexOrThrow("id")),
                        url = it.getString(it.getColumnIndexOrThrow("url")),
                        width = it.getInt(it.getColumnIndexOrThrow("width")),
                        height = it.getInt(it.getColumnIndexOrThrow("height"))
                    )
                )
            }
        }

        return cats
    }
}