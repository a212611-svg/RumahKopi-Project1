package com.example.a212611_dr_norizal_project1.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import android.util.Log
import com.example.a212611_dr_norizal_project1.Navigation.BottomNavigationBar
import com.example.a212611_dr_norizal_project1.data.MenuItem
import com.example.a212611_dr_norizal_project1.R
import com.example.a212611_dr_norizal_project1.data.Screen
import com.example.a212611_dr_norizal_project1.ViewModel.UserViewModel
import androidx.compose.runtime.collectAsState
import com.example.a212611_dr_norizal_project1.ViewModel.CartViewModel


@Composable
fun MenuScreen(
    navController: NavController,
    viewModel: UserViewModel,
    cartViewModel: CartViewModel
) {
    val cartCount by cartViewModel.cartItemCount.collectAsState()
    Log.d("MENU", "MenuScreen recomposed")
    var searchText by remember {
        mutableStateOf("")
    }

    val menuList = remember {
        listOf(
            MenuItem(
                "Americano",
                "Rich espresso",
                8.90,
                R.drawable.americano1
            ),
            MenuItem(
                "Latte",
                "Creamy milk coffee",
                13.90,
                R.drawable.latte1
            ),
            MenuItem(
                "Cappuccino",
                "Milky foam coffee",
                12.90,
                R.drawable.cappuccino1
            ),
            MenuItem(
                "Mocha",
                "Chocolate coffee",
                14.90,
                R.drawable.mocha1
            ),
            MenuItem(
                "Caramel Macchiato",
                "Sweet caramel coffee",
                15.90,
                R.drawable.caramel1
            )
        )
    }

    val filteredList = remember(searchText) {
        menuList.filter {
            it.name.contains(searchText, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            Text(
                text = "☕ Coffee Menu",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            OutlinedTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Search Drinks")
                },
                singleLine = true
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Available Menu",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Button(
                    onClick = {
                        navController.navigate(Screen.Cart.route)
                    },
                    shape = RoundedCornerShape(50)
                ) {

                    BadgedBox(
                        badge = {
                            Badge {
                                Text(
                                    text = "$cartCount",
                                    fontSize = 20.sp
                                )
                            }
                        }
                    ) {

                        Text(
                            text = "🛒",
                            fontSize = 30.sp
                        )
                    }
                }
            }
        }


        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f).background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                bottom = 20.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(15.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {

            items(filteredList) { item ->

                MenuCard(
                    menuItem = item,
                    onAddClick = {
                        cartViewModel.addToCart(item)
                    }
                )
            }
        }

        BottomNavigationBar(
            navController = navController,
            currentScreen = Screen.Menu.route
        )
    }
}

@Composable
fun MenuCard(
    menuItem: MenuItem,
    onAddClick: () -> Unit
) {

    val interactionSource = remember {
        MutableInteractionSource()
    }

    val isPressed by interactionSource.collectIsPressedAsState()

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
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
            modifier = Modifier.padding(8.dp),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(
                    id = menuItem.imageRes
                ),
                contentDescription = menuItem.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = menuItem.name,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Text(
                text = menuItem.description,
                fontSize = 14.sp
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = "RM %.2f".format(menuItem.price),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Button(
                onClick = onAddClick,
                interactionSource = interactionSource,
                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        if (isPressed)
                            MaterialTheme.colorScheme.secondary
                        else
                            MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Add")
            }
        }
    }
}