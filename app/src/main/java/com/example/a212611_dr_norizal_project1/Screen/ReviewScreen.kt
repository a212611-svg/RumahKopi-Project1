package com.example.a212611_dr_norizal_project1.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a212611_dr_norizal_project1.ViewModel.UserViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.a212611_dr_norizal_project1.ViewModel.ReviewViewModel

@Composable
fun ReviewScreen(
    navController: NavController,
    viewModel: UserViewModel,
    reviewViewModel: ReviewViewModel
) {

    var rating by remember {
        mutableStateOf(0)
    }

    var review by remember {
        mutableStateOf("")
    }

    var submitted by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .background(
                    MaterialTheme.colorScheme.background
                )
                .padding(20.dp)
        ) {

            Spacer(
                modifier = Modifier.height(25.dp)
            )


                Text(
                    text = "⭐ Customer Review",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Rate Your Experience",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )

                    Spacer(
                        modifier = Modifier.height(15.dp)
                    )

                    Row {

                        for (i in 1..5) {

                            Text(
                                text =
                                    if (i <= rating)
                                        "⭐"
                                    else
                                        "☆",

                                fontSize = 36.sp,
                                modifier = Modifier
                                    .padding(end = 5.dp)
                                    .clickable {
                                        rating = i
                                    }
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    OutlinedTextField(
                        value = review,
                        onValueChange = {
                            review = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("Write your feedback")
                        },
                        minLines = 5
                    )

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    Button(
                        onClick = {
                            if (rating > 0 && review.isNotBlank()) {
                                reviewViewModel.insertReview(rating, review)
                                submitted = true
                                scope.launch {
                                    delay(850)
                                    navController.popBackStack()
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Submit Review")
                    }

                    if (submitted) {

                        Spacer(
                            modifier = Modifier.height(15.dp)
                        )

                        Text(
                            text =
                                "✅ Thank you for your feedback!",
                            color =
                                MaterialTheme.colorScheme.primary,
                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}