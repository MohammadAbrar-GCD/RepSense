package com.example.repsense

import android.content.ContentValues

import android.content.Intent
import android.database.sqlite.SQLiteDatabase
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.repsense.database.DatabaseManager
import com.example.repsense.database.SettingsManager
import com.example.repsense.ui.theme.RepSenseTheme

class WorkoutActivity : ComponentActivity() { //separate screen when you press start workout

    var reps = mutableStateOf(0) // holds rep count
    var wasNear = false // tracks if object was close to sensor

    var isFlat = mutableStateOf(false) //tracks if the phone is flat

    private var vibrateOn = true // Tracks if the viberations is enabled during a workout

    private lateinit var sensorManager: SensorManager // provides access to the devices hardware sensore

    //set up and open the workouts database
    private lateinit var databaseManager: DatabaseManager

    //write new workout rows into the database
    private lateinit var database: SQLiteDatabase

    //handles sensore readings and updates rep progress
    private val sensorEventListener: SensorEventListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent?) {
            if (event?.sensor?.type == Sensor.TYPE_PROXIMITY) {
                //current measured distance from the proximity sensor
                val distance = event.values[0]

                if (distance < event.sensor.maximumRange) {
                    wasNear = true //chest is near
                } else if (wasNear && isFlat.value) { // chest went near then far
                    reps.value = reps.value + 1 //adds one rep to the rep count
                    vibrate()
                    wasNear = false
                }
            } else if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
                val z = event.values[2] // acceleration along the z axis
                isFlat.value = z > 9 //phone is flat when z accel is greater than 9
            }
        }

        //Prints the sensor accuracy when it changes
        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
            print(accuracy)
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //initialise the sensor when the actiity is created
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        //Creates the database helper and opens the database
        databaseManager = DatabaseManager(this, "repsense.db", null, 1)
        database = databaseManager.writableDatabase

        // Gets saved settings
        val settings = SettingsManager(this)

        // Checks if vibrate is turned on
        vibrateOn = settings.getData("vibrate", "true").toBoolean()

        // Keeps screen on if setting is enabled
        if (settings.getData("keepAwake", "true").toBoolean()) {
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }

        setContent {
            RepSenseTheme { //applies colours and fonts

                //reads data that comes from HomeScreen
                //val so data doesnt change
                val exercise = intent.getStringExtra("exercise")
                val target = intent.getIntExtra("target", 0)

                Surface( //Fills the screen with the theme's background color
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {


                    Column( //stacks all text centrically and vertically
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(
                            12.dp,
                            Alignment.CenterVertically
                        ),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        //shows exercise and targer reps text
                        Text("Exercise: $exercise")
                        Text("Target: $target reps")

                        //shows if the phone is flat
                        Text(
                            if (isFlat.value) "Phone flat: counting" else "Place phone flat",
                            //Turns pink when phon is not flat
                            color = if (isFlat.value) MaterialTheme.colorScheme.onBackground
                            else MaterialTheme.colorScheme.tertiary
                        )

                        //Calculars rep progress capped at 100%
                        val progress = (reps.value.toFloat() / target).coerceAtMost(
                            1f
                        )
                        //picks the main theme color
                        val ringColour = MaterialTheme.colorScheme.primary

                        //Stacks the progress ring and the rep text on top of each other
                        Box(contentAlignment = Alignment.Center) {
                            //Draw rep progress ring
                            Canvas(modifier = Modifier.size(220.dp)) {
                                //Light background circle
                                drawCircle(
                                    color = ringColour.copy(alpha = 0.2f),
                                    style = Stroke(width = 20.dp.toPx())
                                )
                                //Birght progress circle that fills up as reps go up
                                drawArc(
                                    color = ringColour,
                                    startAngle = -90f,
                                    sweepAngle = 360 * progress,
                                    useCenter = false,
                                    style = Stroke(
                                        width = 20.dp.toPx(),
                                        cap = StrokeCap.Round
                                    )
                                )
                            }
                            // Centers the rep number and targe inside the ring
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    "${reps.value}",
                                    fontSize = 72.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text("of $target reps")
                            }
                        }

                        //Numbers on screen
                        //Each cick of the button increase by 1
                        Button(onClick = { reps.value = reps.value + 1 }) {
                            Text("+1")
                        }

                        //Pressing finish button brings u back to home screen
                        Button(onClick = {
                            if (reps.value > 0) saveWorkout(exercise, target)
                            finish()
                        }) {
                            Text("Finish")
                        }

                        //Implicent intent clicking button brings u to a youtube video on how to do the exercise
                        Button(onClick = {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://www.youtube.com/watch?v=IODxDxX7oi4")
                            )
                            startActivity(intent)
                        }) {
                            Text("Watch form guide")
                        }
                    }
                }

            }
        }

        //Checks if sensor exists, then starts listening when screen is visibile


    }

    override fun onResume() {
        super.onResume()
        if (sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY) != null) {
            val proximity = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)
            sensorManager.registerListener(
                sensorEventListener,
                proximity,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
        // checks if accelerometer exists, then starts listening when screen is visibile
        if (sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) != null) {
            val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
            sensorManager.registerListener(
                sensorEventListener,
                accelerometer,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
    }

    //Stops listeninng when u leave the screen to save battery
    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(sensorEventListener)
    }

    //Saves the finished workout into the database
    private fun saveWorkout(exercise: String?, target: Int) {
        //Puts the workout details into a row to insert
        val row: ContentValues = ContentValues().apply {
            put("Date", System.currentTimeMillis())
            put("Exercise", exercise)
            put("Reps", reps.value)
            put("Target", target)
        }
        //Adds the row into the Workouts table
        database.insert("Workouts", null, row)
    }

    //Vibrates phone if vibrate is enabled
    private fun vibrate() {
        if (vibrateOn) {
            // gets the vibrate service
            val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
            // Uses the newer vibration method on Android
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(
                    VibrationEffect.createOneShot(
                        100,
                        VibrationEffect.DEFAULT_AMPLITUDE
                    )
                )
            } else {
                vibrator.vibrate(100)
            }
        }
    }

}


