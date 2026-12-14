package com.example.designsystem.components.linechart.ui.subcomponents

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.linechart.config.LineChartMissingValueStrategy
import com.example.designsystem.components.linechart.models.LineChartSelection
import com.example.designsystem.components.linechart.models.LineChartSeries

private const val STROKE_DASH_ON_FLOAT = 10f
private const val STROKE_DASH_OFF_FLOAT = 10f

internal fun DrawScope.drawChartGrid(
    gridColor: Color,
    divisions: Int = 4,
) {
    for (index in 0..divisions) {
        val yPosition = (size.height / divisions) * index
        drawLine(
            color = gridColor,
            start = Offset(0f, yPosition),
            end = Offset(size.width, yPosition),
            strokeWidth = 1.dp.toPx(),
        )
    }
}

internal fun DrawScope.drawChartSeries(
    series: LineChartSeries,
    bounds: LineChartBounds,
    defaultSeriesColor: Color,
    missingValueStrategy: LineChartMissingValueStrategy,
    horizontalPaddingPx: Float = 0f,
) {
    val sortedPoints = series.points.sortedBy { point -> point.x }
    if (sortedPoints.isEmpty()) return

    val seriesColor = series.color?.takeIf { it != Color.Unspecified } ?: defaultSeriesColor
    val strokeWidth = series.style.strokeWidthDp.dp.toPx()
    val markerSize = series.style.markerSizeDp.dp.toPx()

    if (sortedPoints.size == 1) {
        val singlePoint = sortedPoints[0]
        if (singlePoint.y != null) {
            val px = bounds.toPixelX(singlePoint.x, size.width, horizontalPaddingPx)
            val py = bounds.toPixelY(singlePoint.y, size.height)
            if (series.style.showMarkers) {
                drawCircle(
                    color = seriesColor,
                    radius = markerSize,
                    center = Offset(px, py),
                )
            }
        }
        return
    }

    val path = Path()
    var pathStarted = false

    sortedPoints.forEach { point ->
        if (point.y != null) {
            val px = bounds.toPixelX(point.x, size.width, horizontalPaddingPx)
            val py = bounds.toPixelY(point.y, size.height)
            if (!pathStarted) {
                path.moveTo(px, py)
                pathStarted = true
            } else {
                path.lineTo(px, py)
            }
        } else {
            if (missingValueStrategy == LineChartMissingValueStrategy.Gap) {
                pathStarted = false
            }
        }
    }

    drawPath(
        path = path,
        color = seriesColor,
        style = Stroke(width = strokeWidth),
    )

    if (series.style.showMarkers) {
        sortedPoints.forEach { point ->
            if (point.y != null) {
                val px = bounds.toPixelX(point.x, size.width, horizontalPaddingPx)
                val py = bounds.toPixelY(point.y, size.height)
                drawCircle(
                    color = seriesColor,
                    radius = markerSize,
                    center = Offset(px, py),
                )
                drawCircle(
                    color = Color.White,
                    radius = markerSize * 0.5f,
                    center = Offset(px, py),
                )
            }
        }
    }
}

internal fun DrawScope.drawChartSelection(
    selection: LineChartSelection,
    bounds: LineChartBounds,
    horizontalPaddingPx: Float = 0f,
) {
    val selectionPixelX = bounds.toPixelX(selection.selectedX, size.width, horizontalPaddingPx)
    if (selectionPixelX !in 0f..size.width) return

    drawLine(
        color = Color.DarkGray,
        start = Offset(selectionPixelX, 0f),
        end = Offset(selectionPixelX, size.height),
        strokeWidth = 1.5f.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(STROKE_DASH_ON_FLOAT, STROKE_DASH_OFF_FLOAT)),
    )

    selection.seriesValues.forEach { seriesPoint ->
        if (seriesPoint.y != null) {
            val px = selectionPixelX
            val py = bounds.toPixelY(seriesPoint.y, size.height)
            drawCircle(
                color = Color.Red,
                radius = 7.dp.toPx(),
                center = Offset(px, py),
            )
            drawCircle(
                color = Color.White,
                radius = 3.5f.dp.toPx(),
                center = Offset(px, py),
            )
        }
    }
}
