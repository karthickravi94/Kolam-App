package com.example.ui.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal fun recordPongalPaanai(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float, strokeBold: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, kaavi: Color
) {
    val potCy = cy + r * 0.14f
    val potR = r * 0.40f

    // Step 2: Pot body & rim
    rec.beginStep(2)
    if (showColors) {
        rec.fillCircle(gold.copy(alpha = 0.28f), potR, Offset(cx, potCy))
        rec.strokeCircle(kaavi.copy(alpha = 0.45f), potR * 0.85f, Offset(cx, potCy), strokeThin * 1.8f)
    }
    rec.strokeCircle(chalk, potR, Offset(cx, potCy), strokeMain)
    rec.strokeArc(
        color = if (showColors) red else chalk,
        startAngle = 15f,
        sweepAngle = 150f,
        topLeft = Offset(cx - potR * 0.88f, potCy - potR * 0.35f),
        size = Size(potR * 1.76f, potR * 0.7f),
        strokeWidth = strokeThin
    )
    val rimRect = Rect(cx - potR * 0.56f, potCy - potR * 1.12f, cx + potR * 0.56f, potCy - potR * 0.86f)
    rec.strokeRoundRect(
        color = if (showColors) gold else chalk,
        topLeft = rimRect.topLeft,
        size = rimRect.size,
        cornerRadius = r * 0.06f,
        strokeWidth = strokeMain
    )

    // Step 3: Overflowing foam & Sun above
    rec.beginStep(3)
    val foamTop = Path().apply {
        moveTo(cx - potR * 0.48f, potCy - potR * 1.12f)
        cubicTo(cx - potR * 0.35f, potCy - potR * 1.45f, cx - potR * 0.08f, potCy - potR * 1.48f, cx, potCy - potR * 1.32f)
        cubicTo(cx + potR * 0.12f, potCy - potR * 1.50f, cx + potR * 0.38f, potCy - potR * 1.42f, cx + potR * 0.48f, potCy - potR * 1.12f)
    }
    rec.strokePath(foamTop, chalk, strokeMain, cap = StrokeCap.Round)
    val spillLeft = Path().apply {
        moveTo(cx - potR * 0.45f, potCy - potR * 0.86f)
        cubicTo(cx - potR * 0.75f, potCy - potR * 0.78f, cx - potR * 0.85f, potCy - potR * 0.45f, cx - potR * 0.65f, potCy - potR * 0.35f)
    }
    val spillRight = Path().apply {
        moveTo(cx + potR * 0.45f, potCy - potR * 0.86f)
        cubicTo(cx + potR * 0.75f, potCy - potR * 0.78f, cx + potR * 0.85f, potCy - potR * 0.45f, cx + potR * 0.65f, potCy - potR * 0.35f)
    }
    rec.strokePath(spillLeft, chalk, strokeMain, cap = StrokeCap.Round)
    rec.strokePath(spillRight, chalk, strokeMain, cap = StrokeCap.Round)

    val sunY = cy - r * 0.66f
    val sunR = r * 0.14f
    if (showColors) {
        rec.fillCircle(gold.copy(alpha = 0.45f), sunR, Offset(cx, sunY))
    }
    rec.strokeCircle(if (showColors) gold else chalk, sunR, Offset(cx, sunY), strokeMain)
    for (i in 0 until 9) {
        val a = (-180f + i * 22.5f) * PI / 180.0
        val p1 = Offset(cx + (sunR * 1.25f * cos(a)).toFloat(), sunY + (sunR * 1.25f * sin(a)).toFloat())
        val p2 = Offset(cx + (sunR * 1.85f * cos(a)).toFloat(), sunY + (sunR * 1.85f * sin(a)).toFloat())
        rec.line(if (showColors) gold else chalk, p1, p2, strokeThin, cap = StrokeCap.Round)
    }

    // Step 4: Twin Sugarcane stalks & base kolam border
    rec.beginStep(4)
    for (dir in listOf(-1f, 1f)) {
        val sxBottom = cx + dir * r * 0.68f
        val sxTop = cx + dir * r * 0.56f
        val syBottom = cy + r * 0.72f
        val syTop = cy - r * 0.68f
        val caneColor = if (showColors) green else chalk
        rec.line(caneColor, Offset(sxBottom, syBottom), Offset(sxTop, syTop), strokeBold, cap = StrokeCap.Round)
        for (k in 1..5) {
            val t = k / 6f
            val nx = sxBottom + (sxTop - sxBottom) * t
            val ny = syBottom + (syTop - syBottom) * t
            rec.line(chalk, Offset(nx - r * 0.045f, ny), Offset(nx + r * 0.045f, ny), strokeThin)
        }
        for (leafAngle in listOf(-0.35f, -0.65f, -0.95f)) {
            val leafPath = Path().apply {
                moveTo(sxTop, syTop)
                quadraticTo(
                    sxTop + dir * r * 0.22f,
                    syTop + leafAngle * r * 0.24f,
                    sxTop + dir * r * 0.34f,
                    syTop - leafAngle * r * 0.16f
                )
            }
            rec.strokePath(leafPath, caneColor, strokeThin, cap = StrokeCap.Round)
        }
    }
    rec.line(chalk, Offset(cx - r * 0.80f, cy + r * 0.72f), Offset(cx + r * 0.80f, cy + r * 0.72f), strokeMain, cap = StrokeCap.Round)

    // Step 5: Kaavi outer garland & lotus accents
    rec.beginStep(5)
    rec.line(if (showColors) kaavi else chalk, Offset(cx - r * 0.86f, cy + r * 0.82f), Offset(cx + r * 0.86f, cy + r * 0.82f), strokeMain, cap = StrokeCap.Round)
    rec.fillCircle(if (showColors) red else chalk, r * 0.045f, Offset(cx, potCy))
    rec.fillCircle(chalk, r * 0.02f, Offset(cx, potCy))
}

