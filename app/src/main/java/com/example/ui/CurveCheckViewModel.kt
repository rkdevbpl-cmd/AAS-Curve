package com.example.ui

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import com.example.model.ElementCatalog
import com.example.model.ElementSpec
import com.example.model.RegressionCalculator
import com.example.model.RegressionResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

enum class FeedbackEvent {
    CURVE_UPDATED,
    RESET_DONE,
    CALC_ERROR,
}

@Immutable
data class ElementCurveState(
    val inputs: List<String>,
    val plottedAbs: List<Double>,
    val regression: RegressionResult,
    val hasPendingChanges: Boolean = false,
)

@Immutable
data class CurveCheckUiState(
    val elements: List<ElementSpec> = ElementCatalog.all,
    val selectedElement: ElementSpec? = null,
    val curveStates: Map<String, ElementCurveState> = emptyMap(),
    val feedbackEvent: FeedbackEvent? = null,
    val feedbackNonce: Long = 0L,
) {
    val activeCurveState: ElementCurveState?
        get() = selectedElement?.let { curveStates[it.symbol] }
}

class CurveCheckViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        CurveCheckUiState(
            elements = ElementCatalog.all,
            curveStates = ElementCatalog.all.associate { element ->
                element.symbol to createDefaultState(element)
            },
        )
    )
    val uiState: StateFlow<CurveCheckUiState> = _uiState.asStateFlow()

    private fun createDefaultState(element: ElementSpec): ElementCurveState {
        val defaultInputs = element.defaultAbs.map { String.format(Locale.US, "%.2f", it) }
        val defaultRegression = RegressionCalculator.calculate(element.scale, element.defaultAbs)
        return ElementCurveState(
            inputs = defaultInputs,
            plottedAbs = element.defaultAbs,
            regression = defaultRegression,
            hasPendingChanges = false,
        )
    }

    fun selectElement(element: ElementSpec) {
        _uiState.update { state ->
            state.copy(selectedElement = element)
        }
    }

    fun goHome() {
        _uiState.update { state ->
            state.copy(selectedElement = null)
        }
    }

    fun updateInput(index: Int, rawValue: String) {
        // Allow empty, minus sign, digits, and single decimal point for clean decimal entry.
        val filtered = sanitizeNumericInput(rawValue)
        _uiState.update { state ->
            val active = state.selectedElement ?: return@update state
            val current = state.curveStates[active.symbol] ?: createDefaultState(active)
            if (index !in current.inputs.indices) return@update state

            val updatedInputs = current.inputs.toMutableList().apply {
                this[index] = filtered
            }
            val parsedNow = updatedInputs.map { RegressionCalculator.parseAbsValue(it) }
            val isDirty = parsedNow != current.plottedAbs

            val updatedState = current.copy(
                inputs = updatedInputs,
                hasPendingChanges = isDirty,
            )
            state.copy(
                curveStates = state.curveStates + (active.symbol to updatedState),
            )
        }
    }

    fun calculateActiveCurve() {
        _uiState.update { state ->
            val active = state.selectedElement ?: return@update state
            val current = state.curveStates[active.symbol] ?: createDefaultState(active)
            try {
                val yVals = current.inputs.map { RegressionCalculator.parseAbsValue(it) }
                val regression = RegressionCalculator.calculate(active.scale, yVals)
                val updatedState = current.copy(
                    plottedAbs = yVals,
                    regression = regression,
                    hasPendingChanges = false,
                )
                state.copy(
                    curveStates = state.curveStates + (active.symbol to updatedState),
                    feedbackEvent = FeedbackEvent.CURVE_UPDATED,
                    feedbackNonce = state.feedbackNonce + 1L,
                )
            } catch (_: Exception) {
                state.copy(
                    feedbackEvent = FeedbackEvent.CALC_ERROR,
                    feedbackNonce = state.feedbackNonce + 1L,
                )
            }
        }
    }

    fun resetActiveElement() {
        _uiState.update { state ->
            val active = state.selectedElement ?: return@update state
            val resetState = createDefaultState(active)
            state.copy(
                curveStates = state.curveStates + (active.symbol to resetState),
                feedbackEvent = FeedbackEvent.RESET_DONE,
                feedbackNonce = state.feedbackNonce + 1L,
            )
        }
    }

    fun clearFeedback() {
        _uiState.update { state ->
            state.copy(feedbackEvent = null)
        }
    }

    private fun sanitizeNumericInput(raw: String): String {
        val trimmed = raw.replace(',', '.')
        val sb = StringBuilder()
        var hasDot = false
        for ((idx, ch) in trimmed.withIndex()) {
            when {
                ch.isDigit() -> sb.append(ch)
                ch == '.' && !hasDot -> {
                    hasDot = true
                    sb.append(ch)
                }
                ch == '-' && idx == 0 -> sb.append(ch)
            }
        }
        return sb.toString().take(8)
    }
}
