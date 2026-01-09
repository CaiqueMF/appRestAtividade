package com.example.gachadegatos.repository

import com.example.gachadegatos.data.model.CatImage
import com.example.gachadegatos.data.remote.RetrofitInstance
import android.content.Context
import com.example.gachadegatos.data.local.FavoritesStorage

class CatRepository(context: Context) {

    private val storage = FavoritesStorage(context)

    suspend fun getRandomCat(): CatImage? {
        val response = RetrofitInstance.api.getRandomCat()
        return response.firstOrNull()
    }

    fun addFavorite(cat: CatImage) {
        storage.addFavorite(cat)
    }

    fun getFavorites(): List<CatImage> {
        return storage.getFavorites()
    }
}