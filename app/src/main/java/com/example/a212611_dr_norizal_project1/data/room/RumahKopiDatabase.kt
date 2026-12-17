package com.example.a212611_dr_norizal_project1.data.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ReviewEntity::class,
        CartEntity::class,

    ],
    version = 3,
    exportSchema = false
)
abstract class RumahKopiDatabase : RoomDatabase() {

    abstract fun reviewDao(): ReviewDao
    abstract fun cartDao(): CartDao



    companion object {
        @Volatile
        private var INSTANCE: RumahKopiDatabase? = null

        fun getDatabase(context: Context): RumahKopiDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    RumahKopiDatabase::class.java,
                    "review_database"
                )
                    .fallbackToDestructiveMigration(true)
                    .build().also { INSTANCE = it }
            }
        }
    }
}