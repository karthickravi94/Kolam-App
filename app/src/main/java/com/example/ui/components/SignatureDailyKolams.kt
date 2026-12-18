package com.example.ui.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin

internal fun recordNatchathira3x3(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    rec.beginStep(2)
    val diamond = Path().apply {
        moveTo(cx, cy - r * 0.72f)
        lineTo(cx + r * 0.72f, cy)
        lineTo(cx, cy + r * 0.72f)
        lineTo(cx - r * 0.72f, cy)
        close()
    }
    if (showColors) rec.fillPath(diamond, gold.copy(alpha = 0.16f))
    rec.strokePath(diamond, chalk, strokeMain, join = StrokeJoin.Round)

    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f + 45f, Offset(cx, cy)) {
            val loop = Path().apply {
                moveTo(cx - r * 0.28f, cy - r * 0.44f)
                cubicTo(cx - r * 0.34f, cy - r * 1.12f, cx + r * 0.34f, cy - r * 1.12f, cx + r * 0.28f, cy - r * 0.44f)
            }
            rec.strokePath(loop, chalk, strokeMain, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val tip = Path().apply {
                moveTo(cx - r * 0.24f, cy - r * 0.56f)
                quadraticTo(cx, cy - r * 1.14f, cx + r * 0.24f, cy - r * 0.56f)
            }
            if (showColors) rec.fillPath(tip, red.copy(alpha = 0.18f))
            rec.strokePath(tip, chalk, strokeMain, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.40f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.10f, Offset(cx, cy))
    rec.fillCircle(if (showColors) gold else chalk, r * 0.045f, Offset(cx, cy))
}

internal fun recordNanguPulliPoo(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    val inner = r * 0.333f

    rec.beginStep(2)
    val centerFlower = Path().apply {
        moveTo(cx, cy - inner * 1.55f)
        quadraticTo(cx + inner * 1.55f, cy - inner * 1.55f, cx + inner * 1.55f, cy)
        quadraticTo(cx + inner * 1.55f, cy + inner * 1.55f, cx, cy + inner * 1.55f)
        quadraticTo(cx - inner * 1.55f, cy + inner * 1.55f, cx - inner * 1.55f, cy)
        quadraticTo(cx - inner * 1.55f, cy - inner * 1.55f, cx, cy - inner * 1.55f)
    }
    if (showColors) rec.fillPath(centerFlower, gold.copy(alpha = 0.20f))
    rec.strokePath(centerFlower, chalk, strokeMain, join = StrokeJoin.Round)

    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val petal = Path().apply {
                moveTo(cx - inner * 1.35f, cy - inner * 1.20f)
                cubicTo(cx - inner * 1.85f, cy - r * 1.18f, cx + inner * 1.85f, cy - r * 1.18f, cx + inner * 1.35f, cy - inner * 1.20f)
            }
            if (showColors) rec.fillPath(petal, red.copy(alpha = 0.14f))
            rec.strokePath(petal, chalk, strokeMain, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(4)
    for (dx in listOf(-1f, 1f)) {
        for (dy in listOf(-1f, 1f)) {
            rec.strokeCircle(chalk, r * 0.20f, Offset(cx + dx * r * 0.92f, cy + dy * r * 0.92f), strokeThin)
        }
    }

    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.24f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.08f, Offset(cx, cy))
}

internal fun recordVetrilaipoo531(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, kaavi: Color
) {
    rec.beginStep(2)
    rec.strokeCircle(chalk, r * 0.22f, Offset(cx, cy), strokeMain)

    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val leaf = Path().apply {
                moveTo(cx, cy - r * 0.18f)
                cubicTo(cx - r * 0.34f, cy - r * 0.36f, cx - r * 0.26f, cy - r * 0.86f, cx, cy - r * 1.06f)
                cubicTo(cx + r * 0.26f, cy - r * 0.86f, cx + r * 0.34f, cy - r * 0.36f, cx, cy - r * 0.18f)
            }
            if (showColors) rec.fillPath(leaf, green.copy(alpha = 0.24f))
            rec.strokePath(leaf, chalk, strokeMain, join = StrokeJoin.Round)
            if (showColors) {
                rec.line(green, Offset(cx, cy - r * 0.26f), Offset(cx, cy - r * 0.92f), strokeThin)
            }
        }
    }

    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f + 45f, Offset(cx, cy)) {
            val arc = Path().apply {
                moveTo(cx - r * 0.24f, cy - r * 0.52f)
                quadraticTo(cx, cy - r * 0.84f, cx + r * 0.24f, cy - r * 0.52f)
            }
            rec.strokePath(arc, chalk, strokeThin, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.94f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.08f, Offset(cx, cy))
    rec.fillCircle(if (showColors) gold else chalk, r * 0.035f, Offset(cx, cy))
}

