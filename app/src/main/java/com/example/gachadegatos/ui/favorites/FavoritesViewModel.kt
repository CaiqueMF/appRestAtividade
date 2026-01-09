package com.example.gachadegatos.ui.favorites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.gachadegatos.data.model.CatImage
import com.example.gachadegatos.repository.CatRepository

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CatRepository(application)

    fun getFavorites(): List<CatImage> {
        return repository.getFavorites()
    }
}