internal fun recordSuryaMandala(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    // Step 2: Inner 8-petal solar core
    rec.beginStep(2)
    if (showColors) {
        rec.fillCircle(gold.copy(alpha = 0.25f), r * 0.28f, Offset(cx, cy))
    }
    rec.strokeCircle(chalk, r * 0.24f, Offset(cx, cy), strokeMain)
    for (i in 0 until 8) {
        rec.rotated(i * 45f, Offset(cx, cy)) {
            val petal = Path().apply {
                moveTo(cx - r * 0.09f, cy - r * 0.24f)
                quadraticTo(cx, cy - r * 0.44f, cx + r * 0.09f, cy - r * 0.24f)
            }
            if (showColors) rec.fillPath(petal, gold.copy(alpha = 0.25f))
            rec.strokePath(petal, chalk, strokeThin, join = StrokeJoin.Round)
        }
    }

    // Step 3: 12 Flame Rays
    rec.beginStep(3)
    for (i in 0 until 12) {
        rec.rotated(i * 30f, Offset(cx, cy)) {
            val ray = Path().apply {
                moveTo(cx - r * 0.11f, cy - r * 0.42f)
                cubicTo(cx - r * 0.05f, cy - r * 0.62f, cx + r * 0.09f, cy - r * 0.72f, cx, cy - r * 0.86f)
                cubicTo(cx - r * 0.01f, cy - r * 0.66f, cx + r * 0.11f, cy - r * 0.58f, cx + r * 0.11f, cy - r * 0.42f)
                close()
            }
            if (showColors) {
                rec.fillPath(ray, (if (i % 2 == 0) gold else red).copy(alpha = 0.28f))
            }
            rec.strokePath(ray, if (showColors && i % 2 == 0) gold else chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    // Step 4: Concentric halo
    rec.beginStep(4)
    rec.strokeCircle(chalk, r * 0.88f, Offset(cx, cy), strokeThin)
    rec.strokeCircle(chalk, r * 0.96f, Offset(cx, cy), strokeMain)

    // Step 5: Kaavi outer accent & center kumkum
    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.92f, Offset(cx, cy), strokeThin * 1.4f)
    rec.fillCircle(if (showColors) red else chalk, r * 0.10f, Offset(cx, cy))
    rec.fillCircle(chalk, r * 0.04f, Offset(cx, cy))
}

internal fun recordThamaraiSikku(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    // Step 2: Central woven diamond loops
    rec.beginStep(2)
    for (i in 0 until 2) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val loop = Path().apply {
                moveTo(cx, cy - r * 0.48f)
                cubicTo(cx + r * 0.36f, cy - r * 0.34f, cx + r * 0.36f, cy + r * 0.34f, cx, cy + r * 0.48f)
                cubicTo(cx - r * 0.36f, cy + r * 0.34f, cx - r * 0.36f, cy - r * 0.34f, cx, cy - r * 0.48f)
            }
            if (showColors) rec.fillPath(loop, gold.copy(alpha = 0.12f))
            rec.strokePath(loop, chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    // Step 3: Corner interlocking Sikku loops
    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f + 45f, Offset(cx, cy)) {
            val cornerLoop = Path().apply {
                moveTo(cx - r * 0.22f, cy - r * 0.42f)
                cubicTo(cx - r * 0.30f, cy - r * 0.88f, cx + r * 0.30f, cy - r * 0.88f, cx + r * 0.22f, cy - r * 0.42f)
                cubicTo(cx + r * 0.15f, cy - r * 0.18f, cx - r * 0.15f, cy - r * 0.18f, cx - r * 0.22f, cy - r * 0.42f)
            }
            rec.strokePath(cornerLoop, chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    // Step 4: Outer Lotus Petal arches
    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val arch = Path().apply {
                moveTo(cx - r * 0.38f, cy - r * 0.62f)
                quadraticTo(cx, cy - r * 1.05f, cx + r * 0.38f, cy - r * 0.62f)
            }
            if (showColors) rec.fillPath(arch, red.copy(alpha = 0.18f))
            rec.strokePath(arch, chalk, strokeMain, cap = StrokeCap.Round)
        }
    }

    // Step 5: Kaavi double contour & kumkum center
    rec.beginStep(5)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val kaaviArch = Path().apply {
                moveTo(cx - r * 0.32f, cy - r * 0.66f)
                quadraticTo(cx, cy - r * 0.96f, cx + r * 0.32f, cy - r * 0.66f)
            }
            rec.strokePath(kaaviArch, if (showColors) kaavi else chalk, strokeThin, cap = StrokeCap.Round)
        }
    }
    rec.fillCircle(if (showColors) red else chalk, r * 0.08f, Offset(cx, cy))
    rec.fillCircle(chalk, r * 0.03f, Offset(cx, cy))
}

