package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ElementSpec
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Teal100
import com.example.ui.theme.Teal600
import com.example.ui.theme.Teal700

@Composable
fun CurveCheckTopBar(
    selectedElement: ElementSpec?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color.Transparent,
        shadowElevation = 4.dp,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Teal700, Teal600)
                    )
                )
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 12.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AnimatedContent(
                    targetState = selectedElement != null,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "header_leading_icon",
                ) { showBack ->
                    if (showBack) {
                        val backCd = stringResource(R.string.cd_back_home)
                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable(
                                    role = Role.Button,
                                    onClick = onBackClick,
                                )
                                .semantics { contentDescription = backCd }
                                .testTag("back_button"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(PureWhite.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = null,
                                    tint = PureWhite,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                        }
                    } else {
                        val logoCd = stringResource(R.string.cd_app_logo)
                        Box(
                            modifier = Modifier
                                .padding(4.dp)
                                .size(42.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(PureWhite.copy(alpha = 0.16f))
                                .semantics { contentDescription = logoCd },
                            contentAlignment = Alignment.Center,
                        ) {
                            MiniHeaderLogoCanvas(modifier = Modifier.size(26.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    val title = if (selectedElement != null) {
                        stringResource(
                            R.string.detail_header_title,
                            selectedElement.symbol,
                            selectedElement.nameBn,
                        )
                    } else {
                        stringResource(R.string.app_name)
                    }
                    val subtitle = if (selectedElement != null) {
                        stringResource(
                            R.string.detail_header_subtitle,
                            selectedElement.scaleRangeJoined,
                        )
                    } else {
                        stringResource(R.string.app_subtitle)
                    }

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = PureWhite,
                            fontWeight = FontWeight.Bold,
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Teal100,
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniHeaderLogoCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(
            width = 2.4.dp.toPx(),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round,
        )

        // Baseline axis
        drawLine(
            color = PureWhite.copy(alpha = 0.9f),
            start = Offset(w * 0.12f, h * 0.84f),
            end = Offset(w * 0.88f, h * 0.84f),
            strokeWidth = 2.2.dp.toPx(),
            cap = StrokeCap.Round,
        )

        // Rising curve path
        val curvePath = Path().apply {
            moveTo(w * 0.14f, h * 0.66f)
            lineTo(w * 0.36f, h * 0.44f)
            lineTo(w * 0.56f, h * 0.56f)
            lineTo(w * 0.86f, h * 0.18f)
        }
        drawPath(
            path = curvePath,
            color = PureWhite,
            style = stroke,
        )
    }
}
