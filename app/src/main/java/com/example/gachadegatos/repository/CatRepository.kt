package com.example.gachadegatos.repository

import android.content.Context
import com.example.gachadegatos.data.local.CatDao
import com.example.gachadegatos.data.local.CatDatabaseHelper
import com.example.gachadegatos.data.model.CatImage
import com.example.gachadegatos.data.remote.RetrofitInstance

class CatRepository(context: Context) {

    private val dao = CatDao(CatDatabaseHelper(context))

    suspend fun getRandomCat(): CatImage? {
        val response = RetrofitInstance.api.getRandomCat()
        return response.firstOrNull()
    }

    fun addFavorite(cat: CatImage) {
        dao.insert(cat)
    }

    fun getFavorites(): List<CatImage> {
        return dao.getAll()
    }

    fun removeFavorite(catId: String) {
        dao.delete(catId)
    }
}
