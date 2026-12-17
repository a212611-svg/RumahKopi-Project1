package com.example.a212611_dr_norizal_project1.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.shadow
import com.example.a212611_dr_norizal_project1.Navigation.BottomNavigationBar
import com.example.a212611_dr_norizal_project1.ViewModel.ReviewViewModel
import com.example.a212611_dr_norizal_project1.data.Screen
import com.example.a212611_dr_norizal_project1.ViewModel.UserViewModel

@Composable
fun AccountScreen(
    navController: NavController,
    viewModel: UserViewModel,
    reviewViewModel: ReviewViewModel
) {

    val reviews by reviewViewModel.reviews.collectAsState()
    val latestReview = reviews.lastOrNull()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {

            Spacer(
                modifier = Modifier.height(25.dp)
            )


            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "👤 My Profile",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "⚙️",
                    fontSize = 24.sp,
                    modifier = Modifier.clickable {
                        navController.navigate(Screen.Settings.route)
                    }
                )

                Spacer(
                    modifier = Modifier.width(20.dp)
                )

                Text(
                    text = "🔔",
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        navController.navigate(Screen.Notification.route)
                    }
                )
            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.profile1),
                    contentDescription = "Profile Picture",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(200.dp)
                        .shadow(
                            elevation = 15.dp,
                            shape = CircleShape
                        )
                        .border(
                            5.dp,
                            MaterialTheme.colorScheme.primary,
                            CircleShape
                        )
                        .padding(3.dp)
                        .clip(CircleShape)
                )


                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text = viewModel.userInfo.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = viewModel.userInfo.membership
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor =
                        MaterialTheme.colorScheme.primaryContainer
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = viewModel.userInfo.membership,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "8 more points to level up!"
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    LinearProgressIndicator(
                        progress = { 0.2f },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "2 / 10"
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "View Rewards >",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {
                            navController.navigate(Screen.Rewards.route)
                        }

                    )
                }
            }

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            Text(
                text = "MY ACCOUNT",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement =
                        Arrangement.SpaceEvenly
                ) {

                    AccountStat(
                        icon = "💰",
                        value = String.format(
                            "%.2f",
                            viewModel.userInfo.balance
                        ),
                        label = "WALLET"
                    )

                    AccountStat(
                        icon = "⭐",
                        value =
                            viewModel.userInfo.points.toString(),
                        label = "POINTS"
                    )

                    AccountStat(
                        icon = "🎁",
                        value = viewModel.voucherCount.toString(),
                        label = "VOUCHER"
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(25.dp)
            )
        if(latestReview == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            text = "Customer Review",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )

                        Text(
                            text = "Share your coffee experience with us"
                        )
                    }

                    Text(
                        text = "✍️",
                        fontSize = 28.sp,
                        modifier = Modifier.clickable {
                            navController.navigate(Screen.Review.route)
                        }
                    )
                }
            }
        }


            if (latestReview != null) {

                Text(
                    text = "MY REVIEW",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            MaterialTheme.colorScheme.primaryContainer
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Rating: ${latestReview.rating} ⭐",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = latestReview.reviewText,
                            fontSize = 18.sp
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

        }



        BottomNavigationBar(
            navController = navController,
            currentScreen = Screen.Account.route
        )
    }
}

@Composable
fun AccountStat(
    icon: String,
    value: String,
    label: String
) {

    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = icon,
            fontSize = 26.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = label,
            fontSize = 12.sp
        )
    }
}

