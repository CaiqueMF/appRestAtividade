package com.example.gachadegatos.data.remote

import com.example.gachadegatos.data.model.CatImage
import retrofit2.http.GET

interface CatApiService {

    @GET("v1/images/search")
    suspend fun getRandomCat(): List<CatImage>
}