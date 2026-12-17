package com.example.a212611_dr_norizal_project1.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a212611_dr_norizal_project1.data.CartItem
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.a212611_dr_norizal_project1.ViewModel.CartViewModel

@Composable
fun CartScreen(
    navController: NavController,
    cartViewModel: CartViewModel
) {

    val cartItems by cartViewModel.cartItems.collectAsState()
    val total by cartViewModel.cartTotal.collectAsState()
    val itemCount by cartViewModel.cartItemCount.collectAsState()


    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {

            Spacer(modifier = Modifier.height(25.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextButton(
                    onClick = {
                        navController.navigateUp()
                    }, shape = RoundedCornerShape(50)
                ) {
                    Text(text = "←",
                        fontSize = 50.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.offset(y = (-8).dp))
                }

                Text(
                    text = "🛒 My Cart",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

            }

            Spacer(modifier = Modifier.height(20.dp))

            if (cartItems.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "Your cart is empty ☕",
                        fontSize = 18.sp
                    )
                }
            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(cartItems) { cartItem ->

                        CartItemCard(
                            cartItem = cartItem,
                            onRemove = {
                                cartViewModel.removeFromCart(cartItem)
                            }
                        )
                    }

                    item {

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp)
                        ) {

                            Column(
                                modifier = Modifier.padding(20.dp)
                            ) {

                                Text(
                                    text = "Order Summary",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(
                                    modifier = Modifier.height(10.dp)
                                )

                                Text(
                                    text = "Items: $itemCount"
                                )

                                Text(
                                    text =
                                        "Total: RM %.2f".format(total),
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color =
                                        MaterialTheme.colorScheme.primary
                                )

                                Spacer(
                                    modifier = Modifier.height(15.dp)
                                )

                                Button(
                                    onClick = {
                                        // Checkout Logic
                                    },
                                    modifier =
                                        Modifier.fillMaxWidth()
                                ) {
                                    Text("Checkout")
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}

@Composable
fun CartItemCard(
    cartItem: CartItem,
    onRemove: () -> Unit
) {

    val menuItem = cartItem.menuItem

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.primaryContainer
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(
                    id = menuItem.imageRes
                ),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(80.dp)
            )

            Spacer(
                modifier = Modifier.width(12.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = menuItem.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Text(
                    text = menuItem.description
                )

                Text(
                    text = "Quantity: ${cartItem.quantity}",
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text =
                        "RM %.2f".format(
                            menuItem.price * cartItem.quantity
                        ),
                    fontWeight = FontWeight.Bold,
                    color =
                        MaterialTheme.colorScheme.primary
                )
            }

            TextButton(
                onClick = onRemove
            ) {
                Text("Remove")
            }
        }
    }
}