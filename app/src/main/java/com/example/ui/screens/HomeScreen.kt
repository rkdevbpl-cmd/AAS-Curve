package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ElementSpec
import com.example.ui.ElementCurveState
import com.example.ui.components.MiniSparklineCanvas
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate50
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Teal50
import com.example.ui.theme.Teal700

@Composable
fun HomeScreen(
    elements: List<ElementSpec>,
    curveStates: Map<String, ElementCurveState>,
    onElementClick: (ElementSpec) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .verticalScroll(rememberScrollState())
            .windowInsetsPadding(WindowInsets.navigationBars),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Section Heading
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = stringResource(R.string.home_section_title),
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = Slate800,
                        fontWeight = FontWeight.Bold,
                    ),
                )
                Text(
                    text = stringResource(R.string.home_section_subtitle),
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Slate500,
                    ),
                )
            }

            // Adaptive Grid: 2 columns on compact phones, 3 columns on wide screens
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val columns = if (maxWidth >= 560.dp) 3 else 2
                val rows = elements.chunked(columns)

                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    rows.forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            rowItems.forEach { element ->
                                val elementState = curveStates[element.symbol]
                                ElementGridCard(
                                    element = element,
                                    curveState = elementState,
                                    onClick = { onElementClick(element) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            repeat(columns - rowItems.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Lab Info Footer Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Slate50,
                border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(11.dp))
                            .background(Teal50),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = null,
                            tint = Teal700,
                            modifier = Modifier.size(20.dp),
                        )
                    }

                    val footerText = buildAnnotatedString {
                        append(stringResource(R.string.home_footer_prefix))
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Slate800)) {
                            append(stringResource(R.string.home_footer_r2))
                        }
                        append(stringResource(R.string.home_footer_mid1))
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Slate800)) {
                            append(stringResource(R.string.home_footer_slope))
                        }
                        append(stringResource(R.string.home_footer_mid2))
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Slate800)) {
                            append(stringResource(R.string.home_footer_intercept))
                        }
                        append(stringResource(R.string.home_footer_suffix))
                    }

                    Text(
                        text = footerText,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Slate600,
                            lineHeight = 17.sp,
                        ),
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun ElementGridCard(
    element: ElementSpec,
    curveState: ElementCurveState?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cardCd = stringResource(R.string.cd_open_element, element.nameEn)
    val plottedY = curveState?.plottedAbs ?: element.defaultAbs
    val r2Label = curveState?.regression?.formattedR2()

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(role = Role.Button, onClick = onClick)
            .semantics { contentDescription = cardCd }
            .testTag("element_card_${element.symbol.lowercase()}"),
        shape = RoundedCornerShape(18.dp),
        color = element.bgSoft,
        border = BorderStroke(1.5.dp, element.borderSoft),
        tonalElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Top Row: Symbol badge + Mini Curve Sparkline
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Surface(
                    modifier = Modifier.size(46.dp),
                    shape = RoundedCornerShape(13.dp),
                    color = element.badgeBg,
                    shadowElevation = 2.dp,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = element.symbol,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = InterFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = PureWhite,
                                fontSize = 18.sp,
                            ),
                        )
                    }
                }

                MiniSparklineCanvas(
                    xValues = element.scale,
                    yValues = plottedY,
                    lineColor = element.textAccent,
                    modifier = Modifier
                        .width(44.dp)
                        .height(30.dp)
                        .padding(top = 4.dp),
                )
            }

            // Middle: Bengali & English Element Names
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = element.nameBn,
                    style = MaterialTheme.typography.titleSmall.copy(
                        color = Slate900,
                        fontWeight = FontWeight.Bold,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = element.nameEn,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = InterFontFamily,
                        color = Slate500,
                        fontSize = 11.sp,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (r2Label != null) {
                    Text(
                        text = "R² = $r2Label",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            color = element.textAccent.copy(alpha = 0.9f),
                            fontSize = 10.sp,
                        ),
                        maxLines = 1,
                    )
                }
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = Slate200.copy(alpha = 0.75f),
            )

            // Bottom Row: Scale range + Open CTA
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(
                        R.string.home_card_scale,
                        element.scaleMinLabel,
                        element.scaleMaxLabel,
                    ),
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = element.textAccent,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 10.5.sp,
                    ),
                    maxLines = 1,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(1.dp),
                ) {
                    Text(
                        text = stringResource(R.string.home_card_open),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Slate700,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                        ),
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        tint = Slate700,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}
