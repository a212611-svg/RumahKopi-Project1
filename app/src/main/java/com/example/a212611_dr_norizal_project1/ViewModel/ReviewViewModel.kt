package com.example.a212611_dr_norizal_project1.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a212611_dr_norizal_project1.data.room.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ReviewViewModel(
    private val repository: ReviewRepository
) : ViewModel() {

    val reviews =
        repository.reviews
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    fun insertReview(
        rating: Int,
        reviewText: String
    ) {

        viewModelScope.launch {

            repository.insert(
                ReviewEntity(
                    rating = rating,
                    reviewText = reviewText
                )
            )
        }
    }
}