internal fun recordChinnaThamarai531(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, magenta: Color, kaavi: Color
) {
    rec.beginStep(2)
    rec.strokeCircle(chalk, r * 0.20f, Offset(cx, cy), strokeMain)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val p = Path().apply {
                moveTo(cx - r * 0.12f, cy - r * 0.18f)
                quadraticTo(cx, cy - r * 0.54f, cx + r * 0.12f, cy - r * 0.18f)
            }
            if (showColors) rec.fillPath(p, gold.copy(alpha = 0.28f))
            rec.strokePath(p, chalk, strokeThin)
        }
    }

    rec.beginStep(3)
    for (i in 0 until 8) {
        rec.rotated(i * 45f, Offset(cx, cy)) {
            val petal = Path().apply {
                moveTo(cx - r * 0.15f, cy - r * 0.42f)
                cubicTo(cx - r * 0.22f, cy - r * 0.78f, cx, cy - r * 0.98f, cx, cy - r * 1.04f)
                cubicTo(cx, cy - r * 0.98f, cx + r * 0.22f, cy - r * 0.78f, cx + r * 0.15f, cy - r * 0.42f)
            }
            if (showColors) rec.fillPath(petal, magenta.copy(alpha = 0.22f))
            rec.strokePath(petal, chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    rec.beginStep(4)
    for (i in 0 until 8) {
        rec.rotated(i * 45f + 22.5f, Offset(cx, cy)) {
            rec.strokeCircle(chalk, r * 0.04f, Offset(cx, cy - r * 0.90f), strokeThin)
        }
    }

    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.42f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.09f, Offset(cx, cy))
}

internal fun recordAinthuPulliNeli(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    rec.beginStep(2)
    rec.rotated(45f, Offset(cx, cy)) {
        val wave1 = Path().apply {
            moveTo(cx - r * 0.95f, cy)
            cubicTo(cx - r * 0.65f, cy - r * 0.55f, cx - r * 0.30f, cy + r * 0.55f, cx, cy)
            cubicTo(cx + r * 0.30f, cy - r * 0.55f, cx + r * 0.65f, cy + r * 0.55f, cx + r * 0.95f, cy)
        }
        rec.strokePath(wave1, chalk, strokeMain, cap = StrokeCap.Round)
    }

    rec.beginStep(3)
    rec.rotated(-45f, Offset(cx, cy)) {
        val wave2 = Path().apply {
            moveTo(cx - r * 0.95f, cy)
            cubicTo(cx - r * 0.65f, cy - r * 0.55f, cx - r * 0.30f, cy + r * 0.55f, cx, cy)
            cubicTo(cx + r * 0.30f, cy - r * 0.55f, cx + r * 0.65f, cy + r * 0.55f, cx + r * 0.95f, cy)
        }
        rec.strokePath(wave2, chalk, strokeMain, cap = StrokeCap.Round)
    }

    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val loop = Path().apply {
                moveTo(cx - r * 0.68f, cy - r * 0.68f)
                cubicTo(cx - r * 0.32f, cy - r * 1.15f, cx + r * 0.32f, cy - r * 1.15f, cx + r * 0.68f, cy - r * 0.68f)
            }
            if (showColors) rec.fillPath(loop, gold.copy(alpha = 0.14f))
            rec.strokePath(loop, chalk, strokeMain, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(5)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            rec.fillCircle(if (showColors) gold else chalk, r * 0.055f, Offset(cx, cy - r * 0.72f))
        }
    }
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.25f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.06f, Offset(cx, cy))
}

