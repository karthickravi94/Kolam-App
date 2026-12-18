package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Grain
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.KolamDesign
import com.example.ui.UiStrings
import com.example.ui.components.KolamVectorCanvas
import com.example.ui.theme.CourtyardCanvasDark
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KolamDetailScreen(
    design: KolamDesign,
    language: AppLanguage,
    isFavorite: Boolean,
    onToggleLanguage: () -> Unit,
    onToggleFavorite: () -> Unit,
    onBack: () -> Unit,
    onPracticeInStudio: () -> Unit
) {
    BackHandler(onBack = onBack)

    val totalSteps = design.steps.size.coerceAtLeast(1)
    var totalProgress by remember(design.id) { mutableFloatStateOf(0f) }
    var showPulliDots by remember(design.id) { mutableStateOf(true) }
    var showColors by remember(design.id) { mutableStateOf(true) }
    var isPlaying by remember(design.id) { mutableStateOf(true) }
    var speedMultiplier by remember(design.id) { mutableFloatStateOf(1f) }

    LaunchedEffect(isPlaying, speedMultiplier, design.id) {
        if (isPlaying) {
            if (totalProgress >= totalSteps.toFloat() - 0.002f) {
                totalProgress = 0f
            }
            var lastNanos = 0L
            while (isPlaying) {
                withFrameNanos { frameNanos ->
                    if (lastNanos != 0L) {
                        val dtSeconds = ((frameNanos - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
                        val stepRate = speedMultiplier / 2.2f
                        val next = totalProgress + dtSeconds * stepRate
                        if (next >= totalSteps.toFloat()) {
                            totalProgress = totalSteps.toFloat()
                            isPlaying = false
                        } else {
                            totalProgress = next
                        }
                    }
                    lastNanos = frameNanos
                }
            }
        }
    }

    val isCompleted = totalProgress >= totalSteps.toFloat() - 0.002f
    val currentStep = if (isCompleted) {
        totalSteps
    } else {
        (totalProgress.toInt().coerceIn(0, totalSteps - 1) + 1)
    }
    val activeStepProgress = if (isCompleted) {
        1f
    } else {
        (totalProgress - (currentStep - 1)).coerceIn(0f, 1f)
    }
    val showChalkTip = isPlaying || (totalProgress > 0.01f && !isCompleted)
    val activeStepObj = design.steps.getOrElse(currentStep - 1) { design.steps.last() }
    val percentDrawn = ((totalProgress / totalSteps.toFloat()) * 100f).roundToInt().coerceIn(0, 100)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = UiStrings.back.get(language)
                        )
                    }
                },
                title = {
                    Text(
                        text = design.name.get(language),
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                actions = {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clickable(onClick = onToggleLanguage)
                            .testTag("detail_language_toggle")
                    ) {
                        Text(
                            text = if (language == AppLanguage.TAMIL) "EN" else "தமிழ்",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.testTag("detail_favorite_button")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = UiStrings.favoritesOnly.get(language),
                            tint = if (isFavorite) Color(0xFFD93025) else MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 620.dp)
            ) {
                // Courtyard Kolam Display Stage with Live Stroke-by-Stroke Drawing
                Card(
                    shape = MaterialTheme.shapes.extraLarge,
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.05f)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        Color(0xFF5A2A1E),
                                        CourtyardCanvasDark
                                    )
                                )
                            )
                    ) {
                        KolamVectorCanvas(
                            design = design,
                            visibleStep = currentStep,
                            activeStepProgress = activeStepProgress,
                            showPulliDots = showPulliDots,
                            showColors = showColors,
                            showChalkTip = showChalkTip,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp)
                        )

                        // Step badge top-left
                        Surface(
                            color = Color(0xCC240E09),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "${UiStrings.stepLabel.get(language)} $currentStep / $totalSteps",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFFFE7BA),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }

                        // Live Status badge top-right
                        Surface(
                            color = Color(0xCC240E09),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = if (isCompleted) {
                                    UiStrings.drawingCompleted.get(language)
                                } else {
                                    UiStrings.watchingHowToDraw.get(language)
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isPlaying) Color(0xFFFFD54F) else Color(0xFFFFE7BA),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }

                        // Pulli spec bottom-right
                        Surface(
                            color = Color(0xCC240E09),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = design.pulliSpec.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFFFE7BA),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                // Live Drawing Playback & Timeline Scrubber Card
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = {
                                    if (isPlaying) {
                                        isPlaying = false
                                    } else {
                                        if (isCompleted) totalProgress = 0f
                                        isPlaying = true
                                    }
                                },
                                shape = RoundedCornerShape(50),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isPlaying) {
                                        MaterialTheme.colorScheme.secondary
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    }
                                ),
                                modifier = Modifier.testTag("detail_autoplay_button")
                            ) {
                                Icon(
                                    imageVector = when {
                                        isPlaying -> Icons.Filled.Pause
                                        isCompleted -> Icons.Filled.Replay
                                        else -> Icons.Filled.PlayArrow
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(
                                    text = when {
                                        isPlaying -> UiStrings.stopPlay.get(language)
                                        isCompleted -> UiStrings.replayDrawing.get(language)
                                        else -> UiStrings.autoPlay.get(language)
                                    },
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }

                            if (!isCompleted && totalProgress > 0.05f) {
                                IconButton(
                                    onClick = {
                                        totalProgress = 0f
                                        isPlaying = true
                                    },
                                    modifier = Modifier.testTag("detail_replay_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Replay,
                                        contentDescription = UiStrings.replayDrawing.get(language)
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable {
                                        speedMultiplier = when (speedMultiplier) {
                                            1f -> 1.5f
                                            1.5f -> 2f
                                            2f -> 0.5f
                                            else -> 1f
                                        }
                                    }
                                    .testTag("detail_speed_toggle")
                            ) {
                                val speedText = when (speedMultiplier) {
                                    0.5f -> "0.5×"
                                    1.5f -> "1.5×"
                                    else -> "${speedMultiplier.toInt()}×"
                                }
                                Text(
                                    text = "${UiStrings.drawingSpeed.get(language)} $speedText",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                )
                            }

                            Spacer(modifier = Modifier.weight(1f))

                            Text(
                                text = "$percentDrawn%",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Slider(
                            value = totalProgress,
                            onValueChange = { newProgress ->
                                isPlaying = false
                                totalProgress = newProgress.coerceIn(0f, totalSteps.toFloat())
                            },
                            valueRange = 0f..totalSteps.toFloat(),
                            colors = SliderDefaults.colors(
                                thumbColor = MaterialTheme.colorScheme.primary,
                                activeTrackColor = MaterialTheme.colorScheme.primary,
                                inactiveTrackColor = MaterialTheme.colorScheme.surfaceContainerHighest
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("detail_drawing_scrubber")
                        )
                    }
                }

                // Quick Layer Toggles Row: Dots & Colors
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    FilterChip(
                        selected = showPulliDots,
                        onClick = { showPulliDots = !showPulliDots },
                        leadingIcon = {
                            Icon(Icons.Outlined.Grain, contentDescription = null, modifier = Modifier.size(16.dp))
                        },
                        label = { Text(UiStrings.dotsToggle.get(language)) },
                        modifier = Modifier.testTag("detail_dots_toggle")
                    )
                    FilterChip(
                        selected = showColors,
                        onClick = { showColors = !showColors },
                        leadingIcon = {
                            Icon(Icons.Outlined.ColorLens, contentDescription = null, modifier = Modifier.size(16.dp))
                        },
                        label = { Text(UiStrings.colorsToggle.get(language)) },
                        modifier = Modifier.testTag("detail_colors_toggle")
                    )
                }

                // Step Selector Pills (1..5 with 48dp touch targets — tap to animate drawing that step)
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    design.steps.forEach { step ->
                        val isSelected = step.stepNumber == currentStep
                        val isStepDone = step.stepNumber < currentStep || (step.stepNumber == totalSteps && isCompleted)
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(48.dp)
                                .clip(CircleShape)
                                .clickable {
                                    totalProgress = (step.stepNumber - 1).toFloat()
                                    isPlaying = true
                                }
                                .testTag("step_pill_${step.stepNumber}")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isSelected -> MaterialTheme.colorScheme.primary
                                            isStepDone -> MaterialTheme.colorScheme.primaryContainer
                                            else -> MaterialTheme.colorScheme.surfaceContainerHigh
                                        }
                                    )
                                    .border(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
                                        shape = CircleShape
                                    )
                            ) {
                                Text(
                                    text = "${step.stepNumber}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = when {
                                        isSelected -> MaterialTheme.colorScheme.onPrimary
                                        isStepDone -> MaterialTheme.colorScheme.onPrimaryContainer
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }
                    }
                }

                // Active Step Instruction Card
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AnimatedContent(
                        targetState = activeStepObj,
                        label = "step_instruction"
                    ) { step ->
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "${UiStrings.stepLabel.get(language)} ${step.stepNumber}: ${step.title.get(language)}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = step.instruction.get(language),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Prev / Next Step Buttons (jump & animate that step)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = {
                            if (currentStep > 1) {
                                totalProgress = (currentStep - 2).toFloat()
                                isPlaying = true
                            }
                        },
                        enabled = currentStep > 1,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("detail_prev_step_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(UiStrings.prevStep.get(language))
                    }

                    Button(
                        onClick = {
                            if (currentStep < totalSteps) {
                                totalProgress = currentStep.toFloat()
                                isPlaying = true
                            }
                        },
                        enabled = currentStep < totalSteps,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("detail_next_step_button")
                    ) {
                        Text(UiStrings.nextStep.get(language))
                        Spacer(modifier = Modifier.size(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }

                // Practice in Studio CTA
                Button(
                    onClick = onPracticeInStudio,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        contentColor = MaterialTheme.colorScheme.onTertiary
                    ),
                    shape = MaterialTheme.shapes.medium,
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("practice_in_studio_button")
                ) {
                    Icon(Icons.Filled.Brush, contentDescription = null)
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(
                        text = UiStrings.practiceButton.get(language),
                        style = MaterialTheme.typography.titleSmall
                    )
                }

                // Metadata Summary & Cultural Significance
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    InfoMiniCard(
                        label = UiStrings.pulliTypeHeading.get(language),
                        value = design.pulliSpec.get(language),
                        modifier = Modifier.weight(1f)
                    )
                    InfoMiniCard(
                        label = UiStrings.styleHeading.get(language),
                        value = design.style.label.get(language),
                        modifier = Modifier.weight(1f)
                    )
                    InfoMiniCard(
                        label = UiStrings.difficultyHeading.get(language),
                        value = design.difficulty.label.get(language),
                        modifier = Modifier.weight(1f)
                    )
                }

                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = UiStrings.culturalHeading.get(language),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = design.culturalMeaning.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun InfoMiniCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = modifier
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(3.dp),
            modifier = Modifier.padding(10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
