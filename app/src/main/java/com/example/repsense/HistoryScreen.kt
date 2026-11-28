package com.example.repsense

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

//Shows previous workouts
@Composable
fun HistoryScreen(navController: NavController){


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
        Spacer(modifier = Modifier.height(10.dp))

        //Sampple past workours paired with a date and workout details
        val sessions = listOf(
            Pair("Wed 4 Nov", "Push-ups · 3 sets · 50 reps"),
            Pair("Tue 3 Nov", "Push-ups · 3 sets · 55 reps"),
            Pair("Mon 2 Nov", "Push-ups · 3 sets · 54 reps")
        )

        //Displays each past workout inside its own card
        for(session in sessions){
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(session.first, fontWeight = FontWeight.Bold)
                    Text(session.second)
                }
            }
        }


    }


}


