package com.example.ui.components

import android.graphics.Matrix
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.ui.theme.TurmericBright
import kotlin.math.ceil

data class RecordedKolamOp(
    val step: Int,
    val path: Path,
    val color: Color,
    val isFill: Boolean,
    val strokeWidth: Float = 0f,
    val cap: StrokeCap = StrokeCap.Round,
    val join: StrokeJoin = StrokeJoin.Round,
    val isDot: Boolean = false
)

class KolamSketchRecorder {
    private val ops = mutableListOf<RecordedKolamOp>()
    private val matrixStack = ArrayDeque<Matrix>().apply { addLast(Matrix()) }
    private var currentStep: Int = 1

    fun beginStep(step: Int) {
        currentStep = step
    }

    fun rotated(degrees: Float, pivot: Offset, block: () -> Unit) {
        val prev = matrixStack.last()
        val next = Matrix(prev).apply {
            preRotate(degrees, pivot.x, pivot.y)
        }
        matrixStack.addLast(next)
        try {
            block()
        } finally {
            matrixStack.removeLast()
        }
    }

    private fun transformAndAdd(
        rawPath: Path,
        color: Color,
        isFill: Boolean,
        strokeWidth: Float = 0f,
        cap: StrokeCap = StrokeCap.Round,
        join: StrokeJoin = StrokeJoin.Round,
        isDot: Boolean = false
    ) {
        val currentMatrix = matrixStack.last()
        val copy = Path().apply {
            addPath(rawPath)
            asAndroidPath().transform(currentMatrix)
        }
        ops.add(
            RecordedKolamOp(
                step = currentStep,
                path = copy,
                color = color,
                isFill = isFill,
                strokeWidth = strokeWidth,
                cap = cap,
                join = join,
                isDot = isDot
            )
        )
    }

    fun dot(color: Color, radius: Float, center: Offset) {
        val p = Path().apply {
            addOval(Rect(center.x - radius, center.y - radius, center.x + radius, center.y + radius))
        }
        transformAndAdd(p, color, isFill = true, isDot = true)
    }

    fun fillCircle(color: Color, radius: Float, center: Offset) {
        val p = Path().apply {
            addOval(Rect(center.x - radius, center.y - radius, center.x + radius, center.y + radius))
        }
        transformAndAdd(p, color, isFill = true)
    }

    fun strokeCircle(color: Color, radius: Float, center: Offset, strokeWidth: Float) {
        val p = Path().apply {
            addOval(Rect(center.x - radius, center.y - radius, center.x + radius, center.y + radius))
        }
        transformAndAdd(p, color, isFill = false, strokeWidth = strokeWidth)
    }

    fun line(color: Color, start: Offset, end: Offset, strokeWidth: Float, cap: StrokeCap = StrokeCap.Round) {
        val p = Path().apply {
            moveTo(start.x, start.y)
            lineTo(end.x, end.y)
        }
        transformAndAdd(p, color, isFill = false, strokeWidth = strokeWidth, cap = cap)
    }

    fun strokeOval(color: Color, topLeft: Offset, size: Size, strokeWidth: Float) {
        val p = Path().apply {
            addOval(Rect(topLeft, size))
        }
        transformAndAdd(p, color, isFill = false, strokeWidth = strokeWidth)
    }

    fun fillOval(color: Color, topLeft: Offset, size: Size) {
        val p = Path().apply {
            addOval(Rect(topLeft, size))
        }
        transformAndAdd(p, color, isFill = true)
    }

    fun strokeRect(color: Color, topLeft: Offset, size: Size, strokeWidth: Float) {
        val p = Path().apply {
            addRect(Rect(topLeft, size))
        }
        transformAndAdd(p, color, isFill = false, strokeWidth = strokeWidth, join = StrokeJoin.Miter)
    }

    fun fillRect(color: Color, topLeft: Offset, size: Size) {
        val p = Path().apply {
            addRect(Rect(topLeft, size))
        }
        transformAndAdd(p, color, isFill = true)
    }

    fun strokeRoundRect(
        color: Color,
        topLeft: Offset,
        size: Size,
        cornerRadius: Float,
        strokeWidth: Float
    ) {
        val p = Path().apply {
            addRoundRect(
                androidx.compose.ui.geometry.RoundRect(
                    rect = Rect(topLeft, size),
                    radiusX = cornerRadius,
                    radiusY = cornerRadius
                )
            )
        }
        transformAndAdd(p, color, isFill = false, strokeWidth = strokeWidth)
    }

    fun strokeArc(
        color: Color,
        startAngle: Float,
        sweepAngle: Float,
        topLeft: Offset,
        size: Size,
        strokeWidth: Float
    ) {
        val p = Path().apply {
            addArc(Rect(topLeft, size), startAngle, sweepAngle)
        }
        transformAndAdd(p, color, isFill = false, strokeWidth = strokeWidth)
    }

