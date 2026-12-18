package com.example.ui.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import com.example.model.CenterMotif
import com.example.model.KolamPaletteTheme
import com.example.model.KolamRecipe
import com.example.model.MiddlePattern
import com.example.model.OuterBorder
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class RecipeColors(
    val primaryFill: Color,
    val secondaryFill: Color,
    val borderAccent: Color
)

private fun resolveRecipeColors(
    theme: KolamPaletteTheme,
    alpha: Float,
    gold: Color,
    red: Color,
    green: Color,
    teal: Color,
    magenta: Color,
    kaavi: Color
): RecipeColors = when (theme) {
    KolamPaletteTheme.PONGAL_CLASSIC -> RecipeColors(
        primaryFill = gold.copy(alpha = 0.28f * alpha),
        secondaryFill = red.copy(alpha = 0.24f * alpha),
        borderAccent = kaavi
    )
    KolamPaletteTheme.MAYIL_TEAL -> RecipeColors(
        primaryFill = teal.copy(alpha = 0.30f * alpha),
        secondaryFill = green.copy(alpha = 0.26f * alpha),
        borderAccent = gold
    )
    KolamPaletteTheme.MARIGOLD_FEST -> RecipeColors(
        primaryFill = gold.copy(alpha = 0.34f * alpha),
        secondaryFill = green.copy(alpha = 0.24f * alpha),
        borderAccent = red
    )
    KolamPaletteTheme.JASMINE_KAAVI -> RecipeColors(
        primaryFill = kaavi.copy(alpha = 0.20f * alpha),
        secondaryFill = red.copy(alpha = 0.22f * alpha),
        borderAccent = kaavi
    )
    KolamPaletteTheme.LOTUS_ROSE -> RecipeColors(
        primaryFill = magenta.copy(alpha = 0.28f * alpha),
        secondaryFill = gold.copy(alpha = 0.24f * alpha),
        borderAccent = kaavi
    )
    KolamPaletteTheme.HARVEST_GREEN -> RecipeColors(
        primaryFill = green.copy(alpha = 0.28f * alpha),
        secondaryFill = gold.copy(alpha = 0.26f * alpha),
        borderAccent = kaavi
    )
}

fun recordParametricKolam(
    rec: KolamSketchRecorder,
    recipe: KolamRecipe,
    cx: Float,
    cy: Float,
    r: Float,
    strokeMain: Float,
    strokeThin: Float,
    showColors: Boolean,
    traceAlpha: Float,
    chalk: Color,
    gold: Color,
    red: Color,
    green: Color,
    teal: Color,
    magenta: Color,
    kaavi: Color
) {
    val colors = resolveRecipeColors(recipe.palette, traceAlpha, gold, red, green, teal, magenta, kaavi)
    val folds = recipe.folds.coerceAtLeast(4)
    val stepDeg = 360f / folds.toFloat()

    // Step 2: Center Motif
    rec.beginStep(2)
    recordCenterMotif(
        rec = rec,
        recipe = recipe,
        cx = cx,
        cy = cy,
        r = r * recipe.innerScale,
        folds = folds,
        stepDeg = stepDeg,
        strokeMain = strokeMain,
        strokeThin = strokeThin,
        showColors = showColors,
        chalk = chalk,
        colors = colors
    )

    // Step 3: Middle Pattern
    rec.beginStep(3)
    recordMiddlePattern(
        rec = rec,
        recipe = recipe,
        cx = cx,
        cy = cy,
        r = r,
        folds = folds,
        stepDeg = stepDeg,
        strokeMain = strokeMain,
        strokeThin = strokeThin,
        showColors = showColors,
        chalk = chalk,
        colors = colors
    )

    // Step 4: Outer Border
    rec.beginStep(4)
    recordOuterBorder(
        rec = rec,
        recipe = recipe,
        cx = cx,
        cy = cy,
        r = r,
        folds = folds,
        stepDeg = stepDeg,
        strokeMain = strokeMain,
        strokeThin = strokeThin,
        showColors = showColors,
        chalk = chalk,
        colors = colors
    )

    // Step 5: Kaavi & Center Kumkum Jewel Finishing
    rec.beginStep(5)
    val accent = if (showColors) colors.borderAccent else chalk
    rec.strokeCircle(accent, r * 0.96f, Offset(cx, cy), strokeThin * 1.15f)
    rec.fillCircle(accent, r * 0.085f, Offset(cx, cy))
    rec.fillCircle(chalk, r * 0.032f, Offset(cx, cy))
}

