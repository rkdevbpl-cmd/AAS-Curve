package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ElementSpec
import com.example.model.LinearityQuality
import com.example.model.formatScaleValue
import com.example.ui.ElementCurveState
import com.example.ui.components.CalibrationCurveChart
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber700
import com.example.ui.theme.Amber800
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose700
import com.example.ui.theme.Rose800
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate50
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Teal200
import com.example.ui.theme.Teal50
import com.example.ui.theme.Teal600
import com.example.ui.theme.Teal700
import com.example.ui.theme.Teal800
import com.example.ui.theme.Teal900

@Composable
fun ElementDetailScreen(
    element: ElementSpec,
    curveState: ElementCurveState,
    onBack: () -> Unit,
    onInputChange: (index: Int, value: String) -> Unit,
    onCalculateClick: () -> Unit,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current

    BackHandler(onBack = onBack)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .windowInsetsPadding(WindowInsets.navigationBars),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Chart Section Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = Slate50,
                border = BorderStroke(1.dp, Slate200),
                shadowElevation = 1.dp,
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(element.lineColor),
                            )
                            Text(
                                text = stringResource(R.string.detail_chart_title),
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = Slate800,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PureWhite,
                            border = BorderStroke(1.dp, Slate200),
                        ) {
                            Text(
                                text = curveState.regression.equationText(),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = MonoFontFamily,
                                    fontWeight = FontWeight.Medium,
                                    color = Slate700,
                                    fontSize = 10.5.sp,
                                ),
                                modifier = Modifier
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                                    .testTag("equation_badge"),
                            )
                        }
                    }

                    CalibrationCurveChart(
                        elementSymbol = element.symbol,
                        xValues = element.scale,
                        yValues = curveState.plottedAbs,
                        regression = curveState.regression,
                        lineColor = element.lineColor,
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.detail_chart_y_axis),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Slate500,
                                fontSize = 11.sp,
                            ),
                        )
                        Text(
                            text = stringResource(
                                R.string.detail_chart_x_scale,
                                element.scaleMinLabel,
                                element.scaleMaxLabel,
                            ),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Teal700,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 11.sp,
                            ),
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 2.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ChartLegendChip(
                            label = stringResource(R.string.detail_chart_legend_data),
                            color = element.lineColor,
                            isDashed = false,
                        )
                        ChartLegendChip(
                            label = stringResource(R.string.detail_chart_legend_fit),
                            color = element.lineColor.copy(alpha = 0.55f),
                            isDashed = true,
                        )
                    }
                }
            }

            // Linear Regression Metrics Grid (R², Slope, Intercept)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                MetricTile(
                    label = stringResource(R.string.metric_r2_label),
                    value = curveState.regression.formattedR2(),
                    containerColor = Teal50,
                    borderColor = Teal200.copy(alpha = 0.9f),
                    labelColor = Teal700,
                    valueColor = Teal900,
                    tag = "metric_r2",
                    modifier = Modifier.weight(1f),
                )
                MetricTile(
                    label = stringResource(R.string.metric_slope_label),
                    value = curveState.regression.formattedSlope(),
                    containerColor = Slate50,
                    borderColor = Slate200,
                    labelColor = Slate500,
                    valueColor = Slate800,
                    tag = "metric_slope",
                    modifier = Modifier.weight(1f),
                )
                MetricTile(
                    label = stringResource(R.string.metric_intercept_label),
                    value = curveState.regression.formattedIntercept(),
                    containerColor = Slate50,
                    borderColor = Slate200,
                    labelColor = Slate500,
                    valueColor = Slate800,
                    tag = "metric_intercept",
                    modifier = Modifier.weight(1f),
                )
            }

            // Dynamic Linearity Quality Banner
            QualityStatusBanner(
                quality = curveState.regression.quality,
                r2Formatted = curveState.regression.formattedR2(),
            )

            // Absorbance Inputs Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, Slate200),
                shadowElevation = 1.dp,
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.input_section_title),
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = Slate800,
                                    fontWeight = FontWeight.Bold,
                                ),
                            )
                            Text(
                                text = stringResource(R.string.input_section_subtitle),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Slate500,
                                    fontSize = 11.sp,
                                ),
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(10.dp))
                                .background(Slate100)
                                .clickable(
                                    role = Role.Button,
                                    onClick = {
                                        focusManager.clearFocus()
                                        onResetClick()
                                    },
                                )
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                                .testTag("reset_button"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = null,
                                    tint = Slate600,
                                    modifier = Modifier.size(15.dp),
                                )
                                Text(
                                    text = stringResource(R.string.btn_reset),
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = Slate700,
                                        fontWeight = FontWeight.SemiBold,
                                    ),
                                )
                            }
                        }
                    }

                    // 3-column grid of Abs numeric fields
                    val inputRows = element.scale.indices.chunked(3)
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        inputRows.forEach { rowIndices ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                rowIndices.forEach { idx ->
                                    val concLabel = formatScaleValue(element.scale[idx])
                                    val isLast = idx == element.scale.lastIndex
                                    AbsInputField(
                                        concLabel = concLabel,
                                        value = curveState.inputs.getOrElse(idx) { "0.00" },
                                        isLast = isLast,
                                        onValueChange = { onInputChange(idx, it) },
                                        onDone = {
                                            focusManager.clearFocus()
                                            onCalculateClick()
                                        },
                                        tag = "abs_input_$idx",
                                        modifier = Modifier.weight(1f),
                                    )
                                }
                                repeat(3 - rowIndices.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            // Prominent Action Button: Result -> Curve
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp, bottom = 12.dp)
                    .height(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(
                        role = Role.Button,
                        onClick = {
                            focusManager.clearFocus()
                            onCalculateClick()
                        },
                    )
                    .testTag("calculate_button"),
                shape = RoundedCornerShape(16.dp),
                color = Color.Transparent,
                shadowElevation = 6.dp,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(Teal700, Teal600)
                            )
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        if (curveState.hasPendingChanges) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Amber200),
                            )
                        }
                        Text(
                            text = stringResource(R.string.btn_calculate),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontFamily = InterFontFamily,
                                color = PureWhite,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                            ),
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = PureWhite,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChartLegendChip(
    label: String,
    color: Color,
    isDashed: Boolean,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        if (isDashed) {
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(2.dp)
                        .background(color, RoundedCornerShape(1.dp)),
                )
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(2.dp)
                        .background(color, RoundedCornerShape(1.dp)),
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .width(9.dp)
                    .height(2.5.dp)
                    .background(color, RoundedCornerShape(2.dp)),
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = InterFontFamily,
                color = Slate500,
                fontSize = 9.5.sp,
            ),
        )
    }
}

