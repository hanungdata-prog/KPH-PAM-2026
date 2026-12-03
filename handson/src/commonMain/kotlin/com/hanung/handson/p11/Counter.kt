package com.hanung.handson.p11

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class Counter {
    private val _value = MutableStateFlow(0)
    val value: StateFlow<Int> = _value.asStateFlow()

    fun increment() {
        _value.value += 1
    }

    fun decrement() {
        if (_value.value > 0) _value.value -= 1
    }

    fun reset() {
        _value.value = 0
    }
}
