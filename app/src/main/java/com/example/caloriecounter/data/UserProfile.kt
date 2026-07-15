package com.example.caloriecounter.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1, // Only one profile row
    val targetCalories: Int = 2000,
    val height: Double = 0.0,
    val startingWeight: Double = 0.0,
    val weightUnit: WeightUnit = WeightUnit.KG
)
