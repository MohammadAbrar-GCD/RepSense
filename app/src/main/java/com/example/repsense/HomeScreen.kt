package com.example.repsense

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable //The home where the user selects exercise
fun HomeScreen(navController: NavController){

    val context = LocalContext.current

    //stores the target reo count
    var target by rememberSaveable { mutableStateOf(20) }

    // Full screen allows everything to be in the middle of the screen
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)


    ) {
        //Display app name at home screen
        Text(text = "RepSense",
            fontSize =  36.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        //Card container for target rep goal
        Card(modifier = Modifier.fillMaxWidth()) {
            //
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text("Target reps")

                //Groups -,+ and target count together
                Row(verticalAlignment = Alignment.CenterVertically){
                    //Decrease target rep count by 5 but doesnt let it go below 5
                    Button(onClick = { if (target > 5) target = target - 5 }) {
                        Text("-")
                    }
                    Text("$target", modifier = Modifier.padding(horizontal = 12.dp))
                    //increse rep count by 5
                    Button(onClick = {target = target + 5}) {
                        Text("+")
                    }
                }
            }
        }

        //When u press start workout button it brings you to the workout activity screen
        Button(modifier = Modifier.fillMaxWidth(), onClick = {  val intent = Intent(context, WorkoutActivity::class.java)
            intent.putExtra("exercise", "Push-ups")
            intent.putExtra("target", target)
            context.startActivity(intent)
        }) {
            Text(text = "Start Workout") //button starts work
        }

    }


    }