internal fun recordKuthuVilakku(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, kaavi: Color
) {
    // Step 2: Pedestal & stem
    rec.beginStep(2)
    val base = Path().apply {
        moveTo(cx - r * 0.44f, cy + r * 0.78f)
        lineTo(cx + r * 0.44f, cy + r * 0.78f)
        lineTo(cx + r * 0.30f, cy + r * 0.62f)
        lineTo(cx - r * 0.30f, cy + r * 0.62f)
        close()
    }
    if (showColors) rec.fillPath(base, gold.copy(alpha = 0.30f))
    rec.strokePath(base, chalk, strokeMain, join = StrokeJoin.Round)
    rec.line(chalk, Offset(cx, cy + r * 0.62f), Offset(cx, cy - r * 0.16f), strokeMain * 1.4f)
    rec.strokeOval(
        color = if (showColors) gold else chalk,
        topLeft = Offset(cx - r * 0.14f, cy + r * 0.20f),
        size = Size(r * 0.28f, r * 0.16f),
        strokeWidth = strokeThin
    )

    // Step 3: Oil bowl & Kalash spire
    rec.beginStep(3)
    val bowl = Path().apply {
        moveTo(cx - r * 0.48f, cy - r * 0.24f)
        quadraticTo(cx, cy + r * 0.08f, cx + r * 0.48f, cy - r * 0.24f)
        quadraticTo(cx, cy - r * 0.12f, cx - r * 0.48f, cy - r * 0.24f)
        close()
    }
    if (showColors) rec.fillPath(bowl, gold.copy(alpha = 0.35f))
    rec.strokePath(bowl, chalk, strokeMain, join = StrokeJoin.Round)

    val spire = Path().apply {
        moveTo(cx - r * 0.10f, cy - r * 0.22f)
        lineTo(cx, cy - r * 0.62f)
        lineTo(cx + r * 0.10f, cy - r * 0.22f)
    }
    rec.strokePath(spire, chalk, strokeMain, join = StrokeJoin.Round)

    // Step 4: Five Flames
    rec.beginStep(4)
    val flamePositions = listOf(
        Offset(cx, cy - r * 0.78f),
        Offset(cx - r * 0.46f, cy - r * 0.34f),
        Offset(cx + r * 0.46f, cy - r * 0.34f),
        Offset(cx - r * 0.24f, cy - r * 0.30f),
        Offset(cx + r * 0.24f, cy - r * 0.30f)
    )
    flamePositions.forEach { pos ->
        val flame = Path().apply {
            moveTo(pos.x, pos.y - r * 0.11f)
            cubicTo(pos.x + r * 0.07f, pos.y, pos.x + r * 0.05f, pos.y + r * 0.09f, pos.x, pos.y + r * 0.09f)
            cubicTo(pos.x - r * 0.05f, pos.y + r * 0.09f, pos.x - r * 0.07f, pos.y, pos.x, pos.y - r * 0.11f)
        }
        if (showColors) rec.fillPath(flame, red.copy(alpha = 0.65f))
        rec.strokePath(flame, if (showColors) gold else chalk, strokeThin, join = StrokeJoin.Round)
    }

    // Step 5: Lotus frame & Kaavi base leaves
    rec.beginStep(5)
    val frame = Path().apply {
        moveTo(cx - r * 0.74f, cy + r * 0.86f)
        quadraticTo(cx, cy + r * 0.98f, cx + r * 0.74f, cy + r * 0.86f)
    }
    rec.strokePath(frame, if (showColors) kaavi else chalk, strokeMain, cap = StrokeCap.Round)
    for (dir in listOf(-1f, 1f)) {
        rec.strokeOval(
            color = if (showColors) green else chalk,
            topLeft = Offset(cx + dir * r * 0.48f - r * 0.12f, cy + r * 0.68f),
            size = Size(r * 0.24f, r * 0.10f),
            strokeWidth = strokeThin
        )
    }
}

