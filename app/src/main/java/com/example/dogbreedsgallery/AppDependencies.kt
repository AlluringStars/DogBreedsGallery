package com.example.dogbreedsgallery

import android.content.Context
import com.example.dogbreedsgallery.data.local.BreedDatabase
import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.remote.DogApi
import com.example.dogbreedsgallery.data.remote.NetworkClient
import com.example.dogbreedsgallery.data.remote.RemoteDataSource
import com.example.dogbreedsgallery.data.repository.BreedRepository

object AppDependencies {

    @Volatile
    private var repository: BreedRepository? = null

    fun getRepository(context: Context): BreedRepository {

        return repository ?: synchronized(this) {

            repository ?: createRepository(context).also {
                repository = it
            }
        }
    }

    private fun createRepository(
        context: Context
    ): BreedRepository {

        val database = BreedDatabase.getDatabase(context)

        val localDataSource = LocalDataSource(
            database.breedDao()
        )

        val dogApi = NetworkClient.createRetrofit()
            .create(DogApi::class.java)

        val remoteDataSource = RemoteDataSource(dogApi)

        return BreedRepository(
            localDataSource = localDataSource,
            remoteDataSource = remoteDataSource
        )
    }
}