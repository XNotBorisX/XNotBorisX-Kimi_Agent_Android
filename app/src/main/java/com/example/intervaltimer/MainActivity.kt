package com.example.intervaltimer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.intervaltimer.data.TimerSettings
import com.example.intervaltimer.ui.screens.SettingsScreen
import com.example.intervaltimer.ui.screens.TimerScreen
import com.example.intervaltimer.ui.theme.IntervalTimerTheme
import com.example.intervaltimer.viewmodel.TimerViewModel

class MainActivity : ComponentActivity() {
    
    private val timerViewModel: TimerViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            IntervalTimerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    IntervalTimerApp(timerViewModel = timerViewModel)
                }
            }
        }
    }
}

@Composable
fun IntervalTimerApp(
    navController: NavHostController = rememberNavController(),
    timerViewModel: TimerViewModel = viewModel()
) {
    val settings by timerViewModel.settingsFlow.collectAsState(initial = TimerSettings.DEFAULT)
    
    NavHost(
        navController = navController,
        startDestination = "settings"
    ) {
        composable("settings") {
            SettingsScreen(
                initialSettings = settings,
                onSettingsSaved = { newSettings ->
                    timerViewModel.updateSettings(newSettings)
                    navController.navigate("timer") {
                        popUpTo("settings") { inclusive = false }
                    }
                }
            )
        }
        
        composable("timer") {
            TimerScreen(
                viewModel = timerViewModel,
                onBackClick = {
                    timerViewModel.resetTimer()
                    navController.navigate("settings") {
                        popUpTo("timer") { inclusive = true }
                    }
                }
            )
        }
    }
}
