package com.example.dogbreedsgallery.data.remote

class RemoteDataSource(
    private val dogApi: DogApi
) {

    suspend fun getBreeds(): List<BreedDto> {
        return dogApi.getBreeds()
    }

    suspend fun getBreedImages(
        breedId: Int
    ): List<DogImageDto> {
        return dogApi.getBreedImages(breedId)
    }

    suspend fun getImageById(
        imageId: String
    ): DogImageDto {
        return dogApi.getImageById(imageId)
    }
}