internal fun recordVairamDiamond531(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    rec.beginStep(2)
    val outer = Path().apply {
        moveTo(cx, cy - r)
        lineTo(cx + r, cy)
        lineTo(cx, cy + r)
        lineTo(cx - r, cy)
        close()
    }
    if (showColors) rec.fillPath(outer, kaavi.copy(alpha = 0.16f))
    rec.strokePath(outer, chalk, strokeMain, join = StrokeJoin.Miter)

    rec.beginStep(3)
    val mid = r * 0.50f
    rec.line(chalk, Offset(cx - mid, cy - mid), Offset(cx + mid, cy + mid), strokeMain)
    rec.line(chalk, Offset(cx + mid, cy - mid), Offset(cx - mid, cy + mid), strokeMain)
    val inner = Path().apply {
        moveTo(cx, cy - mid)
        lineTo(cx + mid, cy)
        lineTo(cx, cy + mid)
        lineTo(cx - mid, cy)
        close()
    }
    if (showColors) rec.fillPath(inner, gold.copy(alpha = 0.24f))
    rec.strokePath(inner, chalk, strokeMain)

    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val cap = Path().apply {
                moveTo(cx - r * 0.14f, cy - r * 0.86f)
                quadraticTo(cx, cy - r * 1.15f, cx + r * 0.14f, cy - r * 0.86f)
            }
            rec.strokePath(cap, chalk, strokeThin, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(5)
    val accent = Path().apply {
        moveTo(cx, cy - r * 0.90f)
        lineTo(cx + r * 0.90f, cy)
        lineTo(cx, cy + r * 0.90f)
        lineTo(cx - r * 0.90f, cy)
        close()
    }
    rec.strokePath(accent, if (showColors) kaavi else chalk, strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.08f, Offset(cx, cy))
}

internal fun recordKiliMookku4x4(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, kaavi: Color
) {
    rec.beginStep(2)
    rec.strokeCircle(chalk, r * 0.24f, Offset(cx, cy), strokeMain)

    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val beak = Path().apply {
                moveTo(cx, cy - r * 0.24f)
                cubicTo(cx + r * 0.15f, cy - r * 0.92f, cx + r * 0.92f, cy - r * 0.92f, cx + r * 0.88f, cy - r * 0.34f)
                cubicTo(cx + r * 0.62f, cy - r * 0.56f, cx + r * 0.34f, cy - r * 0.44f, cx + r * 0.24f, cy)
            }
            if (showColors) rec.fillPath(beak, green.copy(alpha = 0.28f))
            rec.strokePath(beak, chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val leaf = Path().apply {
                moveTo(cx + r * 0.24f, cy - r * 0.24f)
                quadraticTo(cx + r * 0.52f, cy - r * 0.46f, cx + r * 0.60f, cy - r * 0.22f)
            }
            rec.strokePath(leaf, if (showColors) gold else chalk, strokeThin, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(5)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            rec.fillCircle(if (showColors) red else chalk, r * 0.055f, Offset(cx + r * 0.84f, cy - r * 0.34f))
        }
    }
    rec.fillCircle(if (showColors) kaavi else chalk, r * 0.12f, Offset(cx, cy))
}

internal fun recordThennaiStar5x5(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    rec.beginStep(2)
    val starA = Path().apply {
        moveTo(cx, cy - r)
        lineTo(cx + r * 0.26f, cy - r * 0.26f)
        lineTo(cx + r, cy)
        lineTo(cx + r * 0.26f, cy + r * 0.26f)
        lineTo(cx, cy + r)
        lineTo(cx - r * 0.26f, cy + r * 0.26f)
        lineTo(cx - r, cy)
        lineTo(cx - r * 0.26f, cy - r * 0.26f)
        close()
    }
    if (showColors) rec.fillPath(starA, gold.copy(alpha = 0.22f))
    rec.strokePath(starA, chalk, strokeMain, join = StrokeJoin.Miter)

    rec.beginStep(3)
    rec.rotated(45f, Offset(cx, cy)) {
        val starB = Path().apply {
            moveTo(cx, cy - r * 0.96f)
            lineTo(cx + r * 0.25f, cy - r * 0.25f)
            lineTo(cx + r * 0.96f, cy)
            lineTo(cx + r * 0.25f, cy + r * 0.25f)
            lineTo(cx, cy + r * 0.96f)
            lineTo(cx - r * 0.25f, cy + r * 0.25f)
            lineTo(cx - r * 0.96f, cy)
            lineTo(cx - r * 0.25f, cy - r * 0.25f)
            close()
        }
        if (showColors) rec.fillPath(starB, red.copy(alpha = 0.16f))
        rec.strokePath(starB, chalk, strokeMain, join = StrokeJoin.Miter)
    }

    rec.beginStep(4)
    rec.strokeCircle(chalk, r * 0.24f, Offset(cx, cy), strokeThin)

    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.98f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.08f, Offset(cx, cy))
}

internal fun recordMukkonaPadi5x5(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    rec.beginStep(2)
    val inner = r * 0.50f
    rec.strokeRect(chalk, Offset(cx - inner, cy - inner), Size(inner * 2f, inner * 2f), strokeMain)

    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val p = Path().apply {
                moveTo(cx - r * 0.50f, cy - r * 0.50f)
                lineTo(cx - r * 0.50f, cy - r * 0.88f)
                lineTo(cx + r * 0.50f, cy - r * 0.88f)
                lineTo(cx + r * 0.50f, cy - r * 0.50f)
            }
            if (showColors) rec.fillPath(p, gold.copy(alpha = 0.18f))
            rec.strokePath(p, chalk, strokeMain)
        }
    }

    rec.beginStep(4)
    for (dx in listOf(-1f, 1f)) {
        for (dy in listOf(-1f, 1f)) {
            rec.strokeCircle(chalk, r * 0.16f, Offset(cx + dx * r * 0.86f, cy + dy * r * 0.86f), strokeThin)
        }
    }

    rec.beginStep(5)
    val k = r * 0.40f
    rec.strokeRect(if (showColors) kaavi else chalk, Offset(cx - k, cy - k), Size(k * 2f, k * 2f), strokeThin * 1.6f)
    rec.fillCircle(if (showColors) red else chalk, r * 0.09f, Offset(cx, cy))
}

