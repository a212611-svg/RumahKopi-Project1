package com.example.a212611_dr_norizal_project1

import com.example.a212611_dr_norizal_project1.Navigation.AppNavigation
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.a212611_dr_norizal_project1.ui.theme.Lab3Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContent {


            Lab3Theme {

                AppNavigation()

            }
        }
    }
}