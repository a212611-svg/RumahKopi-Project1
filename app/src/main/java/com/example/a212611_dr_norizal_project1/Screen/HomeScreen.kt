package com.example.a212611_dr_norizal_project1.Screen


import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a212611_dr_norizal_project1.Navigation.BottomNavigationBar
import com.example.a212611_dr_norizal_project1.data.Screen
import com.example.a212611_dr_norizal_project1.ViewModel.UserViewModel

@Composable
fun HomeScreen(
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
        ) {

            Spacer(modifier = Modifier.height(50.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Good Afternoon, ${viewModel.userInfo.name}!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "🔔",
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        navController.navigate(Screen.Notification.route)
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                BalanceCard(viewModel)

                InfoCard(
                    title = "Membership",
                    value = viewModel.userInfo.membership
                )

                InfoCard(
                    title = "Points",
                    value = "${viewModel.userInfo.points} pts"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            ExpandableBannerCard()

            Spacer(modifier = Modifier.height(25.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "DELIVERY",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(
                            id = R.drawable.delivery3
                        ),
                        contentDescription = null,
                        modifier = Modifier.size(150.dp)
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "PICKUP",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(
                            id = R.drawable.pickup
                        ),
                        contentDescription = null,
                        modifier = Modifier.size(150.dp)
                    )
                }
            }
        }



        BottomNavigationBar(
            navController = navController,
            currentScreen = Screen.Home.route
        )
    }
}

    @Composable
    fun InfoCard(
        title: String,
        value: String
    ) {

        Card(
            modifier = Modifier
                .width(110.dp)
                .height(100.dp),
            shape = RoundedCornerShape(18.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {

            Column(
                modifier = Modifier.padding(10.dp)
            ) {

                Text(
                    text = title,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = value,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    @Composable
    fun ExpandableBannerCard() {

        var expanded by remember {
            mutableStateOf(false)
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .animateContentSize(),
            shape = RoundedCornerShape(25.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {

            Column {

                Image(
                    painter = painterResource(id = R.drawable.rumahkopib1f1),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(
                            if (expanded) 450.dp
                            else 290.dp
                        )
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = if (expanded) "Show Less ▲" else "Show More ▼",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .padding(12.dp)
                            .clickable {
                                expanded = !expanded
                            }
                    )
                }

                if (expanded) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "Today's Promotion",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "☕ Buy 1 Free 1 Coffee",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Terms & Conditions:",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = """
• Valid for one transaction only.
• Applicable to selected coffee beverages.
• Promotion is valid until 31 December 2026.
• Free item must be of equal or lower value.
• Cannot be combined with other promotions.
• Available while stocks last.
            """.trimIndent(),
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }

    @Composable
    fun BalanceCard(viewModel: UserViewModel) {

        var amount by remember { mutableStateOf("") }
        var showDialog by remember { mutableStateOf(false) }

        Card(
            modifier = Modifier
                .width(110.dp)
                .height(100.dp),
            shape = RoundedCornerShape(18.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {

                Text(
                    text = "Balance (RM)",
                    fontSize = 12.sp
                )

                Text(
                    text = "%.2f".format(viewModel.userInfo.balance),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                TextButton(
                    onClick = {
                        showDialog = true
                    }
                ) {
                    Text("+ Top Up")
                }
            }
        }

        if (showDialog) {

            AlertDialog(
                onDismissRequest = {
                    showDialog = false
                },

                title = {
                    Text("Top Up Balance")
                },

                text = {

                    Column {

                        Text(
                            text = "Current Balance: RM %.2f".format(viewModel.userInfo.balance)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = amount,
                            onValueChange = {
                                amount = it
                            },
                            label = {
                                Text("Enter Amount")
                            }
                        )
                    }
                },

                confirmButton = {

                    Button(
                        onClick = {

                            viewModel.addBalance(
                                amount.toDoubleOrNull() ?: 0.0
                            )

                            amount = ""
                            showDialog = false
                        }
                    ) {

                        Text("Add")
                    }
                },

                dismissButton = {

                    TextButton(
                        onClick = {
                            showDialog = false
                        }
                    ) {

                        Text("Cancel")
                    }
                }
            )
        }
    }

