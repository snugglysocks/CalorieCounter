package com.example.caloriecounter.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.caloriecounter.data.MealEntry
import java.time.format.DateTimeFormatter

@Composable
fun HistoryScreen(viewModel: CalorieViewModel) {
    val allMeals by viewModel.allMeals.collectAsState(initial = emptyList())
    val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Meal History", style = MaterialTheme.typography.headlineMedium)
        
        LazyColumn {
            val groupedMeals = allMeals.groupBy { it.date }
            groupedMeals.forEach { (date, meals) ->
                item {
                    Text(
                        text = date.format(formatter),
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                items(meals) { meal ->
                    MealHistoryItem(meal, onEdit = { /* TODO */ }, onDelete = { viewModel.deleteMeal(meal) })
                }
                item {
                    Divider(modifier = Modifier.padding(vertical = 4.dp))
                    Text("Total: ${meals.sumOf { it.calories }} kcal", style = MaterialTheme.typography.bodyLarge)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun MealHistoryItem(meal: MealEntry, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(meal.mealType.name.lowercase().capitalize(), style = MaterialTheme.typography.titleMedium)
                Text("${meal.calories} kcal", style = MaterialTheme.typography.bodyMedium)
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = "Edit")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}
