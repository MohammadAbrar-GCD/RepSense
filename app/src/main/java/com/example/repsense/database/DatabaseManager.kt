package com.example.repsense.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper


class DatabaseManager(context: Context, name: String,
                      factory: SQLiteDatabase.CursorFactory?, version: Int)
    : SQLiteOpenHelper(context, name, factory, version) {

    // Creates the Workouts table the first time the database is made
    override fun onCreate(p0: SQLiteDatabase?) {
        p0?.execSQL(createCommand)
    }

    // Deletes the old Workouts table and makes a fresh one when the database version goes up
    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0?.execSQL(dropCommand)
        p0?.execSQL(createCommand)
    }

    //Reads all saved workouts from the database
    fun getAllWorkouts(): List<Workout> {
        //Holds the list of workouts we read back
        val workouts = mutableListOf<Workout>()
        //Queries the Workouts table ordered by newest date first
        val cursor = readableDatabase.query(
            "Workouts",
            arrayOf("Id", "Date", "Exercise", "Reps", "Target"),
            null, null, null, null,
            "Date DESC"
        )
        // Loops through each row and turns it into a Workout object
        while (cursor.moveToNext()) {
            workouts.add(
                Workout(cursor.getInt(0), cursor.getLong(1), cursor.getString(2),
                    cursor.getInt(3), cursor.getInt(4))
            )
        }
        //Closes the cursor to free up database resources
        cursor.close()
        return workouts
    }

    // creates the Workouts table with id, date, exercise, reps, and target columns
    private val createCommand = "CREATE TABLE Workouts(Id INTEGER PRIMARY KEY AUTOINCREMENT, Date INTEGER, Exercise TEXT, Reps INTEGER, Target INTEGER)"
    // deletes the Workouts table
    private val dropCommand = "DROP TABLE Workouts"
}