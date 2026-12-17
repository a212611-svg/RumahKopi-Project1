package com.example.a212611_dr_norizal_project1.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reviews")
data class ReviewEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val rating: Int,
    val reviewText: String
)