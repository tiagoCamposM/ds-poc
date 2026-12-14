package com.example.designsystem.components.calendar.preview

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.calendar.ui.DateRangeCalendar
import com.example.designsystem.components.calendar.ui.SingleDateCalendar
import java.time.LocalDate
import java.time.YearMonth

@Preview(name = "Calendar - Single Date Mode", showBackground = true)
@Composable
fun CalendarSinglePreview() {
    val sampleDate = LocalDate.of(2025, 5, 15)
    SingleDateCalendar(
        selectedDate = sampleDate,
        visibleMonth = YearMonth.of(2025, 5),
        onDateSelected = {},
        onMonthChanged = {},
        modifier = Modifier.padding(16.dp),
    )
}

@Preview(name = "Calendar - Date Range Mode", showBackground = true)
@Composable
fun CalendarRangePreview() {
    val start = LocalDate.of(2025, 6, 5)
    val end = LocalDate.of(2025, 6, 12)
    DateRangeCalendar(
        startDate = start,
        endDate = end,
        visibleMonth = YearMonth.of(2025, 6),
        onRangeSelected = { _, _ -> },
        onMonthChanged = {},
        modifier = Modifier.padding(16.dp),
    )
}
