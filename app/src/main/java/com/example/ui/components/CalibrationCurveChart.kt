package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.RegressionResult
import com.example.model.formatScaleValue
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import java.util.Locale
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

@Composable
fun CalibrationCurveChart(
    elementSymbol: String,
    xValues: List<Double>,
    yValues: List<Double>,
    regression: RegressionResult,
    lineColor: Color,
    modifier: Modifier = Modifier,
) {
    val chartCd = stringResource(R.string.cd_calibration_chart, elementSymbol)
    val xAxisTitle = stringResource(R.string.detail_chart_x_title)
    val density = LocalDensity.current

    var selectedPointIndex by remember(elementSymbol, xValues, yValues) {
        mutableStateOf<Int?>(null)
    }

    val yLabelPaint = remember(density) {
        Paint().apply {
            isAntiAlias = true
            color = android.graphics.Color.parseColor("#64748B")
            textAlign = Paint.Align.RIGHT
            textSize = with(density) { 10.sp.toPx() }
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
    }

    val xLabelPaint = remember(density) {
        Paint().apply {
            isAntiAlias = true
            color = android.graphics.Color.parseColor("#334155")
            textAlign = Paint.Align.CENTER
            textSize = with(density) { 10.sp.toPx() }
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
    }

    val xTitlePaint = remember(density) {
        Paint().apply {
            isAntiAlias = true
            color = android.graphics.Color.parseColor("#64748B")
            textAlign = Paint.Align.CENTER
            textSize = with(density) { 10.sp.toPx() }
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(232.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(PureWhite)
            .border(1.dp, Slate200, RoundedCornerShape(14.dp))
            .semantics { contentDescription = chartCd },
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(xValues, yValues) {
                    detectTapGestures { tapOffset ->
                        val padLeft = 44.dp.toPx()
                        val padRight = 18.dp.toPx()
                        val padTop = 20.dp.toPx()
                        val padBottom = 38.dp.toPx()
                        val plotW = (size.width - padLeft - padRight).coerceAtLeast(1f)
                        val plotH = (size.height - padTop - padBottom).coerceAtLeast(1f)

                        val minX = min(xValues.minOrNull() ?: 0.0, 0.0)
                        val maxX = max(xValues.maxOrNull() ?: 1.0, 1.0)
                        val maxDataY = max(yValues.maxOrNull() ?: 0.2, 0.2)
                        val maxY = maxDataY * 1.18
                        val minY = min(0.0, yValues.minOrNull() ?: 0.0)
                        val xSpan = (maxX - minX).takeIf { it != 0.0 } ?: 1.0
                        val ySpan = (maxY - minY).takeIf { it != 0.0 } ?: 1.0

                        var closestIdx: Int? = null
                        var bestDist = 36.dp.toPx()
                        val count = min(xValues.size, yValues.size)
                        for (i in 0 until count) {
                            val px = padLeft + (((xValues[i] - minX) / xSpan) * plotW).toFloat()
                            val py = padTop + plotH - (((yValues[i] - minY) / ySpan) * plotH).toFloat()
                            val dx = tapOffset.x - px
                            val dy = tapOffset.y - py
                            val dist = kotlin.math.sqrt(dx * dx + dy * dy)
                            if (dist < bestDist) {
                                bestDist = dist
                                closestIdx = i
                            }
                        }
                        selectedPointIndex = if (selectedPointIndex == closestIdx) null else closestIdx
                    }
                }
        ) {
            val width = size.width
            val height = size.height
            val padLeft = 44.dp.toPx()
            val padRight = 18.dp.toPx()
            val padTop = 20.dp.toPx()
            val padBottom = 38.dp.toPx()

            val plotW = (width - padLeft - padRight).coerceAtLeast(1f)
            val plotH = (height - padTop - padBottom).coerceAtLeast(1f)

            val minX = min(xValues.minOrNull() ?: 0.0, 0.0)
            val maxX = max(xValues.maxOrNull() ?: 1.0, 1.0)
            val maxDataY = max(yValues.maxOrNull() ?: 0.2, 0.2)
            val maxY = maxDataY * 1.18
            val minY = min(0.0, yValues.minOrNull() ?: 0.0)

            val xSpan = (maxX - minX).takeIf { it != 0.0 } ?: 1.0
            val ySpan = (maxY - minY).takeIf { it != 0.0 } ?: 1.0

            fun xToPx(x: Double): Float = padLeft + (((x - minX) / xSpan) * plotW).toFloat()
            fun yToPx(y: Double): Float = padTop + plotH - (((y - minY) / ySpan) * plotH).toFloat()

            // Horizontal Gridlines & Y-axis tick labels
            val yTicks = 4
            val yTextOffset = (yLabelPaint.descent() + yLabelPaint.ascent()) / 2f
            for (i in 0..yTicks) {
                val value = minY + (ySpan / yTicks) * i
                val py = yToPx(value)
                drawLine(
                    color = Slate200,
                    start = Offset(padLeft, py),
                    end = Offset(width - padRight, py),
                    strokeWidth = 1.dp.toPx(),
                )
                drawContext.canvas.nativeCanvas.drawText(
                    String.format(Locale.US, "%.2f", value),
                    padLeft - 7.dp.toPx(),
                    py - yTextOffset,
                    yLabelPaint,
                )
            }

            // Vertical Gridlines for each concentration point
            xValues.forEach { xv ->
                val px = xToPx(xv)
                drawLine(
                    color = Slate100,
                    start = Offset(px, padTop),
                    end = Offset(px, height - padBottom),
                    strokeWidth = 1.dp.toPx(),
                )
            }

            // Subtle shaded area under plotted data line
            val count = min(xValues.size, yValues.size)
            if (count >= 2) {
                val baseZeroY = yToPx(minY)
                val areaPath = Path().apply {
                    moveTo(xToPx(xValues[0]), baseZeroY)
                    for (i in 0 until count) {
                        lineTo(xToPx(xValues[i]), yToPx(yValues[i]))
                    }
                    lineTo(xToPx(xValues[count - 1]), baseZeroY)
                    close()
                }
                drawPath(
                    path = areaPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            lineColor.copy(alpha = 0.13f),
                            lineColor.copy(alpha = 0.01f),
                        ),
                        startY = padTop,
                        endY = height - padBottom,
                    ),
                )
            }

            // Coordinate Axes
            val axisStroke = 1.5.dp.toPx()
            drawLine(
                color = Slate500,
                start = Offset(padLeft, padTop),
                end = Offset(padLeft, height - padBottom),
                strokeWidth = axisStroke,
                cap = StrokeCap.Round,
            )
            drawLine(
                color = Slate500,
                start = Offset(padLeft, height - padBottom),
                end = Offset(width - padRight, height - padBottom),
                strokeWidth = axisStroke,
                cap = StrokeCap.Round,
            )

            // Dashed Linear Regression Trendline
            val trendStart = Offset(xToPx(minX), yToPx(regression.slope * minX + regression.intercept))
            val trendEnd = Offset(xToPx(maxX), yToPx(regression.slope * maxX + regression.intercept))
            drawLine(
                color = lineColor.copy(alpha = 0.42f),
                start = trendStart,
                end = trendEnd,
                strokeWidth = 2.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(
                    floatArrayOf(6.dp.toPx(), 4.5.dp.toPx()),
                    0f,
                ),
            )

            // Connected Data Line
            if (count >= 2) {
                val dataPath = Path().apply {
                    for (i in 0 until count) {
                        val px = xToPx(xValues[i])
                        val py = yToPx(yValues[i])
                        if (i == 0) moveTo(px, py) else lineTo(px, py)
                    }
                }
                drawPath(
                    path = dataPath,
                    color = lineColor,
                    style = Stroke(
                        width = 2.5.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round,
                    ),
                )
            }

            // Data Points & X-axis labels
            var lastLabelX = Float.NEGATIVE_INFINITY
            val minLabelSpacing = 22.dp.toPx()
            for (i in 0 until count) {
                val px = xToPx(xValues[i])
                val py = yToPx(yValues[i])
                val isSelected = selectedPointIndex == i

                if (isSelected) {
                    drawCircle(
                        color = lineColor.copy(alpha = 0.18f),
                        radius = 10.dp.toPx(),
                        center = Offset(px, py),
                    )
                }

                // White outer ring
                drawCircle(
                    color = PureWhite,
                    radius = if (isSelected) 6.dp.toPx() else 5.dp.toPx(),
                    center = Offset(px, py),
                )
                // Inner accent dot
                drawCircle(
                    color = lineColor,
                    radius = if (isSelected) 4.2.dp.toPx() else 3.4.dp.toPx(),
                    center = Offset(px, py),
                )

                if (abs(px - lastLabelX) >= minLabelSpacing || i == count - 1) {
                    drawContext.canvas.nativeCanvas.drawText(
                        formatScaleValue(xValues[i]),
                        px,
                        height - padBottom + 14.dp.toPx(),
                        xLabelPaint,
                    )
                    lastLabelX = px
                }
            }

            // X-axis title
            drawContext.canvas.nativeCanvas.drawText(
                xAxisTitle,
                padLeft + plotW / 2f,
                height - 7.dp.toPx(),
                xTitlePaint,
            )
        }

        // Interactive tapped data point pill readout
        selectedPointIndex?.let { idx ->
            if (idx in xValues.indices && idx in yValues.indices) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Slate900.copy(alpha = 0.9f))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                ) {
                    Text(
                        text = "Conc ${formatScaleValue(xValues[idx])} • Abs ${String.format(Locale.US, "%.3f", yValues[idx])}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PureWhite,
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 10.sp,
                        ),
                    )
                }
            }
        }
    }
}

