package com.example.caloriecounter.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface CalorieDao {
    // Meal Entries
    @Query("SELECT * FROM meal_entries WHERE date = :date")
    fun getMealsForDate(date: LocalDate): Flow<List<MealEntry>>

    @Query("SELECT * FROM meal_entries ORDER BY date DESC")
    fun getAllMeals(): Flow<List<MealEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeal(meal: MealEntry)

    @Update
    suspend fun updateMeal(meal: MealEntry)

    @Delete
    suspend fun deleteMeal(meal: MealEntry)

    // Weight Entries
    @Query("SELECT * FROM weight_entries WHERE date = :date")
    suspend fun getWeightForDate(date: LocalDate): WeightEntry?

    @Query("SELECT * FROM weight_entries ORDER BY date ASC")
    fun getAllWeightEntries(): Flow<List<WeightEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeight(weight: WeightEntry)

    // User Profile
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun getUserProfile(): Flow<UserProfile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateProfile(profile: UserProfile)
}
