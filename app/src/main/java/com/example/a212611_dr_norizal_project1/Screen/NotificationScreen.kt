package com.example.a212611_dr_norizal_project1.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class NotificationItem(
    val title: String,
    val message: String
)

@Composable
fun NotificationScreen(
    navController: NavController
) {

    val notifications = listOf(

        NotificationItem(
            "☕ Promotion",
            "Buy 1 Free 1 Coffee available today."
        ),

        NotificationItem(
            "⭐ Rewards",
            "Daily check-in available now."
        ),

        NotificationItem(
            "🎁 Voucher",
            "You have earned a RM10 voucher."
        ),

        NotificationItem(
            "✅ Membership",
            "Your Gold Membership is active."
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = {
                        navController.navigateUp()
                    }
                ) {
                    Text(
                        text = "←",
                        fontSize = 50.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.offset(y = (10).dp)
                    )
                }


                Text(
                    text = "🔔 Notifications",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.offset(y = (20).dp)
                )
            }
        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(notifications) { notification ->

                NotificationCard(notification)
            }
        }
    }
}

@Composable
fun NotificationCard(
    notification: NotificationItem
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.primaryContainer
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = notification.title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = notification.message
            )
        }
    }
}