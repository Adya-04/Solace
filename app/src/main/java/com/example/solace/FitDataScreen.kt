package com.example.solace

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FitDataScreen() {
    val steps by FitDataScreen.steps
    val heartRate by FitDataScreen.heartRate

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Steps: $steps")
        Text(text = "Heart Rate: $heartRate BPM")
    }
}

object FitDataScreen {
    val steps = mutableStateOf(0)
    val heartRate = mutableStateOf(0.0)
}
