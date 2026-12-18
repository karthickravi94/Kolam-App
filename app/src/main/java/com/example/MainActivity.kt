package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppLanguage
import com.example.ui.AppTab
import com.example.ui.KolamViewModel
import com.example.ui.UiStrings
import com.example.ui.screens.KolamDetailScreen
import com.example.ui.screens.KolamGalleryScreen
import com.example.ui.screens.KolamStudioScreen
import com.example.ui.screens.PongalTraditionsScreen
import com.example.ui.theme.PongalKolamTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PongalKolamTheme {
                PongalKolamApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PongalKolamApp(
    viewModel: KolamViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val detailDesign = state.activeDetailDesign

    if (detailDesign != null) {
        KolamDetailScreen(
            design = detailDesign,
            language = state.language,
            isFavorite = detailDesign.id in state.favoriteIds,
            onToggleLanguage = viewModel::toggleLanguage,
            onToggleFavorite = { viewModel.toggleFavorite(detailDesign.id) },
            onBack = viewModel::closeDetail,
            onPracticeInStudio = { viewModel.openInStudio(detailDesign.id) }
        )
        return
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 720.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = UiStrings.appTitle.get(state.language),
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    },
                    actions = {
                        LanguagePillToggle(
                            language = state.language,
                            onSelectLanguage = viewModel::setLanguage,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        NavigationBarItem(
                            selected = state.currentTab == AppTab.GALLERY,
                            onClick = { viewModel.selectTab(AppTab.GALLERY) },
                            icon = {
                                Icon(
                                    imageVector = if (state.currentTab == AppTab.GALLERY) Icons.Filled.GridView else Icons.Outlined.GridView,
                                    contentDescription = UiStrings.tabGallery.get(state.language)
                                )
                            },
                            label = { Text(UiStrings.tabGallery.get(state.language)) },
                            modifier = Modifier.testTag("nav_tab_gallery")
                        )
                        NavigationBarItem(
                            selected = state.currentTab == AppTab.STUDIO,
                            onClick = { viewModel.selectTab(AppTab.STUDIO) },
                            icon = {
                                Icon(
                                    imageVector = if (state.currentTab == AppTab.STUDIO) Icons.Filled.Brush else Icons.Outlined.Brush,
                                    contentDescription = UiStrings.tabStudio.get(state.language)
                                )
                            },
                            label = { Text(UiStrings.tabStudio.get(state.language)) },
                            modifier = Modifier.testTag("nav_tab_studio")
                        )
                        NavigationBarItem(
                            selected = state.currentTab == AppTab.TRADITIONS,
                            onClick = { viewModel.selectTab(AppTab.TRADITIONS) },
                            icon = {
                                Icon(
                                    imageVector = if (state.currentTab == AppTab.TRADITIONS) Icons.Filled.AutoAwesome else Icons.Outlined.AutoAwesome,
                                    contentDescription = UiStrings.tabTraditions.get(state.language)
                                )
                            },
                            label = { Text(UiStrings.tabTraditions.get(state.language)) },
                            modifier = Modifier.testTag("nav_tab_traditions")
                        )
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        NavigationRailItem(
                            selected = state.currentTab == AppTab.GALLERY,
                            onClick = { viewModel.selectTab(AppTab.GALLERY) },
                            icon = {
                                Icon(
                                    imageVector = if (state.currentTab == AppTab.GALLERY) Icons.Filled.GridView else Icons.Outlined.GridView,
                                    contentDescription = UiStrings.tabGallery.get(state.language)
                                )
                            },
                            label = { Text(UiStrings.tabGallery.get(state.language)) }
                        )
                        NavigationRailItem(
                            selected = state.currentTab == AppTab.STUDIO,
                            onClick = { viewModel.selectTab(AppTab.STUDIO) },
                            icon = {
                                Icon(
                                    imageVector = if (state.currentTab == AppTab.STUDIO) Icons.Filled.Brush else Icons.Outlined.Brush,
                                    contentDescription = UiStrings.tabStudio.get(state.language)
                                )
                            },
                            label = { Text(UiStrings.tabStudio.get(state.language)) }
                        )
                        NavigationRailItem(
                            selected = state.currentTab == AppTab.TRADITIONS,
                            onClick = { viewModel.selectTab(AppTab.TRADITIONS) },
                            icon = {
                                Icon(
                                    imageVector = if (state.currentTab == AppTab.TRADITIONS) Icons.Filled.AutoAwesome else Icons.Outlined.AutoAwesome,
                                    contentDescription = UiStrings.tabTraditions.get(state.language)
                                )
                            },
                            label = { Text(UiStrings.tabTraditions.get(state.language)) }
                        )
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    Crossfade(
                        targetState = state.currentTab,
                        label = "tab_crossfade"
                    ) { tab ->
                        when (tab) {
                            AppTab.GALLERY -> KolamGalleryScreen(
                                state = state,
                                onSelectDay = viewModel::selectDay,
                                onSelectStyle = viewModel::selectStyle,
                                onSearchChange = viewModel::updateSearchQuery,
                                onToggleFavoritesOnly = viewModel::toggleFavoritesOnly,
                                onToggleEasyOnly = viewModel::toggleEasyOnly,
                                onClearFilters = viewModel::clearFilters,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onOpenDesign = viewModel::openDetail
                            )
                            AppTab.STUDIO -> KolamStudioScreen(
                                language = state.language,
                                stencilDesign = state.studioStencilDesign,
                                onSelectStencil = viewModel::setStudioStencil
                            )
                            AppTab.TRADITIONS -> PongalTraditionsScreen(
                                language = state.language,
                                onViewDayDesigns = viewModel::jumpToDayFromTraditions
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguagePillToggle(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = modifier
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = RoundedCornerShape(50)
            )
            .testTag("language_switcher_pill")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(3.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Translate,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .padding(start = 6.dp, end = 4.dp)
                    .size(16.dp)
            )
            LanguageChipOption(
                text = "தமிழ்",
                selected = language == AppLanguage.TAMIL,
                onClick = { onSelectLanguage(AppLanguage.TAMIL) },
                testTag = "lang_option_tamil"
            )
            Spacer(modifier = Modifier.width(2.dp))
            LanguageChipOption(
                text = "EN",
                selected = language == AppLanguage.ENGLISH,
                onClick = { onSelectLanguage(AppLanguage.ENGLISH) },
                testTag = "lang_option_english"
            )
        }
    }
}

@Composable
private fun LanguageChipOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(50))
            .background(
                if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .testTag(testTag)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
