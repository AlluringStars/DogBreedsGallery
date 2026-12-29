package com.example.dogbreedsgallery.data.repository

import com.example.dogbreedsgallery.data.local.BreedEntity
import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.remote.BreedDto
import com.example.dogbreedsgallery.data.remote.RemoteDataSource

class BreedRepository(
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource
) {

    fun getBreeds() = localDataSource.getAllBreeds()

    fun getFavorites() = localDataSource.getFavorites()

    fun getBreedById(id: Int) = localDataSource.getBreedById(id)

    suspend fun refreshBreeds() {
        val remoteBreeds = remoteDataSource.getBreeds()

        val entities = remoteBreeds.map { breed ->
            breed.toEntity()
        }

        localDataSource.saveBreeds(entities)
    }

    suspend fun toggleFavorite(id: Int) {
        localDataSource.toggleFavorite(id)
    }

    suspend fun getBreedImages(id: Int): List<String> {
        return remoteDataSource.getBreedImages(id)
            .mapNotNull { it.url }
            .distinct()
    }

    private fun BreedDto.toEntity(): BreedEntity {
        return BreedEntity(
            id = id,
            name = name,
            temperament = temperament.orEmpty(),
            origin = origin,
            lifeSpan = lifeSpan.orEmpty(),
            description = description ?: bredFor,
            imageUrl = image?.url
                ?: referenceImageId?.let {
                    "https://cdn2.thedogapi.com/images/$it.jpg"
                }.orEmpty(),
            isFavorite = false
        )
    }
}