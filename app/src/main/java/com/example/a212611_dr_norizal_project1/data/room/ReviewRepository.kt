package com.example.a212611_dr_norizal_project1.data.room

import kotlinx.coroutines.flow.Flow

class ReviewRepository(private val dao: ReviewDao) {

    val reviews: Flow<List<ReviewEntity>> = dao.getAll()

    suspend fun insert(review: ReviewEntity) {
        dao.insert(review)
    }

    suspend fun delete(review: ReviewEntity) {
        dao.delete(review)
    }
}