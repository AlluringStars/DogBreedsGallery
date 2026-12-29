package com.example.dogbreedsgallery.data.local

class LocalDataSource(
    private val breedDao: BreedDao
) {

    fun getAllBreeds() = breedDao.getAllBreeds()

    fun getFavorites() = breedDao.getFavorites()

    fun getBreedById(id: Int) = breedDao.getBreedById(id)

    suspend fun saveBreeds(breeds: List<BreedEntity>) {
        breedDao.saveBreeds(breeds)
    }

    suspend fun toggleFavorite(id: Int) {
        breedDao.toggleFavorite(id)
    }
}