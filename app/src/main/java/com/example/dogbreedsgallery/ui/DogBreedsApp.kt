package com.example.dogbreedsgallery.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dogbreedsgallery.AppDependencies
import com.example.dogbreedsgallery.ui.viewmodel.BreedViewModel
import com.example.dogbreedsgallery.ui.viewmodel.BreedViewModelFactory
import androidx.compose.material3.CircularProgressIndicator
import com.example.dogbreedsgallery.ui.components.BreedCard
import androidx.compose.ui.unit.dp

@Composable
fun DogBreedsApp() {
    val context = LocalContext.current.applicationContext

    val factory = remember(context) {
        BreedViewModelFactory(
            AppDependencies.getRepository(context)
        )
    }

    val breedViewModel: BreedViewModel = viewModel(
        factory = factory
    )

    val uiState by breedViewModel.uiState
        .collectAsStateWithLifecycle()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }

                uiState.error != null && uiState.breeds.isEmpty() -> {
                    Text(
                        text = uiState.error.orEmpty(),
                        color = MaterialTheme.colorScheme.error
                    )
                }

                else -> {
                    val breed = uiState.breeds.firstOrNull()

                    if (breed != null) {
                        BreedCard(
                            breed = breed,
                            onClick = {},
                            modifier = Modifier.padding(16.dp)
                        )
                    } else {
                        Text("No breeds found")
                    }
                }
            }
        }
    }
}