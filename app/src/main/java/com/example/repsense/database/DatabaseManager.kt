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

    // creates the Workouts table with id, date, exercise, reps, and target columns
    private val createCommand = "CREATE TABLE Workouts(Id INTEGER PRIMARY KEY AUTOINCREMENT, Date INTEGER, Exercise TEXT, Reps INTEGER, Target INTEGER)"
    // deletes the Workouts table
    private val dropCommand = "DROP TABLE Workouts"
}