package com.example.dogbreedsgallery.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [BreedEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BreedDatabase : RoomDatabase() {

    abstract fun breedDao(): BreedDao

    companion object {

        @Volatile
        private var INSTANCE: BreedDatabase? = null

        fun getDatabase(context: Context): BreedDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE?.let { return@synchronized it }
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BreedDatabase::class.java,
                    "dog_breeds_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}