package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.example.model.KolamDesign
import com.example.model.KolamDesignType
import com.example.model.PulliGridType
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.RangoliEmerald
import com.example.ui.theme.RangoliKaavi
import com.example.ui.theme.RangoliKumkum
import com.example.ui.theme.RangoliMagenta
import com.example.ui.theme.RangoliPeacock
import com.example.ui.theme.RangoliTurmeric
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

private data class RecorderCacheKey(
    val designId: String,
    val width: Float,
    val height: Float,
    val showPulliDots: Boolean,
    val showColors: Boolean,
    val traceStencilAlpha: Float
)

private class CachedKolamRecorder {
    var key: RecorderCacheKey? = null
    var recorder: KolamSketchRecorder? = null
}

@Composable
fun KolamVectorCanvas(
    design: KolamDesign,
    modifier: Modifier = Modifier,
    visibleStep: Int = 5,
    activeStepProgress: Float = 1f,
    showPulliDots: Boolean = true,
    showColors: Boolean = true,
    showChalkTip: Boolean = false,
    traceStencilAlpha: Float = 1f
) {
    val cache = remember(design.id) { CachedKolamRecorder() }

    Canvas(modifier = modifier.fillMaxSize()) {
        if (size.width <= 1f || size.height <= 1f) return@Canvas

        val currentKey = RecorderCacheKey(
            designId = design.id,
            width = size.width,
            height = size.height,
            showPulliDots = showPulliDots,
            showColors = showColors,
            traceStencilAlpha = traceStencilAlpha
        )

        val recorder = if (cache.key == currentKey && cache.recorder != null) {
            cache.recorder!!
        } else {
            buildKolamRecorder(
                design = design,
                width = size.width,
                height = size.height,
                showPulliDots = showPulliDots,
                showColors = showColors,
                traceStencilAlpha = traceStencilAlpha
            ).also {
                cache.key = currentKey
                cache.recorder = it
            }
        }

        recorder.render(
            drawScope = this,
            visibleStep = visibleStep,
            activeStepProgress = activeStepProgress,
            showChalkTip = showChalkTip
        )
    }
}