internal fun recordMaattuNandi(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, kaavi: Color
) {
    // Step 2: Bull face & tilak
    rec.beginStep(2)
    val face = Path().apply {
        moveTo(cx - r * 0.30f, cy - r * 0.16f)
        cubicTo(cx - r * 0.34f, cy + r * 0.22f, cx - r * 0.18f, cy + r * 0.42f, cx, cy + r * 0.45f)
        cubicTo(cx + r * 0.18f, cy + r * 0.42f, cx + r * 0.34f, cy + r * 0.22f, cx + r * 0.30f, cy - r * 0.16f)
        quadraticTo(cx, cy - r * 0.26f, cx - r * 0.30f, cy - r * 0.16f)
    }
    rec.strokePath(face, chalk, strokeMain, join = StrokeJoin.Round)
    rec.strokeOval(chalk, Offset(cx - r * 0.18f, cy + r * 0.02f), Size(r * 0.10f, r * 0.06f), strokeThin)
    rec.strokeOval(chalk, Offset(cx + r * 0.08f, cy + r * 0.02f), Size(r * 0.10f, r * 0.06f), strokeThin)
    rec.line(if (showColors) red else chalk, Offset(cx, cy - r * 0.14f), Offset(cx, cy + r * 0.06f), strokeMain, cap = StrokeCap.Round)

    // Step 3: Sweeping Painted Horns & Ears
    rec.beginStep(3)
    for (dir in listOf(-1f, 1f)) {
        val horn = Path().apply {
            moveTo(cx + dir * r * 0.24f, cy - r * 0.16f)
            cubicTo(cx + dir * r * 0.68f, cy - r * 0.24f, cx + dir * r * 0.78f, cy - r * 0.62f, cx + dir * r * 0.50f, cy - r * 0.86f)
            cubicTo(cx + dir * r * 0.60f, cy - r * 0.56f, cx + dir * r * 0.48f, cy - r * 0.34f, cx + dir * r * 0.18f, cy - r * 0.22f)
        }
        if (showColors) rec.fillPath(horn, gold.copy(alpha = 0.35f))
        rec.strokePath(horn, if (showColors) gold else chalk, strokeMain, join = StrokeJoin.Round)
        rec.fillCircle(if (showColors) red else chalk, r * 0.05f, Offset(cx + dir * r * 0.50f, cy - r * 0.86f))

        val ear = Path().apply {
            moveTo(cx + dir * r * 0.30f, cy - r * 0.02f)
            quadraticTo(cx + dir * r * 0.58f, cy + r * 0.08f, cx + dir * r * 0.46f, cy + r * 0.20f)
            quadraticTo(cx + dir * r * 0.34f, cy + r * 0.14f, cx + dir * r * 0.30f, cy + r * 0.06f)
        }
        rec.strokePath(ear, chalk, strokeThin, join = StrokeJoin.Round)
    }

    // Step 4: Garland & Temple Bell
    rec.beginStep(4)
    val garland = Path().apply {
        moveTo(cx - r * 0.42f, cy + r * 0.24f)
        quadraticTo(cx, cy + r * 0.66f, cx + r * 0.42f, cy + r * 0.24f)
    }
    rec.strokePath(garland, if (showColors) green else chalk, strokeMain, cap = StrokeCap.Round)
    val bell = Path().apply {
        moveTo(cx - r * 0.09f, cy + r * 0.54f)
        lineTo(cx - r * 0.14f, cy + r * 0.74f)
        lineTo(cx + r * 0.14f, cy + r * 0.74f)
        lineTo(cx + r * 0.09f, cy + r * 0.54f)
        close()
    }
    if (showColors) rec.fillPath(bell, gold.copy(alpha = 0.45f))
    rec.strokePath(bell, if (showColors) gold else chalk, strokeMain, join = StrokeJoin.Round)
    rec.fillCircle(if (showColors) red else chalk, r * 0.035f, Offset(cx, cy + r * 0.78f))

    // Step 5: Kaavi horn bands & corner lotus frame
    rec.beginStep(5)
    for (dir in listOf(-1f, 1f)) {
        rec.fillCircle(if (showColors) red else chalk, r * 0.04f, Offset(cx + dir * r * 0.60f, cy - r * 0.44f))
        rec.fillCircle(if (showColors) green else chalk, r * 0.04f, Offset(cx + dir * r * 0.64f, cy - r * 0.62f))
    }
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.94f, Offset(cx, cy), strokeThin)
}

