package com.example.repsense.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.repsense.screens.HistoryScreen
import com.example.repsense.screens.HomeScreen
import com.example.repsense.screens.ProgressScreen
import com.example.repsense.R
import com.example.repsense.screens.SettingsScreen

@Composable
fun NavigationScreen() { // functions lets you navigate to other screens
    val navController = rememberNavController()//remembers what screen you are in

    Scaffold(bottomBar = {
        BottomAppBar {

            //Naviation using icons evenly spaced out
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                //Home icon
                IconButton(onClick = { navController.navigate("home") }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_home),
                        contentDescription = "Home",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                //History Icon
                IconButton(onClick = { navController.navigate("history") }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_history),
                        contentDescription = "History",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                //Progress icon
                IconButton(onClick = { navController.navigate("progress") }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_progress),
                        contentDescription = "Progress",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                //Settings
                IconButton(onClick = { navController.navigate("settings") }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_settings),
                        contentDescription = "Settings",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

            }
        }
    }) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(navController)
            }
            composable("progress") {
                ProgressScreen(navController)
            }
            composable("settings") {
                SettingsScreen(navController)
            }
            composable("history") {
                HistoryScreen(navController)
            }
        }
    }
}