package com.example.designsystem.components.linechart.ui.subcomponents

import com.example.designsystem.components.linechart.models.LineChartSeries

internal data class LineChartBounds(
    val minX: Float,
    val maxX: Float,
    val minY: Float,
    val maxY: Float,
    val rangeX: Float,
    val rangeY: Float,
    val paddedMinY: Float,
    val paddedMaxY: Float,
    val paddedRangeY: Float,
) {
    fun toPixelX(x: Float, width: Float, paddingX: Float = 0f): Float {
        val usableWidth = width - (paddingX * 2f)
        if (usableWidth <= 0f) return width / 2f
        return if (rangeX == 0f) width / 2f else paddingX + ((x - minX) / rangeX) * usableWidth
    }

    fun toPixelY(y: Float, height: Float): Float {
        return height - ((y - paddedMinY) / paddedRangeY) * height
    }

    fun toDataX(pixelX: Float, width: Float, paddingX: Float = 0f): Float {
        val usableWidth = width - (paddingX * 2f)
        if (usableWidth <= 0f) return minX
        val clampedPixelX = (pixelX - paddingX).coerceIn(0f, usableWidth)
        return minX + (clampedPixelX / usableWidth) * rangeX
    }

    companion object {
        fun from(seriesList: List<LineChartSeries>): LineChartBounds? {
            val allPoints = seriesList.flatMap { series -> series.points }
            if (allPoints.isEmpty()) return null

            val minX = allPoints.minOf { point -> point.x }
            val maxX = allPoints.maxOf { point -> point.x }
            val validYs = allPoints.mapNotNull { point -> point.y }
            val minY = if (validYs.isNotEmpty()) validYs.minOf { value -> value } else 0f
            val maxY = if (validYs.isNotEmpty()) validYs.maxOf { value -> value } else 1f

            val rangeX = if (maxX == minX) 1f else maxX - minX
            val rangeY = if (maxY == minY) 1f else maxY - minY
            val paddedMinY = minY - (rangeY * 0.1f)
            val paddedMaxY = maxY + (rangeY * 0.1f)
            val paddedRangeY = if (paddedMaxY == paddedMinY) 1f else paddedMaxY - paddedMinY

            return LineChartBounds(
                minX = minX,
                maxX = maxX,
                minY = minY,
                maxY = maxY,
                rangeX = rangeX,
                rangeY = rangeY,
                paddedMinY = paddedMinY,
                paddedMaxY = paddedMaxY,
                paddedRangeY = paddedRangeY,
            )
        }
    }
}