internal fun recordMayilRangoli(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, teal: Color, magenta: Color, kaavi: Color
) {
    // Step 2: Peacock body & S-neck
    rec.beginStep(2)
    val body = Path().apply {
        moveTo(cx, cy + r * 0.36f)
        cubicTo(cx - r * 0.22f, cy + r * 0.26f, cx - r * 0.14f, cy - r * 0.05f, cx + r * 0.04f, cy - r * 0.20f)
        cubicTo(cx + r * 0.14f, cy - r * 0.30f, cx + r * 0.06f, cy - r * 0.42f, cx - r * 0.04f, cy - r * 0.36f)
        cubicTo(cx - r * 0.02f, cy - r * 0.24f, cx + r * 0.18f, cy + r * 0.10f, cx, cy + r * 0.36f)
    }
    if (showColors) rec.fillPath(body, teal.copy(alpha = 0.55f))
    rec.strokePath(body, chalk, strokeMain, join = StrokeJoin.Round)
    for (a in listOf(-25f, 0f, 25f)) {
        val rad = (a - 90f) * PI / 180.0
        rec.line(
            if (showColors) gold else chalk,
            Offset(cx - r * 0.02f, cy - r * 0.40f),
            Offset(cx - r * 0.02f + (r * 0.13f * cos(rad)).toFloat(), cy - r * 0.40f + (r * 0.13f * sin(rad)).toFloat()),
            strokeThin
        )
    }

    // Step 3: 7 Tail Plumes fanning behind
    rec.beginStep(3)
    for (i in -3..3) {
        rec.rotated(i * 34f, Offset(cx, cy + r * 0.12f)) {
            val plume = Path().apply {
                moveTo(cx, cy + r * 0.10f)
                cubicTo(cx - r * 0.20f, cy - r * 0.42f, cx - r * 0.14f, cy - r * 0.84f, cx, cy - r * 0.92f)
                cubicTo(cx + r * 0.14f, cy - r * 0.84f, cx + r * 0.20f, cy - r * 0.42f, cx, cy + r * 0.10f)
            }
            if (showColors) rec.fillPath(plume, green.copy(alpha = 0.22f))
            rec.strokePath(plume, chalk, strokeThin, join = StrokeJoin.Round)
            val eyeCenter = Offset(cx, cy - r * 0.68f)
            if (showColors) {
                rec.fillCircle(gold.copy(alpha = 0.75f), r * 0.075f, eyeCenter)
                rec.fillCircle(magenta, r * 0.045f, eyeCenter)
                rec.fillCircle(teal, r * 0.025f, eyeCenter)
            } else {
                rec.strokeCircle(chalk, r * 0.065f, eyeCenter, strokeThin)
            }
        }
    }

    // Step 4: Scalloped outer floral border
    rec.beginStep(4)
    for (i in 0 until 12) {
        rec.rotated(i * 30f, Offset(cx, cy)) {
            val scallop = Path().apply {
                moveTo(cx - r * 0.24f, cy - r * 0.92f)
                quadraticTo(cx, cy - r * 1.06f, cx + r * 0.24f, cy - r * 0.92f)
            }
            rec.strokePath(scallop, chalk, strokeMain, cap = StrokeCap.Round)
        }
    }

    // Step 5: Kaavi outer accent ring
    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.95f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.04f, Offset(cx, cy + r * 0.46f))
}

