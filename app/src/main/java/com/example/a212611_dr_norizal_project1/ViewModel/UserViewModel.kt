package com.example.a212611_dr_norizal_project1.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a212611_dr_norizal_project1.data.UserInfo

class UserViewModel : ViewModel() {

    var userInfo by mutableStateOf(
        UserInfo(
            name = "Auni Azhar",
            membership = "Easy Goer",
            points = 250,
            balance = 1.00
        )
    )

    var checkedIn by mutableStateOf(false)

    var currentDay by mutableStateOf(0)

    var voucherCount by mutableStateOf(0)
        private set

    fun addPoints(amount: Int) {

        userInfo = userInfo.copy(
            points = userInfo.points + amount
        )
    }

    fun addBalance(amount: Double) {

        userInfo = userInfo.copy(
            balance = userInfo.balance + amount
        )
    }

    fun dailyCheckIn() {

        if (!checkedIn) {

            checkedIn = true

            currentDay = 1

            addPoints(1)
        }
    }

    fun claimReward(cost: Int) {

        if (userInfo.points >= cost) {

            userInfo = userInfo.copy(
                points = userInfo.points - cost
            )

            voucherCount++
        }
    }

    var reviewText by mutableStateOf("")
        private set

    var reviewRating by mutableStateOf(0)
        private set

    fun submitReview(
        rating: Int,
        review: String
    ) {
        reviewRating = rating
        reviewText = review
    }
}