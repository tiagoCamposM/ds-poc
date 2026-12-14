package com.example.feature.calendar.presentation.state

import java.time.LocalDate
import java.time.YearMonth

data class CalendarFeatureState(
    val selectedTab: Int = 0, // 0 = Single, 1 = Range
    val singleSelectedDate: LocalDate? = LocalDate.now(),
    val singleVisibleMonth: YearMonth = YearMonth.now(),
    val rangeStartDate: LocalDate? = LocalDate.now(),
    val rangeEndDate: LocalDate? = LocalDate.now().plusDays(5),
    val rangeVisibleMonth: YearMonth = YearMonth.now(),
)