internal fun recordVasalPadi(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    // Step 2: Double rotated squares
    rec.beginStep(2)
    val sq = r * 0.50f
    rec.strokeRect(chalk, Offset(cx - sq, cy - sq), Size(sq * 2f, sq * 2f), strokeMain)
    rec.strokeRect(chalk, Offset(cx - sq * 0.84f, cy - sq * 0.84f), Size(sq * 1.68f, sq * 1.68f), strokeThin)
    rec.rotated(45f, Offset(cx, cy)) {
        rec.strokeRect(chalk, Offset(cx - sq, cy - sq), Size(sq * 2f, sq * 2f), strokeMain)
    }

    // Step 3: Four cardinal stepped gopurams
    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val stepPath = Path().apply {
                moveTo(cx - r * 0.26f, cy - r * 0.52f)
                lineTo(cx - r * 0.26f, cy - r * 0.72f)
                lineTo(cx - r * 0.14f, cy - r * 0.72f)
                lineTo(cx - r * 0.14f, cy - r * 0.88f)
                lineTo(cx + r * 0.14f, cy - r * 0.88f)
                lineTo(cx + r * 0.14f, cy - r * 0.72f)
                lineTo(cx + r * 0.26f, cy - r * 0.72f)
                lineTo(cx + r * 0.26f, cy - r * 0.52f)
            }
            if (showColors) rec.fillPath(stepPath, kaavi.copy(alpha = 0.28f))
            rec.strokePath(stepPath, chalk, strokeMain, join = StrokeJoin.Miter)
        }
    }

    // Step 4: Corner lotus buds
    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f + 45f, Offset(cx, cy)) {
            val bud = Path().apply {
                moveTo(cx, cy - r * 0.74f)
                quadraticTo(cx - r * 0.12f, cy - r * 0.86f, cx, cy - r * 0.96f)
                quadraticTo(cx + r * 0.12f, cy - r * 0.86f, cx, cy - r * 0.74f)
            }
            if (showColors) rec.fillPath(bud, gold.copy(alpha = 0.45f))
            rec.strokePath(bud, chalk, strokeThin)
        }
    }

    // Step 5: Kaavi fill bands & center star
    rec.beginStep(5)
    val kSq = r * 0.46f
    rec.strokeRect(if (showColors) kaavi else chalk, Offset(cx - kSq, cy - kSq), Size(kSq * 2f, kSq * 2f), strokeThin * 2f)
    rec.fillCircle(if (showColors) red else chalk, r * 0.12f, Offset(cx, cy))
    rec.fillCircle(chalk, r * 0.05f, Offset(cx, cy))
}

