package com.example.dogbreedsgallery.ui.viewmodel

import com.example.dogbreedsgallery.data.local.BreedEntity

data class BreedUiState(
    val breeds: List<BreedEntity> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)