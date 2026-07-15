package com.example.caloriecounter.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.caloriecounter.data.MealType
import com.example.caloriecounter.data.WeightUnit
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: CalorieViewModel) {
    val dailyCalories by viewModel.dailyCalories.collectAsState(initial = 0)
    val userProfile by viewModel.userProfile.collectAsState()
    val weightEntry by viewModel.weightForSelectedDate.collectAsState(initial = null)
    val selectedDate by viewModel.selectedDate.collectAsState()

    var calorieInput by remember { mutableStateOf("") }
    var mealType by remember { mutableStateOf(MealType.BREAKFAST) }
    var weightInput by remember { mutableStateOf("") }
    var showAboutDialog by remember { mutableStateOf(false) }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text("About Calorie Counter") },
            text = {
                Column {
                    Text("Version 1.0")
                    Text("A simple app to track your daily calorie intake and graph your weight.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Built by SnugglySocks.")
                }
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) { Text("OK") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Today's Calories", style = MaterialTheme.typography.headlineMedium)
        Text("$dailyCalories / ${userProfile.targetCalories}", style = MaterialTheme.typography.displayMedium)
        
        LinearProgressIndicator(
            progress = (dailyCalories.toFloat() / userProfile.targetCalories.toFloat()).coerceIn(0f, 1f),
            modifier = Modifier.fillMaxWidth().height(8.dp).padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Add Meal", style = MaterialTheme.typography.titleMedium)
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    MealType.values().forEach { type ->
                        FilterChip(
                            selected = mealType == type,
                            onClick = { mealType = type },
                            label = { Text(type.name.lowercase().capitalize()) }
                        )
                    }
                }

                OutlinedTextField(
                    value = calorieInput,
                    onValueChange = { if (it.all { char -> char.isDigit() }) calorieInput = it },
                    label = { Text("Calories") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        if (calorieInput.isNotEmpty()) {
                            viewModel.addMeal(mealType, calorieInput.toInt())
                            calorieInput = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Text("Add Entry")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Daily Weight", style = MaterialTheme.typography.titleMedium)
                
                weightEntry?.let {
                    Text("Today's weight: ${it.weight} ${it.unit}")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = weightInput,
                        onValueChange = { weightInput = it },
                        label = { Text("Weight") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        weightInput.toDoubleOrNull()?.let {
                            viewModel.setWeight(it, userProfile.weightUnit)
                            weightInput = ""
                        }
                    }) {
                        Text("Save")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { showAboutDialog = true }) {
            Text("About")
        }
    }
}

fun String.capitalize() = replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
