package com.example.intervaltimer.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.intervaltimer.R
import com.example.intervaltimer.ui.components.CircularProgressIndicator
import com.example.intervaltimer.viewmodel.CurrentInterval
import com.example.intervaltimer.viewmodel.TimerState
import com.example.intervaltimer.viewmodel.TimerViewModel

@Composable
fun TimerScreen(
    viewModel: TimerViewModel,
    onBackClick: () -> Unit
) {
    val timerState = viewModel.timerState.value
    val currentInterval = viewModel.currentInterval.value
    val currentCycle = viewModel.currentCycle.value
    val progress = viewModel.progress.value
    val displayTimeMs = viewModel.displayTimeMs.value
    val totalCycles = viewModel.getTotalCycles()
    
    // Animate progress
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 50),
        label = "timer_progress"
    )
    
    // Format time as MM:SS
    val totalSeconds = displayTimeMs / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    val timeString = String.format("%02d:%02d", minutes, seconds)
    
    // Interval colors
    val intervalColor = when (currentInterval) {
        CurrentInterval.INTERVAL_1 -> Color(0xFF4CAF50) // Green
        CurrentInterval.INTERVAL_2 -> Color(0xFF2196F3) // Blue
    }
    
    // Interval name
    val intervalName = when (currentInterval) {
        CurrentInterval.INTERVAL_1 -> stringResource(R.string.interval_1)
        CurrentInterval.INTERVAL_2 -> stringResource(R.string.interval_2)
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top bar with back button and cycle info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back),
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
                
                Text(
                    text = stringResource(R.string.cycle_format, currentCycle, totalCycles),
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White
                    )
                )
                
                // Spacer for symmetry
                Spacer(modifier = Modifier.size(48.dp))
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Get settings
            val settings = viewModel.getSettings()
            
            // Circular Progress
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    progress = animatedProgress,
                    interval1Seconds = settings.interval1Seconds,
                    interval2Seconds = settings.interval2Seconds,
                    currentInterval = currentInterval,
                    modifier = Modifier.size(320.dp)
                )
                
                // Center content
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Timer display
                    Text(
                        text = timeString,
                        style = TextStyle(
                            fontSize = 64.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Current interval name
                    Text(
                        text = intervalName,
                        style = TextStyle(
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium,
                            color = intervalColor
                        )
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Control buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Pause/Resume Button
                Button(
                    onClick = {
                        when (timerState) {
                            TimerState.RUNNING -> viewModel.pauseTimer()
                            TimerState.PAUSED, TimerState.IDLE -> viewModel.resumeTimer()
                            else -> {}
                        }
                    },
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF333333)
                    )
                ) {
                    Icon(
                        imageVector = when (timerState) {
                            TimerState.RUNNING -> Icons.Default.Pause
                            else -> Icons.Default.PlayArrow
                        },
                        contentDescription = if (timerState == TimerState.RUNNING) {
                            stringResource(R.string.pause)
                        } else {
                            stringResource(R.string.resume)
                        },
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
                
                // Reset Button
                Button(
                    onClick = { viewModel.resetTimer() },
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF333333)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = stringResource(R.string.reset),
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
