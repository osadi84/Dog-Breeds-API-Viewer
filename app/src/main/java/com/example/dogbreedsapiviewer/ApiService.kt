package com.example.dogbreedsapiviewer

import retrofit2.http.GET

interface ApiService {
    @GET("breeds/image/random/10")
    suspend fun getRandomDogs(): DogResponse
}
