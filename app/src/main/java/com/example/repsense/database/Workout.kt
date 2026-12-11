package com.example.repsense.database

//Holds data for one saved workout
data class Workout(
    val id: Int,
    val date: Long,
    val exercise: String,
    val reps: Int,
    val target: Int
)