internal fun recordManiPulli5x5(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    rec.beginStep(2)
    val c = r * 0.28f
    rec.strokeCircle(chalk, c, Offset(cx, cy), strokeMain)

    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val bell = Path().apply {
                moveTo(cx - r * 0.20f, cy - r * 0.28f)
                cubicTo(cx - r * 0.24f, cy - r * 0.58f, cx - r * 0.48f, cy - r * 0.72f, cx - r * 0.54f, cy - r * 0.90f)
                lineTo(cx + r * 0.54f, cy - r * 0.90f)
                cubicTo(cx + r * 0.48f, cy - r * 0.72f, cx + r * 0.24f, cy - r * 0.58f, cx + r * 0.20f, cy - r * 0.28f)
            }
            if (showColors) rec.fillPath(bell, gold.copy(alpha = 0.28f))
            rec.strokePath(bell, chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            rec.strokeCircle(if (showColors) red else chalk, r * 0.06f, Offset(cx, cy - r * 0.98f), strokeThin)
        }
    }

    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.16f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.07f, Offset(cx, cy))
}

internal fun recordVannathupoochi531(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, teal: Color, magenta: Color, kaavi: Color
) {
    rec.beginStep(2)
    rec.strokeOval(
        color = if (showColors) kaavi else chalk,
        topLeft = Offset(cx - r * 0.08f, cy - r * 0.48f),
        size = Size(r * 0.16f, r * 0.96f),
        strokeWidth = strokeMain
    )
    for (dir in listOf(-1f, 1f)) {
        val ant = Path().apply {
            moveTo(cx, cy - r * 0.48f)
            quadraticTo(cx + dir * r * 0.18f, cy - r * 0.80f, cx + dir * r * 0.28f, cy - r * 0.76f)
        }
        rec.strokePath(ant, chalk, strokeThin, cap = StrokeCap.Round)
    }

    rec.beginStep(3)
    for (dir in listOf(-1f, 1f)) {
        val upper = Path().apply {
            moveTo(cx + dir * r * 0.08f, cy - r * 0.20f)
            cubicTo(cx + dir * r * 0.76f, cy - r * 0.92f, cx + dir * r * 1.10f, cy - r * 0.10f, cx + dir * r * 0.08f, cy + r * 0.04f)
        }
        if (showColors) rec.fillPath(upper, magenta.copy(alpha = 0.28f))
        rec.strokePath(upper, chalk, strokeMain, join = StrokeJoin.Round)
    }

    rec.beginStep(4)
    for (dir in listOf(-1f, 1f)) {
        val lower = Path().apply {
            moveTo(cx + dir * r * 0.08f, cy + r * 0.04f)
            cubicTo(cx + dir * r * 0.88f, cy + r * 0.26f, cx + dir * r * 0.62f, cy + r * 0.94f, cx + dir * r * 0.06f, cy + r * 0.36f)
        }
        if (showColors) rec.fillPath(lower, teal.copy(alpha = 0.28f))
        rec.strokePath(lower, chalk, strokeMain, join = StrokeJoin.Round)
    }

    rec.beginStep(5)
    for (dir in listOf(-1f, 1f)) {
        rec.fillCircle(if (showColors) gold else chalk, r * 0.11f, Offset(cx + dir * r * 0.56f, cy - r * 0.24f))
        rec.fillCircle(if (showColors) red else chalk, r * 0.06f, Offset(cx + dir * r * 0.42f, cy + r * 0.36f))
    }
}

internal fun recordOthaiChakra3x3(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    rec.beginStep(2)
    rec.strokeOval(
        color = chalk,
        topLeft = Offset(cx - r * 0.26f, cy - r * 0.98f),
        size = Size(r * 0.52f, r * 1.96f),
        strokeWidth = strokeMain
    )

    rec.beginStep(3)
    rec.strokeOval(
        color = chalk,
        topLeft = Offset(cx - r * 0.98f, cy - r * 0.26f),
        size = Size(r * 1.96f, r * 0.52f),
        strokeWidth = strokeMain
    )

    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f + 45f, Offset(cx, cy)) {
            val loop = Path().apply {
                moveTo(cx - r * 0.22f, cy - r * 0.48f)
                cubicTo(cx - r * 0.38f, cy - r * 1.12f, cx + r * 0.38f, cy - r * 1.12f, cx + r * 0.22f, cy - r * 0.48f)
            }
            if (showColors) rec.fillPath(loop, gold.copy(alpha = 0.20f))
            rec.strokePath(loop, chalk, strokeMain, cap = StrokeCap.Round)
        }
    }

    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.32f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.09f, Offset(cx, cy))
}
