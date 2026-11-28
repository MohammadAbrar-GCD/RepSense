package com.example.repsense

import android.text.Layout
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable //The settings page
fun SettingsScreen(navController: NavController){

    //stores daily rep goal
    var goal by rememberSaveable {mutableStateOf("60") }
    //stores the selected countdown duration
    var countdown by rememberSaveable {mutableStateOf(3)}
    //list of options for the countdown duration
    val countdowns = listOf(3,5,10)
    //Tracts if vibration is enabled
    var vibrate by rememberSaveable{mutableStateOf(true)}
    //Tracks if the screen is awake during workouts
    var keepAwake by rememberSaveable {mutableStateOf(true)}

    //vertical layout for Settings page
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),

    ) {//Screen heading
        Text(
            "Settings",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        //Workout title
        Text("Workout",
            fontWeight = FontWeight.Bold
        )

        //Cards that holds workout preferences
        Card(modifier = Modifier.fillMaxWidth()){
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Daily goal (reps)")
                //holds daily goal settings
                TextField(
                    value = goal,
                    onValueChange = { goal = it},
                    singleLine = true,
                    modifier = Modifier.width(100.dp)
                )
            }
        }

        //card holding the countdown timer options
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Countdown before start")
                //row of choices for countdown
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    //Creates a button for each countdown option
                    for(option in countdowns){
                        Button(
                            modifier = Modifier.weight(1f),
                            onClick = { countdown = option},
                            //Highlights selected button for countdowns
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (countdown == option) MaterialTheme.colorScheme.primary
                                                else MaterialTheme.colorScheme.background,
                                contentColor = if (countdown == option) Color.White
                                                else MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text("${option}s")
                        }
                    }
                }
            }
        }

        //Title = feedback
        Text("Feedback", fontWeight = FontWeight.Bold)

        //Card for toggleable vibration feedback
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Vibrate on each rep")
                Switch(
                    checked = vibrate,
                    onCheckedChange = { vibrate = it}
                    )
            }
        }
        //Card for the ability to keep teh scnreen awake
        Card(modifier = Modifier.fillMaxWidth()){
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Keep screen awake")
                Switch(checked = keepAwake,
                    onCheckedChange = { keepAwake = it}
                )
            }
        }

    }

}