private fun recordCenterMotif(
    rec: KolamSketchRecorder,
    recipe: KolamRecipe,
    cx: Float,
    cy: Float,
    r: Float,
    folds: Int,
    stepDeg: Float,
    strokeMain: Float,
    strokeThin: Float,
    showColors: Boolean,
    chalk: Color,
    colors: RecipeColors
) {
    when (recipe.center) {
        CenterMotif.LOTUS_BUD -> {
            rec.strokeCircle(chalk, r * 0.16f, Offset(cx, cy), strokeMain)
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    val petal = Path().apply {
                        moveTo(cx - r * 0.08f, cy - r * 0.16f)
                        quadraticTo(cx, cy - r * 0.42f, cx + r * 0.08f, cy - r * 0.16f)
                    }
                    if (showColors) rec.fillPath(petal, colors.primaryFill)
                    rec.strokePath(petal, chalk, strokeThin, join = StrokeJoin.Round)
                }
            }
        }
        CenterMotif.SOLAR_WHEEL -> {
            if (showColors) rec.fillCircle(colors.primaryFill, r * 0.28f, Offset(cx, cy))
            rec.strokeCircle(chalk, r * 0.28f, Offset(cx, cy), strokeMain)
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    rec.line(chalk, Offset(cx, cy - r * 0.10f), Offset(cx, cy - r * 0.34f), strokeThin)
                }
            }
        }
        CenterMotif.CHAKRA_STAR -> {
            val path = Path()
            val pts = folds * 2
            for (i in 0 until pts) {
                val rad = (recipe.rotationOffsetDeg + i * (360f / pts)) * PI / 180.0
                val dist = if (i % 2 == 0) r * 0.36f else r * 0.17f
                val px = cx + (dist * cos(rad)).toFloat()
                val py = cy + (dist * sin(rad)).toFloat()
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            path.close()
            if (showColors) rec.fillPath(path, colors.primaryFill)
            rec.strokePath(path, chalk, strokeMain, join = StrokeJoin.Miter)
        }
        CenterMotif.SIKKU_KNOT -> {
            for (i in 0 until 2) {
                rec.rotated(recipe.rotationOffsetDeg + i * 90f, Offset(cx, cy)) {
                    rec.strokeOval(
                        color = chalk,
                        topLeft = Offset(cx - r * 0.15f, cy - r * 0.36f),
                        size = Size(r * 0.30f, r * 0.72f),
                        strokeWidth = strokeMain
                    )
                }
            }
        }
        CenterMotif.DIAMOND_CORE -> {
            val d = r * 0.32f
            val path = Path().apply {
                moveTo(cx, cy - d)
                lineTo(cx + d, cy)
                lineTo(cx, cy + d)
                lineTo(cx - d, cy)
                close()
            }
            if (showColors) rec.fillPath(path, colors.primaryFill)
            rec.strokePath(path, chalk, strokeMain)
            rec.strokeRect(chalk, Offset(cx - d * 0.5f, cy - d * 0.5f), Size(d, d), strokeThin)
        }
        CenterMotif.SPIRAL_CONCH -> {
            rec.strokeCircle(chalk, r * 0.30f, Offset(cx, cy), strokeThin)
            val spiral = Path().apply {
                moveTo(cx, cy)
                cubicTo(cx + r * 0.12f, cy - r * 0.08f, cx + r * 0.14f, cy + r * 0.14f, cx - r * 0.04f, cy + r * 0.15f)
                cubicTo(cx - r * 0.22f, cy + r * 0.14f, cx - r * 0.18f, cy - r * 0.22f, cx + r * 0.08f, cy - r * 0.22f)
            }
            rec.strokePath(spiral, chalk, strokeMain, cap = StrokeCap.Round)
        }
        CenterMotif.SQUARE_KATTAM -> {
            val sq = r * 0.26f
            rec.strokeRect(chalk, Offset(cx - sq, cy - sq), Size(sq * 2f, sq * 2f), strokeMain)
            rec.rotated(45f, Offset(cx, cy)) {
                if (showColors) rec.fillRect(colors.primaryFill, Offset(cx - sq, cy - sq), Size(sq * 2f, sq * 2f))
                rec.strokeRect(chalk, Offset(cx - sq, cy - sq), Size(sq * 2f, sq * 2f), strokeMain)
            }
        }
        CenterMotif.FLOWER_ROSETTE -> {
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    val c = Offset(cx, cy - r * 0.22f)
                    if (showColors) rec.fillCircle(colors.primaryFill, r * 0.11f, c)
                    rec.strokeCircle(chalk, r * 0.11f, c, strokeThin)
                }
            }
        }
        CenterMotif.CROSS_PETAL -> {
            for (i in 0 until 4) {
                rec.rotated(recipe.rotationOffsetDeg + i * 90f, Offset(cx, cy)) {
                    val loop = Path().apply {
                        moveTo(cx, cy)
                        cubicTo(cx - r * 0.18f, cy - r * 0.24f, cx - r * 0.12f, cy - r * 0.42f, cx, cy - r * 0.36f)
                        cubicTo(cx + r * 0.12f, cy - r * 0.42f, cx + r * 0.18f, cy - r * 0.24f, cx, cy)
                    }
                    if (showColors) rec.fillPath(loop, colors.primaryFill)
                    rec.strokePath(loop, chalk, strokeMain, join = StrokeJoin.Round)
                }
            }
        }
        CenterMotif.SUNBURST_CORE -> {
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    val ray = Path().apply {
                        moveTo(cx - r * 0.06f, cy - r * 0.14f)
                        lineTo(cx, cy - r * 0.38f)
                        lineTo(cx + r * 0.06f, cy - r * 0.14f)
                        close()
                    }
                    if (showColors) rec.fillPath(ray, colors.primaryFill)
                    rec.strokePath(ray, chalk, strokeThin)
                }
            }
        }
    }
}

