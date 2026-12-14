package com.example.feature.calendar.presentation.intent

import java.time.LocalDate
import java.time.YearMonth

sealed interface CalendarFeatureIntent {
    data class SelectTab(val tab: Int) : CalendarFeatureIntent
    data class SelectSingleDate(val date: LocalDate) : CalendarFeatureIntent
    data class ChangeSingleMonth(val month: YearMonth) : CalendarFeatureIntent
    data class SelectRangeDates(val start: LocalDate?, val end: LocalDate?) : CalendarFeatureIntent
    data class ChangeRangeMonth(val month: YearMonth) : CalendarFeatureIntent
}
