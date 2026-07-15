package com.example.caloriecounter.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.caloriecounter.data.WeightUnit

@Composable
fun ProfileScreen(viewModel: CalorieViewModel) {
    val userProfile by viewModel.userProfile.collectAsState()

    var targetInput by remember(userProfile.targetCalories) { mutableStateOf(userProfile.targetCalories.toString()) }
    var heightInput by remember(userProfile.height) { mutableStateOf(userProfile.height.toString()) }
    var startingWeightInput by remember(userProfile.startingWeight) { mutableStateOf(userProfile.startingWeight.toString()) }
    var weightUnit by remember(userProfile.weightUnit) { mutableStateOf(userProfile.weightUnit) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Profile & Settings", style = MaterialTheme.typography.headlineMedium)
        
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = targetInput,
            onValueChange = { targetInput = it },
            label = { Text("Target Daily Calories") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = heightInput,
            onValueChange = { heightInput = it },
            label = { Text("Height (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = startingWeightInput,
            onValueChange = { startingWeightInput = it },
            label = { Text("Starting Weight") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Weight Unit")
            Row {
                FilterChip(
                    selected = weightUnit == WeightUnit.KG,
                    onClick = { weightUnit = WeightUnit.KG },
                    label = { Text("KG") }
                )
                Spacer(modifier = Modifier.width(8.dp))
                FilterChip(
                    selected = weightUnit == WeightUnit.LBS,
                    onClick = { weightUnit = WeightUnit.LBS },
                    label = { Text("LBS") }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.updateProfile(
                    targetCalories = targetInput.toIntOrNull() ?: 2000,
                    height = heightInput.toDoubleOrNull() ?: 0.0,
                    startingWeight = startingWeightInput.toDoubleOrNull() ?: 0.0,
                    weightUnit = weightUnit
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Profile")
        }
    }
}
