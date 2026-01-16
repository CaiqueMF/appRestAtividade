package com.example.gachadegatos.ui.random
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gachadegatos.data.model.CatImage
import com.example.gachadegatos.repository.CatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers

class RandomCatViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CatRepository(application)

    private val _cat = MutableStateFlow<CatImage?>(null)
    val cat: StateFlow<CatImage?> = _cat

    fun loadRandomCat() {
        viewModelScope.launch {
            _cat.value = repository.getRandomCat()
        }
    }

    fun favoriteCurrentCat() {
        _cat.value?.let { cat ->
            viewModelScope.launch(Dispatchers.IO) {
                repository.addFavorite(cat)
            }
        }
    }
}