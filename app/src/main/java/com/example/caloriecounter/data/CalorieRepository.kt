package com.example.caloriecounter.data

import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class CalorieRepository(private val calorieDao: CalorieDao) {
    val allMeals: Flow<List<MealEntry>> = calorieDao.getAllMeals()
    val allWeights: Flow<List<WeightEntry>> = calorieDao.getAllWeightEntries()
    val userProfile: Flow<UserProfile?> = calorieDao.getUserProfile()

    fun getMealsForDate(date: LocalDate): Flow<List<MealEntry>> = calorieDao.getMealsForDate(date)

    suspend fun insertMeal(meal: MealEntry) = calorieDao.insertMeal(meal)
    suspend fun updateMeal(meal: MealEntry) = calorieDao.updateMeal(meal)
    suspend fun deleteMeal(meal: MealEntry) = calorieDao.deleteMeal(meal)

    suspend fun getWeightForDate(date: LocalDate): WeightEntry? = calorieDao.getWeightForDate(date)
    suspend fun insertWeight(weight: WeightEntry) = calorieDao.insertWeight(weight)

    suspend fun updateProfile(profile: UserProfile) = calorieDao.updateProfile(profile)
}
