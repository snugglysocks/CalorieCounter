package com.example.caloriecounter.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.caloriecounter.data.WeightEntry

@Composable
fun WeightGraphScreen(viewModel: CalorieViewModel) {
    val allWeights by viewModel.allWeights.collectAsState(initial = emptyList())

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Weight Progress", style = MaterialTheme.typography.headlineMedium)
        
        if (allWeights.size < 2) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("Add at least 2 weight entries to see progress.")
            }
        } else {
            WeightGraph(weights = allWeights)
        }
    }
}

@Composable
fun WeightGraph(weights: List<WeightEntry>) {
    val maxWeight = weights.maxOf { it.weight }
    val minWeight = weights.minOf { it.weight }
    val range = (maxWeight - minWeight).coerceAtLeast(1.0)
    
    val padding = 40.dp
    
    Canvas(modifier = Modifier.fillMaxWidth().height(300.dp).padding(padding)) {
        val width = size.width
        val height = size.height
        val stepX = width / (weights.size - 1)
        
        val path = Path()
        weights.forEachIndexed { index, entry ->
            val x = index * stepX
            val y = height - ((entry.weight - minWeight) / range * height).toFloat()
            
            if (index == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
            
            drawCircle(color = Color.Blue, radius = 4.dp.toPx(), center = Offset(x, y))
        }
        
        drawPath(path = path, color = Color.Blue, style = Stroke(width = 2.dp.toPx()))
    }
}
