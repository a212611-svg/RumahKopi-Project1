package com.example.a212611_dr_norizal_project1.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.border
import com.example.a212611_dr_norizal_project1.Navigation.BottomNavigationBar
import com.example.a212611_dr_norizal_project1.data.RewardItem
import com.example.a212611_dr_norizal_project1.data.Screen
import com.example.a212611_dr_norizal_project1.ViewModel.UserViewModel


@Composable
fun RewardsScreen(
    navController: NavController,
    viewModel: UserViewModel
) {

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

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "⭐ My Rewards",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(25.dp))

            DailySignInCard(viewModel)

            Spacer(modifier = Modifier.height(20.dp))



            Spacer(modifier = Modifier.height(25.dp))

            val rewards = listOf(

                RewardItem(
                    image = R.drawable.freeamericano,
                    title = "Free Americano",
                    cost = 100
                ),

                RewardItem(
                    image = R.drawable.b1f1latte,
                    title = "B1F1 Latte",
                    cost = 200
                ),

                RewardItem(
                    image = R.drawable.freecake,
                    title = "Cake Slice",
                    cost = 300
                ),

                RewardItem(
                    image = R.drawable.voucher10,
                    title = "RM10 Voucher",
                    cost = 500
                )
            )

            Text(
                text = "Available Rewards",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(650.dp),
                horizontalArrangement =
                    Arrangement.spacedBy(12.dp),
                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                items(rewards) { reward ->

                    RewardGridCard(
                        reward = reward,
                        viewModel = viewModel
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))


            Spacer(modifier = Modifier.height(20.dp))
        }

        BottomNavigationBar(
            navController = navController,
            currentScreen = Screen.Rewards.route
        )
    }
}

@Composable
fun DailySignInCard(
    viewModel: UserViewModel
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.primaryContainer
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = "Daily Check-In",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(330.dp),
                contentAlignment = Alignment.Center
            ) {



                // TOP
                Column(
                    modifier = Modifier.offset(y = (-140).dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    DayCircle(4, viewModel)
                }

// TOP LEFT + TOP RIGHT
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 40.dp)
                        .offset(y = (-90).dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    DayCircle(3, viewModel)
                    DayCircle(5, viewModel)
                }

// LEFT + RIGHT
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp)
                        .offset(y = (5).dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    DayCircle(2, viewModel)
                    DayCircle(6, viewModel)
                }

// BOTTOM LEFT + BOTTOM RIGHT
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 40.dp)
                        .offset(y = (90).dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    DayCircle(1, viewModel)
                    DayCircle(7, viewModel)
                }

                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Image(
                        painter = painterResource(
                            id = R.drawable.coffeecup4
                        ),
                        contentDescription = null,
                        modifier = Modifier
                            .size(170.dp)
                    )

                    Text(
                        text =
                            "${viewModel.userInfo.points}",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color =
                            MaterialTheme.colorScheme.primary
                    )

                    Spacer(
                        modifier = Modifier.height(15.dp)
                    )

                    Text(
                        text = "Current Points"
                    )
                }
            }

            Button(
                onClick = {
                    viewModel.dailyCheckIn()
                },
                enabled = !viewModel.checkedIn
            ) {

                Text(
                    text =
                        if (viewModel.checkedIn)
                            "Checked In ✓"
                        else
                            "Check In"
                )
            }
        }
    }
}

@Composable
fun RewardGridCard(
    reward: RewardItem,
    viewModel: UserViewModel
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {

            Image(
                painter = painterResource(
                    id = reward.image
                ),
                contentDescription = null,
                modifier = Modifier.size(120.dp)
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = reward.title,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Text(
                text = "${reward.cost} pts",
                color =
                    MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Button(
                onClick = {
                    viewModel.claimReward(
                        reward.cost
                    )
                },
                enabled =
                    viewModel.userInfo.points >= reward.cost
            ) {

                Text("Claim")
            }
        }
    }
}

@Composable
fun DayCircle(
    day: Int,
    viewModel: UserViewModel
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(50.dp)
                .border(
                    width = 2.dp,
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                )
                .background(
                    color =
                        if (day <= viewModel.currentDay)
                            MaterialTheme.colorScheme.primary
                        else
                            Color.White,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text =
                    if (day <= viewModel.currentDay)
                        "✓"
                    else
                        "+1",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = "Day $day",
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )
    }
}