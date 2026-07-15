package com.example.caloriecounter.ui

import androidx.lifecycle.*
import com.example.caloriecounter.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate

class CalorieViewModel(private val repository: CalorieRepository) : ViewModel() {

    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate: StateFlow<LocalDate> = _selectedDate.asStateFlow()

    val mealsForSelectedDate: Flow<List<MealEntry>> = _selectedDate.flatMapLatest { date ->
        repository.getMealsForDate(date)
    }

    val dailyCalories: Flow<Int> = mealsForSelectedDate.map { meals ->
        meals.sumOf { it.calories }
    }

    val weightForSelectedDate: Flow<WeightEntry?> = _selectedDate.flatMapLatest { date ->
        flow { emit(repository.getWeightForDate(date)) }
    }

    val allWeights: Flow<List<WeightEntry>> = repository.allWeights
    val allMeals: Flow<List<MealEntry>> = repository.allMeals
    val userProfile: StateFlow<UserProfile> = repository.userProfile
        .filterNotNull()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProfile())

    fun setSelectedDate(date: LocalDate) {
        _selectedDate.value = date
    }

    fun addMeal(mealType: MealType, calories: Int) {
        viewModelScope.launch {
            repository.insertMeal(MealEntry(date = _selectedDate.value, mealType = mealType, calories = calories))
        }
    }

    fun updateMeal(meal: MealEntry) {
        viewModelScope.launch {
            repository.updateMeal(meal)
        }
    }

    fun deleteMeal(meal: MealEntry) {
        viewModelScope.launch {
            repository.deleteMeal(meal)
        }
    }

    fun setWeight(weight: Double, unit: WeightUnit) {
        viewModelScope.launch {
            repository.insertWeight(WeightEntry(date = _selectedDate.value, weight = weight, unit = unit))
            // Trigger refresh of weight for selected date
            _selectedDate.value = _selectedDate.value 
        }
    }

    fun updateProfile(targetCalories: Int, height: Double, startingWeight: Double, weightUnit: WeightUnit) {
        viewModelScope.launch {
            repository.updateProfile(UserProfile(targetCalories = targetCalories, height = height, startingWeight = startingWeight, weightUnit = weightUnit))
        }
    }
}

class CalorieViewModelFactory(private val repository: CalorieRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CalorieViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CalorieViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
