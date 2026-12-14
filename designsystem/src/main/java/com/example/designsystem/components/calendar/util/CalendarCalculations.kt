package com.example.designsystem.components.calendar.util

import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.time.temporal.WeekFields
import java.util.Locale

data class DateRangeSelection(
    val startDate: LocalDate?,
    val endDate: LocalDate?,
)

fun getWeekdayLabels(locale: Locale): List<String> {
    val firstDayOfWeek = WeekFields.of(locale).firstDayOfWeek
    return (0 until 7).map { offset ->
        firstDayOfWeek.plus(offset.toLong())
            .getDisplayName(TextStyle.SHORT, locale)
            .take(3)
            .uppercase(locale)
    }
}

fun getMonthWeeks(yearMonth: YearMonth, locale: Locale): List<List<LocalDate?>> {
    val firstDayOfMonth = yearMonth.atDay(1)
    val daysInMonth = yearMonth.lengthOfMonth()
    val firstDayOfWeek = WeekFields.of(locale).firstDayOfWeek

    val dayOfWeekValue = firstDayOfMonth.dayOfWeek.value
    val firstDayOfWeekValue = firstDayOfWeek.value
    val leadingEmptyCells = (dayOfWeekValue - firstDayOfWeekValue + 7) % 7

    val days = mutableListOf<LocalDate?>()
    repeat(leadingEmptyCells) { days.add(null) }
    for (day in 1..daysInMonth) {
        days.add(yearMonth.atDay(day))
    }
    while (days.size % 7 != 0) {
        days.add(null)
    }
    return days.chunked(7)
}

fun formatHeaderTitle(visibleMonth: YearMonth, locale: Locale): String {
    val monthTitle = visibleMonth.month.getDisplayName(TextStyle.FULL, locale)
        .replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }
    return "$monthTitle ${visibleMonth.year}"
}

fun isDateInRange(date: LocalDate, startDate: LocalDate?, endDate: LocalDate?): Boolean {
    val start = startDate ?: return false
    val end = endDate ?: return false
    return date.isAfter(start) && date.isBefore(end)
}

fun calculateDateRangeSelection(
    clickedDate: LocalDate,
    startDate: LocalDate?,
    endDate: LocalDate?,
): DateRangeSelection {
    return when {
        startDate == null || endDate != null -> {
            DateRangeSelection(startDate = clickedDate, endDate = null)
        }
        else -> {
            if (clickedDate.isBefore(startDate)) {
                DateRangeSelection(startDate = clickedDate, endDate = null)
            } else {
                DateRangeSelection(startDate = startDate, endDate = clickedDate)
            }
        }
    }
}
