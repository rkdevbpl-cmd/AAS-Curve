package com.example

import com.example.model.ElementCatalog
import com.example.model.LinearityQuality
import com.example.model.RegressionCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RegressionCalculatorTest {

    @Test
    fun perfectLinearDataReturnsUnitR2() {
        val x = listOf(0.0, 1.0, 2.0, 3.0)
        val y = listOf(0.0, 0.2, 0.4, 0.6)
        val result = RegressionCalculator.calculate(x, y)

        assertEquals(0.2, result.slope, 1e-6)
        assertEquals(0.0, result.intercept, 1e-6)
        assertEquals(1.0, result.r2, 1e-6)
        assertEquals(LinearityQuality.EXCELLENT, result.quality)
    }

    @Test
    fun allDefaultElementsHaveHighLinearity() {
        ElementCatalog.all.forEach { element ->
            val result = RegressionCalculator.calculate(element.scale, element.defaultAbs)
            assertTrue(
                "Expected ${element.symbol} default curve R² >= 0.995, was ${result.r2}",
                result.r2 >= 0.995,
            )
        }
    }

    @Test
    fun poorLinearDataMapsToPoorQuality() {
        val x = listOf(0.0, 1.0, 2.0, 3.0)
        val y = listOf(0.1, 0.8, 0.2, 0.9)
        val result = RegressionCalculator.calculate(x, y)
        assertEquals(LinearityQuality.POOR, result.quality)
    }
}
