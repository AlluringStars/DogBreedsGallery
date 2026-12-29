package com.example.dogbreedsgallery.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade

@Composable
fun BreedImage(
    imageUrl: String,
    description: String,
    modifier: Modifier = Modifier
) {
    var isLoading by remember(imageUrl) { mutableStateOf(true) }
    var isError by remember(imageUrl) { mutableStateOf(false) }

    Box(
        modifier = modifier
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center
    ) {

        if (imageUrl.isNotBlank()) {

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = description,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),

                onLoading = {
                    isLoading = true
                    isError = false
                },

                onSuccess = {
                    isLoading = false
                    isError = false
                },

                onError = {
                    isLoading = false
                    isError = true
                }
            )

            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        if (isError || imageUrl.isBlank()) {
            Text("🐾")
        }
    }
}