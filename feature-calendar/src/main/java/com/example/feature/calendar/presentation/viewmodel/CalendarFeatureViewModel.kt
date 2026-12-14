package com.example.feature.calendar.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.feature.calendar.presentation.intent.CalendarFeatureIntent
import com.example.feature.calendar.presentation.state.CalendarFeatureState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalendarFeatureViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CalendarFeatureState())
    val uiState: StateFlow<CalendarFeatureState> = _uiState.asStateFlow()

    fun onIntent(intent: CalendarFeatureIntent) {
        when (intent) {
            is CalendarFeatureIntent.SelectTab -> {
                _uiState.update { it.copy(selectedTab = intent.tab) }
            }
            is CalendarFeatureIntent.SelectSingleDate -> {
                _uiState.update { it.copy(singleSelectedDate = intent.date) }
            }
            is CalendarFeatureIntent.ChangeSingleMonth -> {
                _uiState.update { it.copy(singleVisibleMonth = intent.month) }
            }
            is CalendarFeatureIntent.SelectRangeDates -> {
                _uiState.update { it.copy(rangeStartDate = intent.start, rangeEndDate = intent.end) }
            }
            is CalendarFeatureIntent.ChangeRangeMonth -> {
                _uiState.update { it.copy(rangeVisibleMonth = intent.month) }
            }
        }
    }
}