internal fun recordKaanumPookolam(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, magenta: Color, kaavi: Color
) {
    // Step 2: Inner 8 jasmine petals
    rec.beginStep(2)
    for (i in 0 until 8) {
        rec.rotated(i * 45f, Offset(cx, cy)) {
            val petal = Path().apply {
                moveTo(cx, cy - r * 0.14f)
                quadraticTo(cx - r * 0.12f, cy - r * 0.34f, cx, cy - r * 0.44f)
                quadraticTo(cx + r * 0.12f, cy - r * 0.34f, cx, cy - r * 0.14f)
            }
            if (showColors) rec.fillPath(petal, chalk.copy(alpha = 0.35f))
            rec.strokePath(petal, chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    // Step 3: Middle 8 marigold petals
    rec.beginStep(3)
    for (i in 0 until 8) {
        rec.rotated(i * 45f + 22.5f, Offset(cx, cy)) {
            val petal = Path().apply {
                moveTo(cx - r * 0.11f, cy - r * 0.38f)
                cubicTo(cx - r * 0.24f, cy - r * 0.68f, cx + r * 0.24f, cy - r * 0.68f, cx + r * 0.11f, cy - r * 0.38f)
            }
            if (showColors) rec.fillPath(petal, gold.copy(alpha = 0.42f))
            rec.strokePath(petal, if (showColors) gold else chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    // Step 4: Outer 16 lace arches
    rec.beginStep(4)
    for (i in 0 until 16) {
        rec.rotated(i * 22.5f, Offset(cx, cy)) {
            val arch = Path().apply {
                moveTo(cx - r * 0.16f, cy - r * 0.72f)
                quadraticTo(cx, cy - r * 0.96f, cx + r * 0.16f, cy - r * 0.72f)
            }
            if (showColors) rec.fillPath(arch, (if (i % 2 == 0) magenta else green).copy(alpha = 0.30f))
            rec.strokePath(arch, chalk, strokeThin)
            rec.fillCircle(chalk, r * 0.025f, Offset(cx, cy - r * 0.98f))
        }
    }

    // Step 5: Center jewel & Kaavi ring
    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.72f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.14f, Offset(cx, cy))
    rec.fillCircle(if (showColors) gold else chalk, r * 0.07f, Offset(cx, cy))
}

internal fun recordSanguChakra(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, kaavi: Color
) {
    // Step 2: 8-spoked Chakra & spiral Conch
    rec.beginStep(2)
    rec.strokeCircle(if (showColors) gold else chalk, r * 0.34f, Offset(cx, cy), strokeMain)
    for (i in 0 until 8) {
        rec.rotated(i * 45f, Offset(cx, cy)) {
            rec.line(chalk, Offset(cx, cy - r * 0.18f), Offset(cx, cy - r * 0.34f), strokeThin)
        }
    }
    val spiral = Path().apply {
        moveTo(cx, cy)
        cubicTo(cx + r * 0.10f, cy - r * 0.08f, cx + r * 0.12f, cy + r * 0.12f, cx - r * 0.04f, cy + r * 0.12f)
        cubicTo(cx - r * 0.18f, cy + r * 0.10f, cx - r * 0.14f, cy - r * 0.16f, cx + r * 0.06f, cy - r * 0.16f)
    }
    rec.strokePath(spiral, chalk, strokeThin, cap = StrokeCap.Round)

    // Step 3: Four temple-arch Sikku loops
    rec.beginStep(3)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val loop = Path().apply {
                moveTo(cx - r * 0.28f, cy - r * 0.28f)
                cubicTo(cx - r * 0.52f, cy - r * 0.72f, cx + r * 0.52f, cy - r * 0.72f, cx + r * 0.28f, cy - r * 0.28f)
            }
            if (showColors) rec.fillPath(loop, gold.copy(alpha = 0.18f))
            rec.strokePath(loop, chalk, strokeMain, join = StrokeJoin.Round)
        }
    }

    // Step 4: Flame crests at 4 tips
    rec.beginStep(4)
    for (i in 0 until 4) {
        rec.rotated(i * 90f, Offset(cx, cy)) {
            val crest = Path().apply {
                moveTo(cx - r * 0.12f, cy - r * 0.64f)
                quadraticTo(cx, cy - r * 0.94f, cx + r * 0.12f, cy - r * 0.64f)
            }
            rec.strokePath(crest, chalk, strokeMain)
        }
    }

    // Step 5: Kaavi ring & kumkum accent
    rec.beginStep(5)
    rec.strokeCircle(if (showColors) kaavi else chalk, r * 0.88f, Offset(cx, cy), strokeThin)
    rec.fillCircle(if (showColors) red else chalk, r * 0.05f, Offset(cx, cy))
}

internal fun recordNelKathirKalash(
    rec: KolamSketchRecorder,
    cx: Float, cy: Float, r: Float, strokeMain: Float, strokeThin: Float,
    showColors: Boolean,
    chalk: Color, gold: Color, red: Color, green: Color, kaavi: Color
) {
    val potCy = cy + r * 0.22f
    val potR = r * 0.30f

    // Step 2: Kalash pot & coconut
    rec.beginStep(2)
    if (showColors) rec.fillCircle(gold.copy(alpha = 0.30f), potR, Offset(cx, potCy))
    rec.strokeCircle(chalk, potR, Offset(cx, potCy), strokeMain)
    rec.strokeCircle(if (showColors) kaavi else chalk, potR * 0.45f, Offset(cx, potCy - potR * 1.05f), strokeMain)

    // Step 3: 5 Mango leaves
    rec.beginStep(3)
    for (i in -2..2) {
        rec.rotated(i * 24f, Offset(cx, potCy - potR * 0.85f)) {
            val leaf = Path().apply {
                moveTo(cx, potCy - potR * 0.95f)
                quadraticTo(cx - r * 0.08f, potCy - potR * 1.55f, cx, potCy - potR * 1.85f)
                quadraticTo(cx + r * 0.08f, potCy - potR * 1.55f, cx, potCy - potR * 0.95f)
            }
            if (showColors) rec.fillPath(leaf, green.copy(alpha = 0.45f))
            rec.strokePath(leaf, if (showColors) green else chalk, strokeThin)
        }
    }

    // Step 4: Twin Paddy Sheaves on sides
    rec.beginStep(4)
    for (dir in listOf(-1f, 1f)) {
        val stalk = Path().apply {
            moveTo(cx + dir * r * 0.36f, cy + r * 0.68f)
            quadraticTo(cx + dir * r * 0.82f, cy + r * 0.05f, cx + dir * r * 0.56f, cy - r * 0.68f)
        }
        rec.strokePath(stalk, if (showColors) gold else chalk, strokeMain, cap = StrokeCap.Round)
        for (g in 0..6) {
            val t = 0.35f + g * 0.095f
            val gx = cx + dir * r * (0.36f + 0.36f * sin(t * PI).toFloat())
            val gy = cy + r * (0.68f - t * 1.32f)
            rec.strokeOval(
                color = if (showColors) gold else chalk,
                topLeft = Offset(gx - r * 0.04f, gy - r * 0.025f),
                size = Size(r * 0.08f, r * 0.05f),
                strokeWidth = strokeThin
            )
        }
    }

    // Step 5: Kumkum tilak & Kaavi threshold base
    rec.beginStep(5)
    rec.fillCircle(if (showColors) red else chalk, r * 0.05f, Offset(cx, potCy))
    rec.line(if (showColors) kaavi else chalk, Offset(cx - r * 0.72f, cy + r * 0.72f), Offset(cx + r * 0.72f, cy + r * 0.72f), strokeMain, cap = StrokeCap.Round)
}
