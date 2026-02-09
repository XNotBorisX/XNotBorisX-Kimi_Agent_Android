package com.example.intervaltimer.viewmodel

import android.app.Application
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.intervaltimer.data.SettingsDataStore
import com.example.intervaltimer.data.TimerSettings
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

enum class TimerState {
    IDLE, RUNNING, PAUSED, FINISHED
}

enum class CurrentInterval {
    INTERVAL_1, INTERVAL_2
}

class TimerViewModel(application: Application) : AndroidViewModel(application) {
    
    private val settingsDataStore = SettingsDataStore(application)
    val settingsFlow: Flow<TimerSettings> = settingsDataStore.settingsFlow
    
    // Timer settings
    private var _settings = TimerSettings.DEFAULT
    
    // Timer state
    private val _timerState = mutableStateOf(TimerState.IDLE)
    val timerState: State<TimerState> = _timerState
    
    // Current interval
    private val _currentInterval = mutableStateOf(CurrentInterval.INTERVAL_1)
    val currentInterval: State<CurrentInterval> = _currentInterval
    
    // Current cycle
    private val _currentCycle = mutableIntStateOf(1)
    val currentCycle: State<Int> = _currentCycle
    
    // Elapsed time in milliseconds for current interval
    private val _elapsedTimeMs = mutableLongStateOf(0L)
    val elapsedTimeMs: State<Long> = _elapsedTimeMs
    
    // Progress (0.0 to 1.0)
    private val _progress = mutableFloatStateOf(0f)
    val progress: State<Float> = _progress
    
    // Total elapsed time for display
    private val _displayTimeMs = mutableLongStateOf(0L)
    val displayTimeMs: State<Long> = _displayTimeMs
    
    private var timerJob: Job? = null
    
    init {
        viewModelScope.launch {
            settingsFlow.collect { settings ->
                _settings = settings
            }
        }
    }
    
    fun getSettings(): TimerSettings = _settings
    
    fun updateSettings(settings: TimerSettings) {
        _settings = settings
        viewModelScope.launch {
            settingsDataStore.saveSettings(settings)
        }
    }
    
    fun startTimer() {
        if (_timerState.value == TimerState.RUNNING) return
        
        _timerState.value = TimerState.RUNNING
        timerJob = viewModelScope.launch {
            val intervalDurationMs = when (_currentInterval.value) {
                CurrentInterval.INTERVAL_1 -> _settings.interval1Seconds * 1000L
                CurrentInterval.INTERVAL_2 -> _settings.interval2Seconds * 1000L
            }
            
            while (_timerState.value == TimerState.RUNNING) {
                delay(16) // ~60fps
                
                _elapsedTimeMs.longValue += 16
                _displayTimeMs.longValue += 16
                
                // Calculate progress for current interval
                val currentProgress = _elapsedTimeMs.longValue.toFloat() / intervalDurationMs.toFloat()
                _progress.floatValue = currentProgress.coerceIn(0f, 1f)
                
                // Check if interval is complete
                if (_elapsedTimeMs.longValue >= intervalDurationMs) {
                    switchInterval()
                }
            }
        }
    }
    
    private fun switchInterval() {
        _elapsedTimeMs.longValue = 0L
        _progress.floatValue = 0f
        
        when (_currentInterval.value) {
            CurrentInterval.INTERVAL_1 -> {
                _currentInterval.value = CurrentInterval.INTERVAL_2
            }
            CurrentInterval.INTERVAL_2 -> {
                // Check if all cycles are complete
                if (_currentCycle.intValue >= _settings.cycleCount) {
                    _timerState.value = TimerState.FINISHED
                    timerJob?.cancel()
                    return
                }
                _currentCycle.intValue += 1
                _currentInterval.value = CurrentInterval.INTERVAL_1
            }
        }
    }
    
    fun pauseTimer() {
        _timerState.value = TimerState.PAUSED
        timerJob?.cancel()
    }
    
    fun resumeTimer() {
        startTimer()
    }
    
    fun resetTimer() {
        timerJob?.cancel()
        _timerState.value = TimerState.IDLE
        _currentInterval.value = CurrentInterval.INTERVAL_1
        _currentCycle.intValue = 1
        _elapsedTimeMs.longValue = 0L
        _displayTimeMs.longValue = 0L
        _progress.floatValue = 0f
    }
    
    fun getIntervalDurationSeconds(): Int {
        return when (_currentInterval.value) {
            CurrentInterval.INTERVAL_1 -> _settings.interval1Seconds
            CurrentInterval.INTERVAL_2 -> _settings.interval2Seconds
        }
    }
    
    fun getTotalCycles(): Int = _settings.cycleCount
    
    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
