package com.example.dogbreedsgallery.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DogApi {

    @GET("breeds")
    suspend fun getBreeds(
        @Query("limit") limit: Int = 100,
        @Query("page") page: Int = 0,
        @Query("order") order: String = "ASC"
    ): List<BreedDto>

    @GET("images/search")
    suspend fun getBreedImages(
        @Query("breed_ids") breedId: Int,
        @Query("limit") limit: Int = 20
    ): List<DogImageDto>

    @GET("images/{id}")
    suspend fun getImageById(
        @Path("id") imageId: String
    ): DogImageDto
}