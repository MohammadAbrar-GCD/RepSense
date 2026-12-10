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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable //Shows progress such as reps
fun ProgressScreen(navController: NavController) {

    // Full screen allows everything to be in the middle of the screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),


        ) {
        //title
        Text(
            text = "Progress", fontSize = 28.sp, fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        //sample data for reps completed this week
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("159", "Reps this week", Modifier.weight(1f))
            StatCard("25", "Best set", Modifier.weight(1f))
        }
        // sample data for workout stats and streaks
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("3", "Workouts", Modifier.weight(1f))
            StatCard("3", "Day streak", Modifier.weight(1f))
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


