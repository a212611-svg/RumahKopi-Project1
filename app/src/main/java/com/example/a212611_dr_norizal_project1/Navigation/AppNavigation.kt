package com.example.a212611_dr_norizal_project1.Navigation

import com.example.a212611_dr_norizal_project1.Screen.CartScreen
import com.example.a212611_dr_norizal_project1.Screen.HomeScreen
import com.example.a212611_dr_norizal_project1.Screen.MenuScreen
import com.example.a212611_dr_norizal_project1.Screen.NotificationScreen
import com.example.a212611_dr_norizal_project1.Screen.ReviewScreen
import com.example.a212611_dr_norizal_project1.Screen.RewardsScreen
import com.example.a212611_dr_norizal_project1.Screen.SettingsScreen
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212611_dr_norizal_project1.Screen.AccountScreen
import com.example.a212611_dr_norizal_project1.data.Screen
import com.example.a212611_dr_norizal_project1.ViewModel.UserViewModel
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.a212611_dr_norizal_project1.ViewModel.ReviewViewModel
import com.example.a212611_dr_norizal_project1.ViewModel.ReviewViewModelFactory
import com.example.a212611_dr_norizal_project1.data.room.RumahKopiDatabase
import com.example.a212611_dr_norizal_project1.data.room.ReviewRepository
import com.example.a212611_dr_norizal_project1.ViewModel.CartViewModel
import com.example.a212611_dr_norizal_project1.ViewModel.CartViewModelFactory
import com.example.a212611_dr_norizal_project1.data.room.CartRepository

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val userViewModel: UserViewModel =
        viewModel()
    val context = LocalContext.current

    val reviewRepository = remember {
        ReviewRepository(RumahKopiDatabase.getDatabase(context).reviewDao())
    }

    val reviewViewModel: ReviewViewModel = viewModel(
        factory = ReviewViewModelFactory(reviewRepository)
    )

    val cartRepository = remember {
        CartRepository(RumahKopiDatabase.getDatabase(context).cartDao())
    }

    val cartViewModel: CartViewModel = viewModel(
        factory = CartViewModelFactory(cartRepository)
    )

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(
            Screen.Home.route
        ) {
            HomeScreen(
                navController,
                userViewModel
            )
        }

        composable(Screen.Menu.route) {
            MenuScreen(
                navController,
                userViewModel,
                cartViewModel
            )
        }

        composable(
            Screen.Rewards.route
        ) {
            RewardsScreen(
                navController,
                userViewModel
            )
        }

        composable(
            Screen.Account.route
        ) {
            AccountScreen(
                navController,
                userViewModel,
                reviewViewModel
            )
        }

        composable(Screen.Notification.route) {
            NotificationScreen(
                navController = navController
            )
        }

        composable(Screen.Settings.route) {

            SettingsScreen(
                navController = navController,
                viewModel = userViewModel
            )
        }

        composable(Screen.Cart.route) {
            CartScreen(
                navController = navController,
                cartViewModel = cartViewModel
            )
        }

        composable(Screen.Review.route) {
            ReviewScreen(
                navController = navController,
                viewModel = userViewModel,
                reviewViewModel = reviewViewModel
            )
        }
    }
}