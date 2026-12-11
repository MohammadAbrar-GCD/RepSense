package com.example.repsense.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.repsense.database.DatabaseManager
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

//Shows previous workouts
@Composable
fun HistoryScreen(navController: NavController){

    //Gets current Android context for database access
    val context = LocalContext.current
    //Loads saved workouts and keeps them across recompositions
    val workouts = remember { DatabaseManager(context, "repsense.db", null, 1).getAllWorkouts() }
    //Formats timestamps into a short day and date
    val dateFormat = SimpleDateFormat("EEE d MMM", Locale.getDefault())


    // Full screen allows everything to be in the middle of the screen
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),

    ) {
        Text(
            text = "History",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
            )

        //Shows message when there are no saved workouts
        if (workouts.isEmpty()) {
            Text("No workouts yet. Start one from Home!")
        }

        //Scrolls through saved workout cards
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(workouts) { workout ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(dateFormat.format(Date(workout.date)), fontWeight = FontWeight.Bold)
                        Text("${workout.exercise} · ${workout.reps} of ${workout.target} reps")
                    }
                }
            }
        }
    }
}


