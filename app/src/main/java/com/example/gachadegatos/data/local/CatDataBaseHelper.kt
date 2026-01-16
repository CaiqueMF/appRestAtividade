package com.example.gachadegatos.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class CatDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE favorite_cats (
                id TEXT PRIMARY KEY,
                url TEXT NOT NULL,
                width INTEGER,
                height INTEGER
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS favorite_cats")
        onCreate(db)
    }

    companion object {
        private const val DATABASE_NAME = "cats.db"
        private const val DATABASE_VERSION = 1
    }
}