private fun recordMiddlePattern(
    rec: KolamSketchRecorder,
    recipe: KolamRecipe,
    cx: Float,
    cy: Float,
    r: Float,
    folds: Int,
    stepDeg: Float,
    strokeMain: Float,
    strokeThin: Float,
    showColors: Boolean,
    chalk: Color,
    colors: RecipeColors
) {
    for (i in 0 until folds) {
        rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
            when (recipe.middle) {
                MiddlePattern.INTERLOCKING_LOOPS -> {
                    val loop = Path().apply {
                        moveTo(cx - r * 0.18f, cy - r * 0.36f)
                        cubicTo(cx - r * 0.28f, cy - r * 0.82f, cx + r * 0.28f, cy - r * 0.82f, cx + r * 0.18f, cy - r * 0.36f)
                    }
                    if (showColors) rec.fillPath(loop, colors.secondaryFill)
                    rec.strokePath(loop, chalk, strokeMain, cap = StrokeCap.Round)
                }
                MiddlePattern.PETAL_CROWN -> {
                    val petal = Path().apply {
                        moveTo(cx - r * 0.14f, cy - r * 0.36f)
                        cubicTo(cx - r * 0.24f, cy - r * 0.64f, cx, cy - r * 0.80f, cx, cy - r * 0.82f)
                        cubicTo(cx, cy - r * 0.80f, cx + r * 0.24f, cy - r * 0.64f, cx + r * 0.14f, cy - r * 0.36f)
                    }
                    if (showColors) rec.fillPath(petal, colors.secondaryFill)
                    rec.strokePath(petal, chalk, strokeMain, join = StrokeJoin.Round)
                }
                MiddlePattern.WAVE_RIBBONS -> {
                    val wave = Path().apply {
                        moveTo(cx - r * 0.28f, cy - r * 0.42f)
                        cubicTo(cx - r * 0.12f, cy - r * 0.78f, cx + r * 0.12f, cy - r * 0.48f, cx + r * 0.28f, cy - r * 0.74f)
                    }
                    rec.strokePath(wave, chalk, strokeMain, cap = StrokeCap.Round)
                }
                MiddlePattern.STEPPED_GOPURAM -> {
                    val stepPath = Path().apply {
                        moveTo(cx - r * 0.20f, cy - r * 0.38f)
                        lineTo(cx - r * 0.20f, cy - r * 0.56f)
                        lineTo(cx - r * 0.10f, cy - r * 0.56f)
                        lineTo(cx - r * 0.10f, cy - r * 0.74f)
                        lineTo(cx + r * 0.10f, cy - r * 0.74f)
                        lineTo(cx + r * 0.10f, cy - r * 0.56f)
                        lineTo(cx + r * 0.20f, cy - r * 0.56f)
                        lineTo(cx + r * 0.20f, cy - r * 0.38f)
                    }
                    if (showColors) rec.fillPath(stepPath, colors.secondaryFill)
                    rec.strokePath(stepPath, chalk, strokeMain, join = StrokeJoin.Miter)
                }
                MiddlePattern.PEACOCK_PLUMES -> {
                    val plume = Path().apply {
                        moveTo(cx, cy - r * 0.34f)
                        cubicTo(cx - r * 0.20f, cy - r * 0.52f, cx - r * 0.16f, cy - r * 0.78f, cx, cy - r * 0.82f)
                        cubicTo(cx + r * 0.16f, cy - r * 0.78f, cx + r * 0.20f, cy - r * 0.52f, cx, cy - r * 0.34f)
                    }
                    if (showColors) rec.fillPath(plume, colors.secondaryFill)
                    rec.strokePath(plume, chalk, strokeThin, join = StrokeJoin.Round)
                    rec.fillCircle(
                        if (showColors) colors.borderAccent else chalk,
                        r * 0.045f,
                        Offset(cx, cy - r * 0.66f)
                    )
                }
                MiddlePattern.DIAGONAL_LATTICE -> {
                    val linePath = Path().apply {
                        moveTo(cx - r * 0.24f, cy - r * 0.36f)
                        lineTo(cx, cy - r * 0.78f)
                        lineTo(cx + r * 0.24f, cy - r * 0.36f)
                    }
                    if (showColors) rec.fillPath(linePath, colors.secondaryFill)
                    rec.strokePath(linePath, chalk, strokeMain, join = StrokeJoin.Miter)
                }
                MiddlePattern.TEARDROP_RING -> {
                    val drop = Path().apply {
                        moveTo(cx, cy - r * 0.78f)
                        cubicTo(cx + r * 0.14f, cy - r * 0.58f, cx + r * 0.10f, cy - r * 0.38f, cx, cy - r * 0.38f)
                        cubicTo(cx - r * 0.10f, cy - r * 0.38f, cx - r * 0.14f, cy - r * 0.58f, cx, cy - r * 0.78f)
                    }
                    if (showColors) rec.fillPath(drop, colors.secondaryFill)
                    rec.strokePath(drop, chalk, strokeMain, join = StrokeJoin.Round)
                }
                MiddlePattern.HEART_VINE -> {
                    val heart = Path().apply {
                        moveTo(cx, cy - r * 0.38f)
                        cubicTo(cx - r * 0.28f, cy - r * 0.54f, cx - r * 0.18f, cy - r * 0.80f, cx, cy - r * 0.66f)
                        cubicTo(cx + r * 0.18f, cy - r * 0.80f, cx + r * 0.28f, cy - r * 0.54f, cx, cy - r * 0.38f)
                    }
                    if (showColors) rec.fillPath(heart, colors.secondaryFill)
                    rec.strokePath(heart, chalk, strokeMain, join = StrokeJoin.Round)
                }
                MiddlePattern.STAR_POLYGON -> {
                    val radNext = (stepDeg * 1.5f) * PI / 180.0
                    val p1 = Offset(cx, cy - r * 0.78f)
                    val p2 = Offset(
                        cx + (r * 0.52f * sin(radNext)).toFloat(),
                        cy - (r * 0.52f * cos(radNext)).toFloat()
                    )
                    rec.line(chalk, p1, p2, strokeMain, cap = StrokeCap.Round)
                }
                MiddlePattern.CURL_PINWHEEL -> {
                    val arm = Path().apply {
                        moveTo(cx, cy - r * 0.34f)
                        cubicTo(cx + r * 0.24f, cy - r * 0.44f, cx + r * 0.30f, cy - r * 0.78f, cx + r * 0.08f, cy - r * 0.76f)
                    }
                    rec.strokePath(arm, chalk, strokeMain, cap = StrokeCap.Round)
                    rec.strokeCircle(chalk, r * 0.035f, Offset(cx + r * 0.08f, cy - r * 0.76f), strokeThin)
                }
            }
        }
    }
}

