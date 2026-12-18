package com.example.designsystem.components.linechart.ui.subcomponents

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.components.linechart.intent.LineChartIntent
import com.example.designsystem.components.linechart.state.LineChartState

private const val ANIMATION_DURATION_MILLIS = 1000
private val CANVAS_HORIZONTAL_PADDING_DP = 16.dp

@Composable
internal fun LineChartCanvas(
    state: LineChartState,
    onIntent: (LineChartIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val bounds = remember(state.series) { LineChartBounds.from(state.series) } ?: return
    val config = state.config

    val horizontalPaddingPx = with(LocalDensity.current) { CANVAS_HORIZONTAL_PADDING_DP.toPx() }
    val accessibilityDescriptionText = stringResource(R.string.ds_chart_accessibility_description)
    val animationProgress = remember { Animatable(if (config.enableAnimations) 0f else 1f) }

    LaunchedEffect(state.series, config.enableAnimations) {
        if (config.enableAnimations) {
            animationProgress.snapTo(0f)
            animationProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = ANIMATION_DURATION_MILLIS),
            )
        } else {
            animationProgress.snapTo(1f)
        }
    }

    val defaultSeriesColor = config.defaultSeriesColor.takeOrElse { MaterialTheme.colorScheme.primary }
    val gridLineColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)

    Box(
        modifier = modifier
            .fillMaxSize()
            .semantics { contentDescription = accessibilityDescriptionText }
            .pointerInput(state.series, horizontalPaddingPx) {
                detectTapGestures(
                    onTap = { offset ->
                        val targetX = bounds.toDataX(offset.x, size.width.toFloat(), horizontalPaddingPx)
                        findAndSelectNearestPoint(state, targetX, onIntent)
                    }
                )
            }
            .pointerInput(state.series, horizontalPaddingPx) {
                detectDragGestures(
                    onDragStart = { offset ->
                        val targetX = bounds.toDataX(offset.x, size.width.toFloat(), horizontalPaddingPx)
                        findAndSelectNearestPoint(state, targetX, onIntent)
                    },
                    onDrag = { change, _ ->
                        val dragX = bounds.toDataX(change.position.x, size.width.toFloat(), horizontalPaddingPx)
                        onIntent(LineChartIntent.UpdateDragSelection(dragX))
                    }
                )
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            if (config.showGrid) {
                drawChartGrid(gridColor = gridLineColor)
            }

            clipRect(right = size.width * animationProgress.value) {
                state.series.forEach { series ->
                    drawChartSeries(
                        series = series,
                        bounds = bounds,
                        defaultSeriesColor = defaultSeriesColor,
                        missingValueStrategy = config.missingValueStrategy,
                        horizontalPaddingPx = horizontalPaddingPx,
                    )
                }
            }

            state.selection?.let { selection ->
                drawChartSelection(
                    selection = selection,
                    bounds = bounds,
                    horizontalPaddingPx = horizontalPaddingPx,
                )
            }
        }
    }
}

private fun findAndSelectNearestPoint(
    state: LineChartState,
    targetX: Float,
    onIntent: (LineChartIntent) -> Unit,
) {
    var nearestSeriesId: String? = null
    var nearestPointId: String? = null
    var minDistance = Float.MAX_VALUE

    state.series.forEach { series ->
        series.points.forEach { point ->
            val distance = kotlin.math.abs(point.x - targetX)
            if (distance < minDistance) {
                minDistance = distance
                nearestSeriesId = series.id
                nearestPointId = point.id
            }
        }
    }

    nearestSeriesId?.let { seriesId ->
        onIntent(LineChartIntent.SelectPoint(seriesId, nearestPointId, targetX))
    }
}
