package com.example.gachadegatos.data.local
import android.content.Context
import com.example.gachadegatos.data.model.CatImage
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FavoritesStorage(context: Context) {

    private val prefs = context.getSharedPreferences(
        "favorites_prefs",
        Context.MODE_PRIVATE
    )

    private val gson = Gson()

    private val key = "favorite_cats"

    fun getFavorites(): List<CatImage> {
        val json = prefs.getString(key, null) ?: return emptyList()
        val type = object : TypeToken<List<CatImage>>() {}.type
        return gson.fromJson(json, type)
    }

    fun addFavorite(cat: CatImage) {
        val current = getFavorites().toMutableList()

        // evita duplicados
        if (current.none { it.id == cat.id }) {
            current.add(cat)
            save(current)
        }
    }

    fun removeFavorite(catId: String) {
        val updated = getFavorites().filterNot { it.id == catId }
        save(updated)
    }

    private fun save(list: List<CatImage>) {
        prefs.edit()
            .putString(key, gson.toJson(list))
            .apply()
    }
}