package com.example.model

import androidx.compose.runtime.Immutable
import java.util.Locale
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt

enum class LinearityQuality {
    EXCELLENT,
    MODERATE,
    POOR,
}

@Immutable
data class RegressionResult(
    val slope: Double = 0.0,
    val intercept: Double = 0.0,
    val r2: Double = 0.0,
) {
    val quality: LinearityQuality
        get() = when {
            r2 >= 0.995 -> LinearityQuality.EXCELLENT
            r2 >= 0.98 -> LinearityQuality.MODERATE
            else -> LinearityQuality.POOR
        }

    fun formattedR2(): String = String.format(Locale.US, "%.4f", r2)
    fun formattedSlope(): String = String.format(Locale.US, "%.4f", slope)
    fun formattedIntercept(): String = String.format(Locale.US, "%.4f", intercept)

    fun equationText(): String {
        val sign = if (intercept >= 0.0) "+" else "−"
        val mStr = String.format(Locale.US, "%.3f", slope)
        val cStr = String.format(Locale.US, "%.3f", abs(intercept))
        return "y = ${mStr}x $sign $cStr"
    }
}

object RegressionCalculator {
    /**
     * Computes Ordinary Least Squares Linear Regression: y = m*x + c and R².
     */
    fun calculate(xVals: List<Double>, yVals: List<Double>): RegressionResult {
        val n = min(xVals.size, yVals.size)
        if (n < 2) {
            return RegressionResult()
        }

        var sumX = 0.0
        var sumY = 0.0
        var sumXY = 0.0
        var sumXX = 0.0
        var sumYY = 0.0

        for (i in 0 until n) {
            val x = xVals[i]
            val y = yVals[i]
            sumX += x
            sumY += y
            sumXY += x * y
            sumXX += x * x
            sumYY += y * y
        }

        val denomSlope = n * sumXX - sumX * sumX
        val slope = if (denomSlope == 0.0) 0.0 else (n * sumXY - sumX * sumY) / denomSlope
        val intercept = (sumY - slope * sumX) / n

        val denomRSquared = (n * sumXX - sumX * sumX) * (n * sumYY - sumY * sumY)
        val denomR = sqrt(max(0.0, denomRSquared))
        val r = if (denomR == 0.0) 0.0 else (n * sumXY - sumX * sumY) / denomR
        val r2 = (r * r).coerceIn(0.0, 1.0)

        return RegressionResult(
            slope = slope,
            intercept = intercept,
            r2 = r2,
        )
    }

    fun parseAbsValue(raw: String): Double {
        val sanitized = raw.trim().replace(',', '.')
        val parsed = sanitized.toDoubleOrNull()
        return if (parsed != null && parsed.isFinite()) parsed else 0.0
    }
}
