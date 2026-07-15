package com.example.caloriecounter

import android.app.Application
import com.example.caloriecounter.data.AppDatabase
import com.example.caloriecounter.data.CalorieRepository

class CalorieApp : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { CalorieRepository(database.calorieDao()) }
}
