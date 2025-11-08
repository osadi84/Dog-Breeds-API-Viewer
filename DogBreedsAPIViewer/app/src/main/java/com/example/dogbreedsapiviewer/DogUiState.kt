package com.example.dogbreedsapiviewer

data class DogUiState(
    val images: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
