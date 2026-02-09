package com.example.intervaltimer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.intervaltimer.R
import com.example.intervaltimer.data.TimerSettings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    initialSettings: TimerSettings,
    onSettingsSaved: (TimerSettings) -> Unit
) {
    var interval1 by remember { mutableStateOf(initialSettings.interval1Seconds.toString()) }
    var interval2 by remember { mutableStateOf(initialSettings.interval2Seconds.toString()) }
    var cycleCount by remember { mutableStateOf(initialSettings.cycleCount.toString()) }
    
    // Instagram gradient background
    val instagramGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF833AB4), // Purple
            Color(0xFFC13584), // Pink-purple
            Color(0xFFE1306C), // Pink
            Color(0xFFFD1D1D), // Red-orange
            Color(0xFFF56040), // Orange
            Color(0xFFF77737), // Light orange
            Color(0xFFFCAF45)  // Yellow-orange
        )
    )
    
    // Button gradient
    val buttonGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFF833AB4),
            Color(0xFFE1306C),
            Color(0xFFF56040)
        )
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = instagramGradient)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Interval Timer",
                style = TextStyle(
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Interval 1 Input
            Text(
                text = stringResource(R.string.interval_1),
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFCCCCCC)
                ),
                modifier = Modifier.align(Alignment.Start)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = interval1,
                onValueChange = { 
                    if (it.isEmpty() || (it.toIntOrNull() != null && it.toInt() > 0)) {
                        interval1 = it
                    }
                },
                placeholder = { Text(stringResource(R.string.seconds_hint), color = Color(0xFF888888)) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                singleLine = true,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    containerColor = Color(0xFF1A1A1A),
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color(0xFF444444),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Interval 2 Input
            Text(
                text = stringResource(R.string.interval_2),
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFCCCCCC)
                ),
                modifier = Modifier.align(Alignment.Start)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = interval2,
                onValueChange = { 
                    if (it.isEmpty() || (it.toIntOrNull() != null && it.toInt() > 0)) {
                        interval2 = it
                    }
                },
                placeholder = { Text(stringResource(R.string.seconds_hint), color = Color(0xFF888888)) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                singleLine = true,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    containerColor = Color(0xFF1A1A1A),
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color(0xFF444444),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Cycle Count Input
            Text(
                text = stringResource(R.string.cycle_count),
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFCCCCCC)
                ),
                modifier = Modifier.align(Alignment.Start)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = cycleCount,
                onValueChange = { 
                    if (it.isEmpty() || (it.toIntOrNull() != null && it.toInt() > 0)) {
                        cycleCount = it
                    }
                },
                placeholder = { Text("5", color = Color(0xFF888888)) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                singleLine = true,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    containerColor = Color(0xFF1A1A1A),
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color(0xFF444444),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Enter Button with gradient
            Button(
                onClick = {
                    val settings = TimerSettings(
                        interval1Seconds = interval1.toIntOrNull() ?: TimerSettings.DEFAULT.interval1Seconds,
                        interval2Seconds = interval2.toIntOrNull() ?: TimerSettings.DEFAULT.interval2Seconds,
                        cycleCount = cycleCount.toIntOrNull() ?: TimerSettings.DEFAULT.cycleCount
                    )
                    onSettingsSaved(settings)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(brush = buttonGradient, shape = RoundedCornerShape(28.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.enter),
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
            }
        }
    }
}
