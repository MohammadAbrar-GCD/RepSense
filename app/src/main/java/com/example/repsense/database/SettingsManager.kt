package com.example.repsense.database

import android.content.Context
import android.content.SharedPreferences

class SettingsManager(context: Context){

    //Private preferences file stores setting values
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("preferences", Context.MODE_PRIVATE)

    //Saves a string setting under  given key
    fun saveData(key: String, value: String) {
        val editor = sharedPreferences.edit()
        editor.putString(key, value)
        editor.apply()
    }

    // Reads a saved string setting, returns default if not found
    fun getData(key: String, defaultValue: String): String {
        return sharedPreferences.getString(key, defaultValue) ?: defaultValue
    }

}
