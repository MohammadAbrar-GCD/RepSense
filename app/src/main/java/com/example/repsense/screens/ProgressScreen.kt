package com.example.repsense.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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

@Composable //Shows progress such as reps
fun ProgressScreen(navController: NavController) {

    //Gets current Android context for database access
    val context = LocalContext.current

    //Loads saved workouts once and keeps them across recompositions
    val workouts = remember { DatabaseManager(context, "repsense.db", null, 1).getAllWorkouts() }

    //Timestamp for 7 days ago to filter this week's workouts
    val weekAgo = System.currentTimeMillis() - 7L * 24 * 60 * 60 * 1000

    //Total reps done in the last 7 days
    val repsThisWeek = workouts.filter { it.date >= weekAgo }.sumOf { it.reps }

   //Highest rep count in a single workout, or 0 if none exist
    val bestSet = workouts.maxOfOrNull { it.reps } ?: 0

    //Total number of saved workouts
    val totalWorkouts = workouts.size

    //Total reps across all saved workouts
    val totalReps = workouts.sumOf { it.reps }

    //Full screen allows everything to be in the middle of the screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),


        ) {
        //Title
        Text(
            text = "Progress", fontSize = 28.sp, fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        //First row of stat cards
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("$repsThisWeek", "Reps this week", Modifier.weight(1f))
            StatCard("$bestSet", "Best set", Modifier.weight(1f))
        }
        // Second row of stat cards
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("$totalWorkouts", "Workouts", Modifier.weight(1f))
            StatCard("$totalReps", "Total reps", Modifier.weight(1f))
        }

    }


}

@Composable //Reusable cards displaying a single stat value
fun StatCard(value: String, label: String, modifier: Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                value, fontSize = 32.sp, fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(label)
        }
    }
}