    fun fillPath(path: Path, color: Color) {
        transformAndAdd(path, color, isFill = true)
    }

    fun strokePath(
        path: Path,
        color: Color,
        strokeWidth: Float,
        cap: StrokeCap = StrokeCap.Round,
        join: StrokeJoin = StrokeJoin.Round
    ) {
        transformAndAdd(path, color, isFill = false, strokeWidth = strokeWidth, cap = cap, join = join)
    }

    fun render(
        drawScope: DrawScope,
        visibleStep: Int,
        activeStepProgress: Float,
        showChalkTip: Boolean
    ) {
        val clampedProgress = activeStepProgress.coerceIn(0f, 1f)
        val pathMeasure = PathMeasure()
        val segmentPath = Path()
        var chalkTipPosition: Offset? = null

        with(drawScope) {
            // Render all completed steps < visibleStep completely
            for (op in ops) {
                if (op.step < visibleStep) {
                    if (op.isFill) {
                        drawPath(op.path, op.color, style = Fill)
                    } else {
                        drawPath(
                            op.path,
                            op.color,
                            style = Stroke(width = op.strokeWidth, cap = op.cap, join = op.join)
                        )
                    }
                }
            }

            // Render active step progressively
            val activeOps = ops.filter { it.step == visibleStep }
            if (activeOps.isEmpty()) return

            val dotOps = activeOps.filter { it.isDot }
            val strokeOps = activeOps.filter { !it.isDot && !it.isFill }
            val fillOps = activeOps.filter { !it.isDot && it.isFill }

            // 1. Pulli dots appear sequentially if Step 1 (or dot step)
            if (dotOps.isNotEmpty()) {
                val countToShow = if (clampedProgress >= 0.99f) {
                    dotOps.size
                } else {
                    ceil(dotOps.size * clampedProgress).toInt().coerceIn(0, dotOps.size)
                }
                for (i in 0 until countToShow) {
                    val op = dotOps[i]
                    drawPath(op.path, op.color, style = Fill)
                    if (showChalkTip && i == countToShow - 1 && clampedProgress < 0.99f) {
                        val b = op.path.getBounds()
                        chalkTipPosition = b.center
                    }
                }
            }

            // 2. Non-dot fills fade in gently as the active step draws
            if (fillOps.isNotEmpty()) {
                val fillAlpha = if (strokeOps.isEmpty()) {
                    clampedProgress
                } else {
                    ((clampedProgress - 0.35f) / 0.65f).coerceIn(0f, 1f)
                }
                if (fillAlpha > 0.01f) {
                    for (op in fillOps) {
                        drawPath(op.path, op.color.copy(alpha = op.color.alpha * fillAlpha), style = Fill)
                    }
                }
            }

            // 3. Outline strokes draw one by one along their actual Path via PathMeasure
            if (strokeOps.isNotEmpty()) {
                if (clampedProgress >= 0.999f) {
                    for (op in strokeOps) {
                        drawPath(
                            op.path,
                            op.color,
                            style = Stroke(width = op.strokeWidth, cap = op.cap, join = op.join)
                        )
                    }
                } else {
                    val total = strokeOps.size.toFloat()
                    val scaled = clampedProgress * total
                    val currentIndex = scaled.toInt().coerceIn(0, strokeOps.lastIndex)
                    val localT = (scaled - currentIndex).coerceIn(0f, 1f)

                    for (i in 0 until currentIndex) {
                        val op = strokeOps[i]
                        drawPath(
                            op.path,
                            op.color,
                            style = Stroke(width = op.strokeWidth, cap = op.cap, join = op.join)
                        )
                    }

                    val activeOp = strokeOps[currentIndex]
                    pathMeasure.setPath(activeOp.path, false)
                    val totalLen = pathMeasure.length
                    if (totalLen > 0.5f && localT > 0.005f) {
                        val stopDist = totalLen * localT
                        segmentPath.reset()
                        if (pathMeasure.getSegment(0f, stopDist, segmentPath, true)) {
                            drawPath(
                                segmentPath,
                                activeOp.color,
                                style = Stroke(
                                    width = activeOp.strokeWidth,
                                    cap = activeOp.cap,
                                    join = activeOp.join
                                )
                            )
                        }
                        if (showChalkTip) {
                            chalkTipPosition = pathMeasure.getPosition(stopDist)
                        }
                    }
                }
            }

            // Draw glowing animated chalk/rice-flour fingertip cursor
            if (showChalkTip && chalkTipPosition != null && clampedProgress in 0.01f..0.995f) {
                val pos = chalkTipPosition!!
                val tipRadius = (size.minDimension * 0.028f).coerceAtLeast(10f)
                drawCircle(TurmericBright.copy(alpha = 0.35f), tipRadius, pos)
                drawCircle(TurmericBright.copy(alpha = 0.75f), tipRadius * 0.55f, pos)
                drawCircle(Color.White, tipRadius * 0.32f, pos)
            }
        }
    }
}
