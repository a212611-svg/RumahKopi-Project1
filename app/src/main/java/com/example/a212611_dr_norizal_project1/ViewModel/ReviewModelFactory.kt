package com.example.a212611_dr_norizal_project1.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.a212611_dr_norizal_project1.data.room.*

class ReviewViewModelFactory(
    private val repository:
    ReviewRepository
)
    : ViewModelProvider.Factory {

    override fun <T : ViewModel>
            create(
        modelClass: Class<T>
    ): T {

        return ReviewViewModel(
            repository
        ) as T
    }
}