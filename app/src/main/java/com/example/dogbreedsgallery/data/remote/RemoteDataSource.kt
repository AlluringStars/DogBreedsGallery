package com.example.dogbreedsgallery.data.remote

class RemoteDataSource(
    private val dogApi: DogApi
) {

    suspend fun getBreeds(): List<BreedDto> {
        val result = mutableListOf<BreedDto>()
        val loadedIds = mutableSetOf<Int>()

        var page = 0

        while (true) {
            val breeds = dogApi.getBreeds(page = page)

            if (breeds.isEmpty()) break

            val newBreeds = breeds.filter {
                loadedIds.add(it.id)
            }

            if (newBreeds.isEmpty()) break

            result.addAll(newBreeds)
            page++
        }

        return result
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