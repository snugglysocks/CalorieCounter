package com.example.caloriecounter.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

enum class WeightUnit { LBS, KG }

@Entity(tableName = "weight_entries")
data class WeightEntry(
    @PrimaryKey val date: LocalDate,
    val weight: Double,
    val unit: WeightUnit
)
