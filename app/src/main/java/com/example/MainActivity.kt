package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.CurveCheckViewModel
import com.example.ui.FeedbackEvent
import com.example.ui.components.CurveCheckTopBar
import com.example.ui.screens.ElementDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.CurveCheckTheme
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Slate900

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        setContent {
            CurveCheckTheme {
                CurveCheckApp()
            }
        }
    }
}

@Composable
fun CurveCheckApp(
    viewModel: CurveCheckViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val updatedMsg = stringResource(R.string.toast_curve_updated)
    val resetMsg = stringResource(R.string.toast_reset_done)
    val errorMsg = stringResource(R.string.toast_calc_error)

    LaunchedEffect(uiState.feedbackNonce, uiState.feedbackEvent) {
        val event = uiState.feedbackEvent ?: return@LaunchedEffect
        val message = when (event) {
            FeedbackEvent.CURVE_UPDATED -> updatedMsg
            FeedbackEvent.RESET_DONE -> resetMsg
            FeedbackEvent.CALC_ERROR -> errorMsg
        }
        snackbarHostState.currentSnackbarData?.dismiss()
        snackbarHostState.showSnackbar(
            message = message,
            duration = SnackbarDuration.Short,
        )
        viewModel.clearFeedback()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            CurveCheckTopBar(
                selectedElement = uiState.selectedElement,
                onBackClick = { viewModel.goHome() },
            )

            AnimatedContent(
                targetState = uiState.selectedElement,
                transitionSpec = {
                    if (targetState != null && initialState == null) {
                        (slideInHorizontally(tween(240)) { it / 4 } + fadeIn(tween(200))) togetherWith
                            (slideOutHorizontally(tween(200)) { -it / 6 } + fadeOut(tween(150)))
                    } else {
                        (slideInHorizontally(tween(240)) { -it / 4 } + fadeIn(tween(200))) togetherWith
                            (slideOutHorizontally(tween(200)) { it / 6 } + fadeOut(tween(150)))
                    }
                },
                modifier = Modifier.weight(1f),
                label = "screen_transition",
            ) { activeElement ->
                if (activeElement == null) {
                    HomeScreen(
                        elements = uiState.elements,
                        curveStates = uiState.curveStates,
                        onElementClick = { viewModel.selectElement(it) },
                    )
                } else {
                    val activeState = uiState.curveStates[activeElement.symbol]
                    if (activeState != null) {
                        ElementDetailScreen(
                            element = activeElement,
                            curveState = activeState,
                            onBack = { viewModel.goHome() },
                            onInputChange = { idx, value -> viewModel.updateInput(idx, value) },
                            onCalculateClick = { viewModel.calculateActiveCurve() },
                            onResetClick = { viewModel.resetActiveElement() },
                        )
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(horizontal = 24.dp, vertical = 18.dp),
        ) { data ->
            Snackbar(
                shape = RoundedCornerShape(14.dp),
                containerColor = Slate900,
                contentColor = PureWhite,
            ) {
                Text(
                    text = data.visuals.message,
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = PureWhite,
                        fontWeight = FontWeight.Medium,
                    ),
                )
            }
        }
    }
}
