package com.example.a212611_dr_norizal_project1.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartEntity)

    @Query("SELECT * FROM cart_items")
    fun getAll(): Flow<List<CartEntity>>

    @Query("SELECT * FROM cart_items WHERE name = :name LIMIT 1")
    suspend fun getByName(name: String): CartEntity?

    @Update
    suspend fun update(item: CartEntity)

    @Delete
    suspend fun delete(item: CartEntity)
}