private fun recordOuterBorder(
    rec: KolamSketchRecorder,
    recipe: KolamRecipe,
    cx: Float,
    cy: Float,
    r: Float,
    folds: Int,
    stepDeg: Float,
    strokeMain: Float,
    strokeThin: Float,
    showColors: Boolean,
    chalk: Color,
    colors: RecipeColors
) {
    val accent = if (showColors) colors.borderAccent else chalk
    when (recipe.border) {
        OuterBorder.SCALLOP_ARCHES -> {
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    val arch = Path().apply {
                        moveTo(cx - r * 0.24f, cy - r * 0.80f)
                        quadraticTo(cx, cy - r * 1.04f, cx + r * 0.24f, cy - r * 0.80f)
                    }
                    rec.strokePath(arch, chalk, strokeMain, cap = StrokeCap.Round)
                }
            }
        }
        OuterBorder.KAAVI_RING -> {
            rec.strokeCircle(chalk, r * 0.84f, Offset(cx, cy), strokeMain)
            rec.strokeCircle(accent, r * 0.90f, Offset(cx, cy), strokeThin * 1.8f)
        }
        OuterBorder.CORNER_CURLS -> {
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg + stepDeg / 2f, Offset(cx, cy)) {
                    rec.strokeCircle(chalk, r * 0.075f, Offset(cx, cy - r * 0.86f), strokeThin)
                    rec.fillCircle(accent, r * 0.03f, Offset(cx, cy - r * 0.86f))
                }
            }
        }
        OuterBorder.LOTUS_TIPS -> {
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    val tip = Path().apply {
                        moveTo(cx - r * 0.14f, cy - r * 0.78f)
                        quadraticTo(cx, cy - r * 1.02f, cx + r * 0.14f, cy - r * 0.78f)
                    }
                    if (showColors) rec.fillPath(tip, colors.primaryFill)
                    rec.strokePath(tip, chalk, strokeMain, cap = StrokeCap.Round)
                }
            }
        }
        OuterBorder.PEARL_BEADS -> {
            rec.strokeCircle(chalk, r * 0.82f, Offset(cx, cy), strokeThin)
            val beadCount = (folds * 2).coerceAtLeast(12)
            for (i in 0 until beadCount) {
                val a = (i * (360f / beadCount)) * PI / 180.0
                val pt = Offset(cx + (r * 0.90f * cos(a)).toFloat(), cy + (r * 0.90f * sin(a)).toFloat())
                rec.fillCircle(if (i % 2 == 0) chalk else accent, r * 0.035f, pt)
            }
        }
        OuterBorder.TEMPLE_CROWN -> {
            for (i in 0 until 4) {
                rec.rotated(i * 90f, Offset(cx, cy)) {
                    val crown = Path().apply {
                        moveTo(cx - r * 0.18f, cy - r * 0.80f)
                        lineTo(cx, cy - r * 1.02f)
                        lineTo(cx + r * 0.18f, cy - r * 0.80f)
                    }
                    rec.strokePath(crown, accent, strokeMain, join = StrokeJoin.Round)
                }
            }
        }
        OuterBorder.DOUBLE_HALO -> {
            rec.strokeCircle(chalk, r * 0.82f, Offset(cx, cy), strokeThin)
            rec.strokeCircle(chalk, r * 0.91f, Offset(cx, cy), strokeMain)
        }
        OuterBorder.LEAF_GARLAND -> {
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    val leaf = Path().apply {
                        moveTo(cx, cy - r * 0.78f)
                        quadraticTo(cx - r * 0.10f, cy - r * 0.92f, cx, cy - r * 0.99f)
                        quadraticTo(cx + r * 0.10f, cy - r * 0.92f, cx, cy - r * 0.78f)
                    }
                    if (showColors) rec.fillPath(leaf, colors.secondaryFill)
                    rec.strokePath(leaf, chalk, strokeThin)
                }
            }
        }
        OuterBorder.DIAMOND_TIPS -> {
            for (i in 0 until folds) {
                rec.rotated(recipe.rotationOffsetDeg + i * stepDeg, Offset(cx, cy)) {
                    val d = Path().apply {
                        moveTo(cx, cy - r * 0.78f)
                        lineTo(cx + r * 0.08f, cy - r * 0.88f)
                        lineTo(cx, cy - r * 0.98f)
                        lineTo(cx - r * 0.08f, cy - r * 0.88f)
                        close()
                    }
                    if (showColors) rec.fillPath(d, colors.primaryFill)
                    rec.strokePath(d, chalk, strokeThin)
                }
            }
        }
        OuterBorder.SQUARE_PADI -> {
            val sq = r * 0.86f
            rec.strokeRect(chalk, Offset(cx - sq, cy - sq), Size(sq * 2f, sq * 2f), strokeMain)
            rec.strokeRect(accent, Offset(cx - sq * 0.92f, cy - sq * 0.92f), Size(sq * 1.84f, sq * 1.84f), strokeThin)
        }
    }
}
