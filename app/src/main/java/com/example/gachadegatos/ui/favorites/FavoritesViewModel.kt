package com.example.gachadegatos.ui.favorites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gachadegatos.data.model.CatImage
import com.example.gachadegatos.repository.CatRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CatRepository(application)

    private val _favorites = MutableStateFlow<List<CatImage>>(emptyList())
    val favorites: StateFlow<List<CatImage>> = _favorites

    fun loadFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.getFavorites()
            withContext(Dispatchers.Main) {
                _favorites.value = result
            }
        }
    }
}
