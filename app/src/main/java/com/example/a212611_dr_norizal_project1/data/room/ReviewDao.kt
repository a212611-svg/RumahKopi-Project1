package com.example.a212611_dr_norizal_project1.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReviewDao {

    @Insert
    suspend fun insert(review: ReviewEntity)

    @Query("SELECT * FROM reviews ORDER BY id ASC")
    fun getAll(): Flow<List<ReviewEntity>>

    @Delete
    suspend fun delete(review: ReviewEntity)
}