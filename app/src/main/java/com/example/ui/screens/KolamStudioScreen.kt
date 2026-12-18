package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.Grain
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.KolamCatalog
import com.example.model.AppLanguage
import com.example.model.KolamDesign
import com.example.ui.UiStrings
import com.example.ui.components.KolamVectorCanvas
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.CourtyardCanvasDark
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

private enum class SymmetryMode {
    FREE_1X,
    MIRROR_4X,
    MANDALA_8X
}

private data class NormalizedStroke(
    val points: List<Offset>, // Normalized 0f..1f relative to square canvas
    val color: Color,
    val strokeWidthRatio: Float,
    val symmetry: SymmetryMode
)

@Composable
fun KolamStudioScreen(
    language: AppLanguage,
    stencilDesign: KolamDesign?,
    onSelectStencil: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = remember {
        listOf(
            ChalkWhite,
            RangoliTurmeric,
            RangoliKumkum,
            RangoliEmerald,
            RangoliPeacock,
            RangoliMagenta,
            RangoliKaavi
        )
    }

    var selectedColor by remember { mutableStateOf(ChalkWhite) }
    var brushRatio by remember { mutableFloatStateOf(0.014f) }
    var symmetryMode by remember { mutableStateOf(SymmetryMode.MIRROR_4X) }
    var showDots by remember { mutableStateOf(true) }
    var stencilAlpha by remember { mutableFloatStateOf(0.30f) }
    var blankGridDots by remember { mutableIntStateOf(7) }

    val strokes = remember { mutableStateListOf<NormalizedStroke>() }
    val activePoints = remember { mutableStateListOf<Offset>() }

    val currentColor by rememberUpdatedState(selectedColor)
    val currentBrush by rememberUpdatedState(brushRatio)
    val currentSymmetry by rememberUpdatedState(symmetryMode)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 620.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = UiStrings.studioTitle.get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = UiStrings.studioSubtitle.get(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Trace Stencil Picker
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    FilterChip(
                        selected = stencilDesign == null,
                        onClick = { onSelectStencil(null) },
                        label = {
                            Text("${UiStrings.blankGridLabel.get(language)} (${blankGridDots}×${blankGridDots})")
                        },
                        modifier = Modifier.testTag("studio_blank_grid_chip")
                    )
                }
                items(KolamCatalog.designs, key = { it.id }) { design ->
                    FilterChip(
                        selected = stencilDesign?.id == design.id,
                        onClick = { onSelectStencil(design.id) },
                        label = {
                            Text(
                                text = design.name.get(language),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("studio_stencil_${design.id}")
                    )
                }
            }

            // Interactive Drawing Courtyard Slate
            Card(
                shape = MaterialTheme.shapes.extraLarge,
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    Color(0xFF56281D),
                                    CourtyardCanvasDark
                                )
                            )
                        )
                ) {
                    // Underlying Stencil or Blank Pulli Dot Grid
                    if (stencilDesign != null) {
                        KolamVectorCanvas(
                            design = stencilDesign,
                            visibleStep = 5,
                            showPulliDots = showDots,
                            showColors = false,
                            traceStencilAlpha = stencilAlpha,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(10.dp)
                        )
                    } else if (showDots) {
                        Canvas(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(10.dp)
                        ) {
                            val side = min(size.width, size.height)
                            val pad = side * 0.11f
                            val drawSize = side - pad * 2f
                            val left = (size.width - drawSize) / 2f
                            val top = (size.height - drawSize) / 2f
                            val step = drawSize / (blankGridDots - 1).toFloat()
                            val rDot = (side * 0.011f).coerceAtLeast(3f)
                            for (row in 0 until blankGridDots) {
                                for (col in 0 until blankGridDots) {
                                    drawCircle(
                                        color = ChalkWhite.copy(alpha = 0.65f),
                                        radius = rDot,
                                        center = Offset(left + col * step, top + row * step)
                                    )
                                }
                            }
                        }
                    }

                    // User Finger-Drawing Canvas with 1x / 4x / 8x Symmetry
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("studio_drawing_canvas")
                            .pointerInput(Unit) {
                                detectDragGestures(
                                    onDragStart = { offset ->
                                        val w = size.width.toFloat().coerceAtLeast(1f)
                                        val h = size.height.toFloat().coerceAtLeast(1f)
                                        activePoints.clear()
                                        activePoints.add(Offset((offset.x / w).coerceIn(0f, 1f), (offset.y / h).coerceIn(0f, 1f)))
                                    },
                                    onDrag = { change, _ ->
                                        change.consume()
                                        val w = size.width.toFloat().coerceAtLeast(1f)
                                        val h = size.height.toFloat().coerceAtLeast(1f)
                                        activePoints.add(
                                            Offset(
                                                (change.position.x / w).coerceIn(0f, 1f),
                                                (change.position.y / h).coerceIn(0f, 1f)
                                            )
                                        )
                                    },
                                    onDragEnd = {
                                        if (activePoints.isNotEmpty()) {
                                            strokes.add(
                                                NormalizedStroke(
                                                    points = activePoints.toList(),
                                                    color = currentColor,
                                                    strokeWidthRatio = currentBrush,
                                                    symmetry = currentSymmetry
                                                )
                                            )
                                            activePoints.clear()
                                        }
                                    },
                                    onDragCancel = {
                                        activePoints.clear()
                                    }
                                )
                            }
                    ) {
                        val side = min(size.width, size.height)
                        strokes.forEach { stroke ->
                            drawSymmetricStroke(
                                points = stroke.points,
                                color = stroke.color,
                                strokeWidthPx = (side * stroke.strokeWidthRatio).coerceAtLeast(3f),
                                symmetry = stroke.symmetry
                            )
                        }
                        if (activePoints.isNotEmpty()) {
                            drawSymmetricStroke(
                                points = activePoints,
                                color = currentColor,
                                strokeWidthPx = (side * currentBrush).coerceAtLeast(3f),
                                symmetry = currentSymmetry
                            )
                        }
                    }

                    // Subtle symmetry badge
                    Surface(
                        color = Color(0xB3220D08),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp)
                    ) {
                        val badge = when (symmetryMode) {
                            SymmetryMode.FREE_1X -> UiStrings.symmetryFree.get(language)
                            SymmetryMode.MIRROR_4X -> UiStrings.symmetry4.get(language)
                            SymmetryMode.MANDALA_8X -> UiStrings.symmetry8.get(language)
                        }
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFE7BA),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Symmetry & Blank Grid Controls
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FilterChip(
                    selected = symmetryMode == SymmetryMode.FREE_1X,
                    onClick = { symmetryMode = SymmetryMode.FREE_1X },
                    label = { Text(UiStrings.symmetryFree.get(language), maxLines = 1) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("symmetry_1x_chip")
                )
                FilterChip(
                    selected = symmetryMode == SymmetryMode.MIRROR_4X,
                    onClick = { symmetryMode = SymmetryMode.MIRROR_4X },
                    label = { Text(UiStrings.symmetry4.get(language), maxLines = 1) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("symmetry_4x_chip")
                )
                FilterChip(
                    selected = symmetryMode == SymmetryMode.MANDALA_8X,
                    onClick = { symmetryMode = SymmetryMode.MANDALA_8X },
                    label = { Text(UiStrings.symmetry8.get(language), maxLines = 1) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("symmetry_8x_chip")
                )
            }

            // Rice Flour & Rangoli Color Palette + Brush Thickness
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    palette.forEachIndexed { idx, color ->
                        val isSelected = selectedColor == color
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(38.dp)
                                .clip(CircleShape)
                                .clickable { selectedColor = color }
                                .testTag("palette_color_$idx")
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(if (isSelected) 30.dp else 24.dp)
                                    .clip(CircleShape)
                                    .background(color)
                                    .border(
                                        width = if (isSelected) 3.dp else 1.5.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else Color(0x66FFFFFF),
                                        shape = CircleShape
                                    )
                            )
                        }
                    }
                }
            }

            // Stencil Opacity or Blank Grid Size + Dots Toggle
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    FilterChip(
                        selected = showDots,
                        onClick = { showDots = !showDots },
                        leadingIcon = {
                            Icon(Icons.Outlined.Grain, contentDescription = null, modifier = Modifier.size(16.dp))
                        },
                        label = { Text(UiStrings.dotsToggle.get(language)) },
                        modifier = Modifier.testTag("studio_dots_toggle")
                    )

                    if (stencilDesign != null) {
                        Text(
                            text = UiStrings.guideOpacity.get(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Slider(
                            value = stencilAlpha,
                            onValueChange = { stencilAlpha = it },
                            valueRange = 0f..0.65f,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("studio_opacity_slider")
                        )
                    } else {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            items(listOf(3, 4, 5, 7, 9)) { count ->
                                FilterChip(
                                    selected = blankGridDots == count,
                                    onClick = { blankGridDots = count },
                                    label = { Text("${count}×${count}") },
                                    modifier = Modifier.testTag("studio_grid_$count")
                                )
                            }
                        }
                    }
                }
            }

            // Undo & Clear Actions
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = {
                        if (strokes.isNotEmpty()) {
                            strokes.removeAt(strokes.lastIndex)
                        }
                    },
                    enabled = strokes.isNotEmpty(),
                    contentPadding = PaddingValues(vertical = 12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("studio_undo_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(UiStrings.undo.get(language))
                }

                OutlinedButton(
                    onClick = { strokes.clear() },
                    enabled = strokes.isNotEmpty(),
                    contentPadding = PaddingValues(vertical = 12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("studio_clear_button")
                ) {
                    Icon(Icons.Outlined.DeleteSweep, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(UiStrings.clear.get(language))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private fun DrawScope.drawSymmetricStroke(
    points: List<Offset>,
    color: Color,
    strokeWidthPx: Float,
    symmetry: SymmetryMode
) {
    if (points.isEmpty()) return
    val w = size.width
    val h = size.height

    val transforms: List<(Offset) -> Offset> = when (symmetry) {
        SymmetryMode.FREE_1X -> listOf { p -> Offset(p.x * w, p.y * h) }
        SymmetryMode.MIRROR_4X -> listOf(
            { p -> Offset(p.x * w, p.y * h) },
            { p -> Offset((1f - p.x) * w, p.y * h) },
            { p -> Offset(p.x * w, (1f - p.y) * h) },
            { p -> Offset((1f - p.x) * w, (1f - p.y) * h) }
        )
        SymmetryMode.MANDALA_8X -> {
            val list = mutableListOf<(Offset) -> Offset>()
            for (k in 0 until 8) {
                val angle = (k * 45.0) * PI / 180.0
                val c = cos(angle).toFloat()
                val s = sin(angle).toFloat()
                list.add { p ->
                    val dx = p.x - 0.5f
                    val dy = p.y - 0.5f
                    val rx = dx * c - dy * s + 0.5f
                    val ry = dx * s + dy * c + 0.5f
                    Offset(rx * w, ry * h)
                }
            }
            list
        }
    }

    transforms.forEach { mapPt ->
        if (points.size == 1) {
            drawCircle(color = color, radius = strokeWidthPx / 2f, center = mapPt(points.first()))
        } else {
            val path = Path().apply {
                val first = mapPt(points.first())
                moveTo(first.x, first.y)
                for (i in 1 until points.size) {
                    val pt = mapPt(points[i])
                    lineTo(pt.x, pt.y)
                }
            }
            drawPath(
                path = path,
                color = color,
                style = Stroke(
                    width = strokeWidthPx,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }
    }
}