@Composable
private fun MetricTile(
    label: String,
    value: String,
    containerColor: Color,
    borderColor: Color,
    labelColor: Color,
    valueColor: Color,
    tag: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.testTag(tag),
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = InterFontFamily,
                    color = labelColor,
                    fontWeight = FontWeight.Medium,
                    fontSize = 10.5.sp,
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = MonoFontFamily,
                    color = valueColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                ),
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun QualityStatusBanner(
    quality: LinearityQuality,
    r2Formatted: String,
) {
    val targetBg = when (quality) {
        LinearityQuality.EXCELLENT -> Emerald50
        LinearityQuality.MODERATE -> Amber50
        LinearityQuality.POOR -> Rose50
    }
    val targetBorder = when (quality) {
        LinearityQuality.EXCELLENT -> Emerald200
        LinearityQuality.MODERATE -> Amber200
        LinearityQuality.POOR -> Rose200
    }
    val targetText = when (quality) {
        LinearityQuality.EXCELLENT -> Emerald800
        LinearityQuality.MODERATE -> Amber800
        LinearityQuality.POOR -> Rose800
    }
    val targetIconColor = when (quality) {
        LinearityQuality.EXCELLENT -> Emerald700
        LinearityQuality.MODERATE -> Amber700
        LinearityQuality.POOR -> Rose700
    }

    val bg by animateColorAsState(targetValue = targetBg, label = "quality_bg")
    val border by animateColorAsState(targetValue = targetBorder, label = "quality_border")
    val textColor by animateColorAsState(targetValue = targetText, label = "quality_text")
    val iconColor by animateColorAsState(targetValue = targetIconColor, label = "quality_icon")

    val message = when (quality) {
        LinearityQuality.EXCELLENT -> stringResource(R.string.quality_excellent, r2Formatted)
        LinearityQuality.MODERATE -> stringResource(R.string.quality_moderate, r2Formatted)
        LinearityQuality.POOR -> stringResource(R.string.quality_poor, r2Formatted)
    }

    val icon = when (quality) {
        LinearityQuality.EXCELLENT -> Icons.Rounded.Check
        LinearityQuality.MODERATE -> Icons.Rounded.WarningAmber
        LinearityQuality.POOR -> Icons.Rounded.ErrorOutline
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quality_banner"),
        shape = RoundedCornerShape(14.dp),
        color = bg,
        border = BorderStroke(1.dp, border),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = textColor,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 17.sp,
                ),
            )
        }
    }
}

@Composable
private fun AbsInputField(
    concLabel: String,
    value: String,
    isLast: Boolean,
    onValueChange: (String) -> Unit,
    onDone: () -> Unit,
    tag: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(3.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Conc",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = InterFontFamily,
                    color = Slate600,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 11.sp,
                ),
            )
            Text(
                text = concLabel,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = MonoFontFamily,
                    color = Teal700,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                ),
            )
        }

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = {
                Text(
                    text = "0.00",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = MonoFontFamily,
                        color = Slate300,
                    ),
                )
            },
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.SemiBold,
                color = Slate800,
                textAlign = TextAlign.Center,
                fontSize = 14.sp,
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = if (isLast) ImeAction.Done else ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(
                onDone = { onDone() },
            ),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = PureWhite,
                unfocusedContainerColor = Slate50,
                focusedBorderColor = Teal700,
                unfocusedBorderColor = Slate300,
                cursorColor = Teal700,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(tag),
        )
    }
}
