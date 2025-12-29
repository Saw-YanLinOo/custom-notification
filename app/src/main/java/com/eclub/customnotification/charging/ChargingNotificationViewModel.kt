package com.eclub.customnotification.charging

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Singleton to access from BroadcastReceiver
object ChargingState {
    private val _isCharging = MutableStateFlow(false)
    val isCharging: StateFlow<Boolean> = _isCharging.asStateFlow()

    fun stopCharging() {
        _isCharging.value = false
    }

    fun startCharging() {
        _isCharging.value = true
    }
}