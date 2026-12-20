package hirify.analytics.ui.render

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import hirify.analytics.core.analytics.ChartPeriod
import hirify.analytics.ui.ChartSeries

val chartColors = listOf(
    Color(0xFF3F51B5), // Blue
    Color(0xFFE91E63), // Pink
    Color(0xFF4CAF50), // Green
    Color(0xFFFF9800), // Orange
    Color(0xFF9C27B0), // Purple
    Color(0xFF00ACC1), // Cyan
    Color(0xFF795548)  // Brown
)

private data class SeriesBuckets(val series: ChartSeries, val originalIndex: Int, val buckets: Map<String, Int>)

@OptIn(ExperimentalTextApi::class)
@Composable
fun ChartRenderer(
    seriesList: List<ChartSeries>,
    period: ChartPeriod = ChartPeriod.ALL,
    modifier: Modifier = Modifier
) {
    val activeSeriesData = seriesList.mapIndexedNotNull { index, series ->
        series.data?.getParsedBuckets()?.takeIf { it.isNotEmpty() }?.let { SeriesBuckets(series, index, it) }
    }
    
    if (activeSeriesData.isEmpty()) {
        Box(modifier = modifier.fillMaxSize().background(Color.White), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Нет данных для отображения. Установите фильтры.")
        }
        return
    }

    val today = getCurrentDateInfo()
    val currentMonthKey = "${today.year}-${today.month.toString().padStart(2, '0')}"
    val daysInMonth = today.daysInMonth
    val daysPassed = today.dayOfMonth

    val extrapolatedSeriesData = activeSeriesData.map { (series, originalIndex, buckets) ->
        val parsedBuckets = buckets.toMutableMap()
        if (parsedBuckets.containsKey(currentMonthKey) && daysPassed > 0) {
            val currentValue = parsedBuckets[currentMonthKey] ?: 0
            val extrapolatedValue = (currentValue.toDouble() / daysPassed * daysInMonth).toInt()
            parsedBuckets[currentMonthKey] = extrapolatedValue
        }
        SeriesBuckets(series, originalIndex, parsedBuckets)
    }

    val textMeasurer = rememberTextMeasurer()

    Canvas(modifier = modifier.fillMaxSize().padding(16.dp)) {
        val width = size.width
        val height = size.height

        val paddingX = 40.dp.toPx()
        val paddingY = 60.dp.toPx()

        val graphWidth = width - 2 * paddingX
        val graphHeight = height - 2 * paddingY

        // Collect all buckets to find global min/max for axes scaling
        val rawKeys = extrapolatedSeriesData.flatMap { it.buckets.keys }.distinct().sorted()
        
        val completeKeys = mutableListOf<String>()
        if (rawKeys.isNotEmpty()) {
            val minKey = rawKeys.first()
            val maxKey = maxOf(rawKeys.last(), currentMonthKey)
            
            val minYear = minKey.substringBefore("-").toIntOrNull() ?: 0
            val minMonth = minKey.substringAfter("-").toIntOrNull() ?: 0
            val maxYear = maxKey.substringBefore("-").toIntOrNull() ?: 0
            val maxMonth = maxKey.substringAfter("-").toIntOrNull() ?: 0

            if (minYear > 0 && minMonth > 0 && maxYear > 0 && maxMonth > 0) {
                var currYear = minYear
                var currMonth = minMonth
                while (currYear < maxYear || (currYear == maxYear && currMonth <= maxMonth)) {
                    completeKeys.add("${currYear}-${currMonth.toString().padStart(2, '0')}")
                    currMonth++
                    if (currMonth > 12) {
                        currMonth = 1
                        currYear++
                    }
                }
            } else {
                completeKeys.addAll(rawKeys)
            }
        }

        val months = period.months
        val displayKeys = if (months != null && completeKeys.size > months) {
            completeKeys.takeLast(months)
        } else {
            completeKeys
        }

        if (displayKeys.isEmpty()) {
            return@Canvas
        }

        val maxCount = extrapolatedSeriesData.flatMap { series -> displayKeys.map { series.buckets[it] ?: 0 } }
            .maxOrNull()?.coerceAtLeast(1) ?: 1

        val stepX = if (displayKeys.size > 1) graphWidth / (displayKeys.size - 1) else graphWidth
        val scaleY = graphHeight / maxCount

        // Draw axes
        drawLine(
            color = Color.Gray,
            start = Offset(paddingX, paddingY),
            end = Offset(paddingX, height - paddingY),
            strokeWidth = 2f
        )
        drawLine(
            color = Color.Gray,
            start = Offset(paddingX, height - paddingY),
            end = Offset(width - paddingX, height - paddingY),
            strokeWidth = 2f
        )

        // Draw Y labels
        val ySteps = 5
        for (i in 0..ySteps) {
            val yValue = maxCount * i / ySteps
            val y = height - paddingY - (yValue * scaleY)
            drawText(
                textMeasurer = textMeasurer,
                text = yValue.toString(),
                topLeft = Offset(0f, y - 10f)
            )
            // Grid line
            drawLine(
                color = Color.LightGray.copy(alpha = 0.5f),
                start = Offset(paddingX, y),
                end = Offset(width - paddingX, y),
                strokeWidth = 1f
            )
        }

        val skip = maxOf(1, (displayKeys.size + 11) / 12)
        var lastDrawnYear = ""

        // Draw X labels
        displayKeys.forEachIndexed { index, key ->
            val x = if (displayKeys.size > 1) paddingX + index * stepX else paddingX + graphWidth / 2f
            val parts = key.split("-")
            val year = parts.getOrNull(0) ?: ""
            val month = parts.getOrNull(1) ?: key

            if (index % skip == 0 || index == displayKeys.size - 1) {
                val monthLayout = textMeasurer.measure(month)
                drawText(
                    textLayoutResult = monthLayout,
                    topLeft = Offset(x - monthLayout.size.width / 2f, height - paddingY + 8.dp.toPx())
                )
                
                if (year != lastDrawnYear && year.isNotEmpty()) {
                    val yearLayout = textMeasurer.measure(year)
                    drawText(
                        textLayoutResult = yearLayout,
                        color = Color.Gray,
                        topLeft = Offset(x - yearLayout.size.width / 2f, height - paddingY + 28.dp.toPx())
                    )
                    lastDrawnYear = year
                }
            }
        }

        // Draw lines for each series
        extrapolatedSeriesData.forEach { (series, originalIndex, buckets) ->
            if (buckets.isEmpty()) return@forEach
            
            val lineColor = chartColors[originalIndex % chartColors.size]
            val solidPath = Path()
            val dashedPath = Path()
            
            var isFirst = true
            var prevX = 0f
            var prevY = 0f
            displayKeys.forEachIndexed { index, key ->
                val value = buckets[key] ?: 0
                val x = if (displayKeys.size > 1) paddingX + index * stepX else paddingX + graphWidth / 2f
                val y = height - paddingY - (value * scaleY)
                
                if (isFirst) {
                    solidPath.moveTo(x, y)
                    isFirst = false
                } else {
                    if (key == currentMonthKey && daysPassed > 0) {
                        dashedPath.moveTo(prevX, prevY)
                        dashedPath.lineTo(x, y)
                        solidPath.moveTo(x, y)
                    } else {
                        solidPath.lineTo(x, y)
                    }
                }
                
                drawCircle(color = lineColor, radius = 4.dp.toPx(), center = Offset(x, y))
                prevX = x
                prevY = y
            }
            
            if (!isFirst) {
                drawPath(
                    path = solidPath,
                    color = lineColor,
                    style = Stroke(width = 3.dp.toPx())
                )
                drawPath(
                    path = dashedPath,
                    color = lineColor,
                    style = Stroke(
                        width = 3.dp.toPx(),
                        pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
                    )
                )
            }
        }
    }
}
