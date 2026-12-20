package com.example.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber600
import com.example.ui.theme.Amber700
import com.example.ui.theme.Amber200
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo700
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.Rose700
import com.example.ui.theme.Sky200
import com.example.ui.theme.Sky50
import com.example.ui.theme.Sky600
import com.example.ui.theme.Sky700
import com.example.ui.theme.Teal200
import com.example.ui.theme.Teal50
import com.example.ui.theme.Teal600
import com.example.ui.theme.Teal700
import com.example.ui.theme.Violet200
import com.example.ui.theme.Violet50
import com.example.ui.theme.Violet600
import com.example.ui.theme.Violet700

@Immutable
data class ElementSpec(
    val symbol: String,
    val nameBn: String,
    val nameEn: String,
    val scale: List<Double>,
    val defaultAbs: List<Double>,
    val lineColor: Color,
    val bgSoft: Color,
    val borderSoft: Color,
    val textAccent: Color,
    val badgeBg: Color,
) {
    val scaleMinLabel: String get() = formatScaleValue(scale.first())
    val scaleMaxLabel: String get() = formatScaleValue(scale.last())
    val scaleRangeJoined: String get() = scale.joinToString(" - ") { formatScaleValue(it) }
}

fun formatScaleValue(value: Double): String {
    return if (value % 1.0 == 0.0) {
        value.toLong().toString()
    } else {
        value.toString()
    }
}

object ElementCatalog {
    val all: List<ElementSpec> = listOf(
        ElementSpec(
            symbol = "Na",
            nameBn = "সোডিয়াম",
            nameEn = "Sodium (Na)",
            scale = listOf(0.0, 1.0, 2.0, 3.0),
            defaultAbs = listOf(0.00, 0.19, 0.38, 0.56),
            lineColor = Sky600,
            bgSoft = Sky50,
            borderSoft = Sky200,
            textAccent = Sky700,
            badgeBg = Sky600,
        ),
        ElementSpec(
            symbol = "K",
            nameBn = "পটাশিয়াম",
            nameEn = "Potassium (K / Al)",
            scale = listOf(0.0, 1.0, 2.0, 3.0),
            defaultAbs = listOf(0.00, 0.24, 0.47, 0.72),
            lineColor = Violet600,
            bgSoft = Violet50,
            borderSoft = Violet200,
            textAccent = Violet700,
            badgeBg = Violet600,
        ),
        ElementSpec(
            symbol = "Cu",
            nameBn = "তামা / কপার",
            nameEn = "Copper (Cu / Mn)",
            scale = listOf(0.0, 0.4, 0.6, 0.8, 1.0, 2.0),
            defaultAbs = listOf(0.00, 0.12, 0.18, 0.25, 0.31, 0.61),
            lineColor = Amber600,
            bgSoft = Amber50,
            borderSoft = Amber200,
            textAccent = Amber700,
            badgeBg = Amber600,
        ),
        ElementSpec(
            symbol = "Fe",
            nameBn = "লোহা / আয়রন",
            nameEn = "Iron (Fe)",
            scale = listOf(0.0, 1.0, 2.0, 3.0, 4.0),
            defaultAbs = listOf(0.00, 0.15, 0.31, 0.46, 0.60),
            lineColor = Rose600,
            bgSoft = Rose50,
            borderSoft = Rose200,
            textAccent = Rose700,
            badgeBg = Rose600,
        ),
        ElementSpec(
            symbol = "Zn",
            nameBn = "দস্তা / জিঙ্ক",
            nameEn = "Zinc (Zn)",
            scale = listOf(0.0, 0.4, 0.6, 0.8, 1.0),
            defaultAbs = listOf(0.00, 0.16, 0.24, 0.33, 0.41),
            lineColor = Teal700,
            bgSoft = Teal50,
            borderSoft = Teal200,
            textAccent = Teal700,
            badgeBg = Teal600,
        ),
        ElementSpec(
            symbol = "Se",
            nameBn = "সেলেনিয়াম",
            nameEn = "Selenium (Se)",
            scale = listOf(0.0, 5.0, 10.0, 15.0, 20.0, 25.0, 30.0),
            defaultAbs = listOf(0.00, 0.09, 0.18, 0.27, 0.35, 0.44, 0.54),
            lineColor = Indigo600,
            bgSoft = Indigo50,
            borderSoft = Indigo200,
            textAccent = Indigo700,
            badgeBg = Indigo600,
        ),
    )
}
