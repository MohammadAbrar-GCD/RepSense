package com.example.repsense.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.repsense.database.SettingsManager

@Composable //The settings page
fun SettingsScreen(navController: NavController){

    //Gets current Android context for accessing settings
    val context = LocalContext.current
    //Creates and remembers a SettingsManager instance
    val settings = remember { SettingsManager(context) }

    //stores daily rep goal
    var goal by rememberSaveable { mutableStateOf(settings.getData("goal", "60")) }
//stores the selected countdown duration
    var countdown by rememberSaveable { mutableStateOf(settings.getData("countdown", "3").toInt()) }
//list of options for the countdown duration
    val countdowns = listOf(3, 5, 10)
//Tracks if vibration is enabled
    var vibrate by rememberSaveable { mutableStateOf(settings.getData("vibrate", "true").toBoolean()) }
//Tracks if the screen is awake during workouts
    var keepAwake by rememberSaveable { mutableStateOf(settings.getData("keepAwake", "true").toBoolean()) }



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
                    onValueChange = { goal = it; settings.saveData("goal", it) },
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
                            onClick = { countdown = option; settings.saveData("countdown", option.toString())},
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
                    onCheckedChange = { vibrate = it; settings.saveData("vibrate", it.toString()) }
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
                    onCheckedChange = {  keepAwake = it; settings.saveData("keepAwake", it.toString()) }
                )
            }
        }

    }

}