@Composable
fun MiniSparklineCanvas(
    xValues: List<Double>,
    yValues: List<Double>,
    lineColor: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val pad = 3.dp.toPx()
        val plotW = (w - pad * 2f).coerceAtLeast(1f)
        val plotH = (h - pad * 2f).coerceAtLeast(1f)

        // Subtle baseline
        drawLine(
            color = lineColor.copy(alpha = 0.25f),
            start = Offset(1.dp.toPx(), h - pad),
            end = Offset(w - 1.dp.toPx(), h - pad),
            strokeWidth = 1.6.dp.toPx(),
            cap = StrokeCap.Round,
        )

        val count = min(xValues.size, yValues.size)
        if (count < 2) return@Canvas

        val minX = min(xValues.minOrNull() ?: 0.0, 0.0)
        val maxX = max(xValues.maxOrNull() ?: 1.0, 1.0)
        val minY = min(0.0, yValues.minOrNull() ?: 0.0)
        val maxY = max(yValues.maxOrNull() ?: 0.2, 0.2) * 1.1
        val xSpan = (maxX - minX).takeIf { it != 0.0 } ?: 1.0
        val ySpan = (maxY - minY).takeIf { it != 0.0 } ?: 1.0

        val path = Path().apply {
            for (i in 0 until count) {
                val px = pad + (((xValues[i] - minX) / xSpan) * plotW).toFloat()
                val py = pad + plotH - (((yValues[i] - minY) / ySpan) * plotH).toFloat()
                if (i == 0) moveTo(px, py) else lineTo(px, py)
            }
        }
        drawPath(
            path = path,
            color = lineColor.copy(alpha = 0.85f),
            style = Stroke(
                width = 2.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            ),
        )

        for (i in 1 until count) {
            if (i == count - 1 || i == count / 2 || count <= 4) {
                val px = pad + (((xValues[i] - minX) / xSpan) * plotW).toFloat()
                val py = pad + plotH - (((yValues[i] - minY) / ySpan) * plotH).toFloat()
                drawCircle(
                    color = lineColor,
                    radius = 2.dp.toPx(),
                    center = Offset(px, py),
                )
            }
        }
    }
}
