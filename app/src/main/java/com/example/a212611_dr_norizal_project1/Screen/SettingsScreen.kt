package com.example.a212611_dr_norizal_project1.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a212611_dr_norizal_project1.Navigation.BottomNavigationBar
import com.example.a212611_dr_norizal_project1.data.Screen
import com.example.a212611_dr_norizal_project1.ViewModel.UserViewModel

@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: UserViewModel
) {

    var notifications by remember { mutableStateOf(true) }
    var darkMode by remember { mutableStateOf(false) }
    var locationEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "⚙️ Settings",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(25.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    SettingSwitchItem(
                        title = "Push Notifications",
                        description = "Receive promotions and updates",
                        checked = notifications,
                        onCheckedChange = {
                            notifications = it
                        }
                    )

                    HorizontalDivider()

                    SettingSwitchItem(
                        title = "Dark Mode",
                        description = "Enable dark theme",
                        checked = darkMode,
                        onCheckedChange = {
                            darkMode = it
                        }
                    )

                    HorizontalDivider()

                    SettingSwitchItem(
                        title = "Location Services",
                        description = "Find nearby branches",
                        checked = locationEnabled,
                        onCheckedChange = {
                            locationEnabled = it
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            var showEditDialog by remember {
                mutableStateOf(false)
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Profile Information",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("Name: ${viewModel.userInfo.name}")
                    Text("Membership: ${viewModel.userInfo.membership}")
                    Text("Points: ${viewModel.userInfo.points}")

                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = {
                            showEditDialog = true
                        }
                    ) {
                        Text("Edit Profile")
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Account Information",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text("Name: ${viewModel.userInfo.name}")
                    Text("Membership: ${viewModel.userInfo.membership}")
                    Text("Points: ${viewModel.userInfo.points}")
                    Text("Balance: RM %.2f".format(viewModel.userInfo.balance))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "About",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("Rumah Kopi App")
                    Text("Version 1.0")
                    Text("Developed using Jetpack Compose")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    // Logout action
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Log Out")
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        BottomNavigationBar(
            navController = navController,
            currentScreen = Screen.Settings.route
        )
    }
}

@Composable
fun SettingSwitchItem(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}