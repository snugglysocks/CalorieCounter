package com.example.caloriecounter.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

enum class MealType { BREAKFAST, LUNCH, DINNER, SNACK }

@Entity(tableName = "meal_entries")
data class MealEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: LocalDate,
    val mealType: MealType,
    val calories: Int
)
