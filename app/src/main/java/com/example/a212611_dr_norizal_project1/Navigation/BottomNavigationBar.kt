package com.example.a212611_dr_norizal_project1.Navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background
import androidx.compose.ui.text.font.FontWeight
import com.example.a212611_dr_norizal_project1.data.Screen

@Composable
fun BottomNavigationBar(
    navController: NavController,
    currentScreen: String
) {

    Column {

        HorizontalDivider()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {

            NavigationItem(
                icon = "🏠",
                label = "Home",
                selected = currentScreen == Screen.Home.route
            ) {
                navController.navigate(Screen.Home.route)
            }

            NavigationItem(
                icon = "☕",
                label = "Menu",
                selected = currentScreen == Screen.Menu.route
            ) {
                navController.navigate(Screen.Menu.route)
            }

            NavigationItem(
                icon = "⭐",
                label = "Rewards",
                selected = currentScreen == Screen.Rewards.route
            ) {
                navController.navigate(Screen.Rewards.route)
            }

            NavigationItem(
                icon = "👤",
                label = "Account",
                selected = currentScreen == Screen.Account.route
            ) {
                navController.navigate(Screen.Account.route)
            }
        }
    }
}

@Composable
fun NavigationItem(
    icon: String,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (selected)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    Color.Transparent
            )
            .clickable {
                onClick()
            }
            .padding(
                horizontal = 12.dp,
                vertical = 8.dp
            )
    ) {

        Text(
            text = icon,
            fontSize = 28.sp
        )

        Text(
            text = label,
            color =
                if (selected)
                    MaterialTheme.colorScheme.primary
                else
                    Color.Gray,
            fontWeight =
                if (selected)
                    FontWeight.Bold
                else
                    FontWeight.Normal
        )
    }
}