private fun buildKolamRecorder(
    design: KolamDesign,
    width: Float,
    height: Float,
    showPulliDots: Boolean,
    showColors: Boolean,
    traceStencilAlpha: Float
): KolamSketchRecorder {
    val rec = KolamSketchRecorder()
    val side = min(width, height)
    val pad = side * 0.11f
    val drawSize = side - pad * 2f
    val left = (width - drawSize) / 2f
    val top = (height - drawSize) / 2f
    val cx = width / 2f
    val cy = height / 2f
    val radius = drawSize / 2f
    val strokeThin = (side * 0.0085f).coerceAtLeast(1.8f)
    val strokeMain = (side * 0.015f).coerceAtLeast(2.8f)
    val strokeBold = (side * 0.022f).coerceAtLeast(3.8f)

    val chalk = ChalkWhite.copy(alpha = traceStencilAlpha)
    val gold = RangoliTurmeric.copy(alpha = traceStencilAlpha * 0.92f)
    val red = RangoliKumkum.copy(alpha = traceStencilAlpha * 0.92f)
    val green = RangoliEmerald.copy(alpha = traceStencilAlpha * 0.92f)
    val teal = RangoliPeacock.copy(alpha = traceStencilAlpha * 0.92f)
    val magenta = RangoliMagenta.copy(alpha = traceStencilAlpha * 0.90f)
    val kaavi = RangoliKaavi.copy(alpha = traceStencilAlpha * 0.95f)

    // Step 1: Pulli Dot Grid
    if (showPulliDots) {
        recordPulliGrid(
            rec = rec,
            gridType = design.gridType,
            left = left,
            top = top,
            drawSize = drawSize,
            dotColor = chalk.copy(alpha = traceStencilAlpha * 0.78f),
            dotRadius = (side * 0.011f).coerceAtLeast(2.5f)
        )
    }

    // Steps 2..5: Design-specific layered recording
    val recipe = design.recipe
    if (recipe != null) {
        recordParametricKolam(
            rec = rec,
            recipe = recipe,
            cx = cx,
            cy = cy,
            r = radius,
            strokeMain = strokeMain,
            strokeThin = strokeThin,
            showColors = showColors,
            traceAlpha = traceStencilAlpha,
            chalk = chalk,
            gold = gold,
            red = red,
            green = green,
            teal = teal,
            magenta = magenta,
            kaavi = kaavi
        )
        return rec
    }

    when (design.designType) {
        KolamDesignType.PONGAL_PAANAI -> recordPongalPaanai(
            rec, cx, cy, radius, strokeMain, strokeThin, strokeBold,
            showColors, chalk, gold, red, green, kaavi
        )
        KolamDesignType.SURYA_MANDALA -> recordSuryaMandala(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.THAMARAI_SIKKU -> recordThamaraiSikku(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.KUTHU_VILAKKU -> recordKuthuVilakku(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, green, kaavi
        )
        KolamDesignType.MAATTU_NANDI -> recordMaattuNandi(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, green, kaavi
        )
        KolamDesignType.MAYIL_RANGOLI -> recordMayilRangoli(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, green, teal, magenta, kaavi
        )
        KolamDesignType.VASAL_PADI -> recordVasalPadi(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.KAANUM_POOKOLAM -> recordKaanumPookolam(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, green, magenta, kaavi
        )
        KolamDesignType.SANGU_CHAKRA -> recordSanguChakra(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.NEL_KATHIR_KALASH -> recordNelKathirKalash(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, green, kaavi
        )
        KolamDesignType.NATCHATHIRA_3X3 -> recordNatchathira3x3(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.NANGU_PULLI_POO -> recordNanguPulliPoo(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.VETRILAIPOO_531 -> recordVetrilaipoo531(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, green, kaavi
        )
        KolamDesignType.CHINNA_THAMARAI_531 -> recordChinnaThamarai531(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, magenta, kaavi
        )
        KolamDesignType.AINTHU_PULLI_NELI -> recordAinthuPulliNeli(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.VAIRAM_DIAMOND_531 -> recordVairamDiamond531(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.KILI_MOOKKU_4X4 -> recordKiliMookku4x4(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, green, kaavi
        )
        KolamDesignType.THENNAI_STAR_5X5 -> recordThennaiStar5x5(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.MUKKONA_PADI_5X5 -> recordMukkonaPadi5x5(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.MANI_PULLI_5X5 -> recordManiPulli5x5(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        KolamDesignType.VANNATHUPOOCHI_531 -> recordVannathupoochi531(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, teal, magenta, kaavi
        )
        KolamDesignType.OTHAI_CHAKRA_3X3 -> recordOthaiChakra3x3(
            rec, cx, cy, radius, strokeMain, strokeThin,
            showColors, chalk, gold, red, kaavi
        )
        null -> Unit
    }

    return rec
}

private fun recordPulliGrid(
    rec: KolamSketchRecorder,
    gridType: PulliGridType,
    left: Float,
    top: Float,
    drawSize: Float,
    dotColor: Color,
    dotRadius: Float
) {
    rec.beginStep(1)
    when (gridType) {
        PulliGridType.NER_3X3 -> recordRectDots(rec, 3, left, top, drawSize, dotColor, dotRadius * 1.2f)
        PulliGridType.NER_4X4 -> recordRectDots(rec, 4, left, top, drawSize, dotColor, dotRadius * 1.1f)
        PulliGridType.NER_5X5 -> recordRectDots(rec, 5, left, top, drawSize, dotColor, dotRadius)
        PulliGridType.NER_6X6 -> recordRectDots(rec, 6, left, top, drawSize, dotColor, dotRadius * 0.95f)
        PulliGridType.NER_7X7 -> recordRectDots(rec, 7, left, top, drawSize, dotColor, dotRadius)
        PulliGridType.NER_8X8 -> recordRectDots(rec, 8, left, top, drawSize, dotColor, dotRadius * 0.9f)
        PulliGridType.NER_9X9 -> recordRectDots(rec, 9, left, top, drawSize, dotColor, dotRadius * 0.85f)
        PulliGridType.IDUKKU_5X5 -> recordDiamondDots(rec, listOf(1, 3, 5, 3, 1), left, top, drawSize, dotColor, dotRadius)
        PulliGridType.DIAMOND_7 -> recordDiamondDots(rec, listOf(1, 3, 5, 7, 5, 3, 1), left, top, drawSize, dotColor, dotRadius)
        PulliGridType.DIAMOND_9 -> recordDiamondDots(rec, listOf(1, 3, 5, 7, 9, 7, 5, 3, 1), left, top, drawSize, dotColor, dotRadius * 0.9f)
        PulliGridType.CONCENTRIC_8 -> recordConcentricDots(rec, 8, left, top, drawSize, dotColor, dotRadius)
        PulliGridType.CONCENTRIC_12 -> recordConcentricDots(rec, 12, left, top, drawSize, dotColor, dotRadius * 0.92f)
    }
}

private fun recordDiamondDots(
    rec: KolamSketchRecorder,
    rows: List<Int>,
    left: Float,
    top: Float,
    drawSize: Float,
    dotColor: Color,
    dotRadius: Float
) {
    val step = drawSize / (rows.size - 1).toFloat()
    val cx = left + drawSize / 2f
    rows.forEachIndexed { rIdx, count ->
        val y = top + rIdx * step
        val startX = cx - ((count - 1) * step) / 2f
        for (c in 0 until count) {
            rec.dot(dotColor, dotRadius, Offset(startX + c * step, y))
        }
    }
}

private fun recordConcentricDots(
    rec: KolamSketchRecorder,
    rays: Int,
    left: Float,
    top: Float,
    drawSize: Float,
    dotColor: Color,
    dotRadius: Float
) {
    val cx = left + drawSize / 2f
    val cy = top + drawSize / 2f
    val r = drawSize / 2f
    rec.dot(dotColor, dotRadius * 1.2f, Offset(cx, cy))
    for (ring in listOf(0.38f, 0.72f)) {
        for (i in 0 until rays) {
            val angle = (i * (360.0 / rays)) * PI / 180.0
            rec.dot(
                dotColor,
                dotRadius,
                Offset(
                    cx + (r * ring * cos(angle)).toFloat(),
                    cy + (r * ring * sin(angle)).toFloat()
                )
            )
        }
    }
}

private fun recordRectDots(
    rec: KolamSketchRecorder,
    n: Int,
    left: Float,
    top: Float,
    drawSize: Float,
    dotColor: Color,
    dotRadius: Float
) {
    val step = drawSize / (n - 1).toFloat()
    for (r in 0 until n) {
        for (c in 0 until n) {
            rec.dot(
                color = dotColor,
                radius = dotRadius,
                center = Offset(left + c * step, top + r * step)
            )
        }
    }
}
