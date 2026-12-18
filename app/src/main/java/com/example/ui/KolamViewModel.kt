package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.KolamCatalog
import com.example.data.KolamPreferencesRepository
import com.example.model.AppLanguage
import com.example.model.KolamDesign
import com.example.model.KolamStyle
import com.example.model.PongalDay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab {
    GALLERY,
    STUDIO,
    TRADITIONS
}

data class KolamUiState(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val currentTab: AppTab = AppTab.GALLERY,
    val selectedDay: PongalDay = PongalDay.ALL,
    val selectedStyle: KolamStyle? = null,
    val searchQuery: String = "",
    val favoritesOnly: Boolean = false,
    val easyOnly: Boolean = false,
    val favoriteIds: Set<String> = emptySet(),
    val filteredDesigns: List<KolamDesign> = KolamCatalog.designs,
    val activeDetailDesign: KolamDesign? = null,
    val studioStencilDesign: KolamDesign? = KolamCatalog.designs.first()
)

class KolamViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = KolamPreferencesRepository(application.applicationContext)

    private val _currentTab = MutableStateFlow(AppTab.GALLERY)
    private val _selectedDay = MutableStateFlow(PongalDay.ALL)
    private val _selectedStyle = MutableStateFlow<KolamStyle?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _favoritesOnly = MutableStateFlow(false)
    private val _easyOnly = MutableStateFlow(false)
    private val _activeDetailDesignId = MutableStateFlow<String?>(null)
    private val _studioStencilDesignId = MutableStateFlow<String?>(KolamCatalog.designs.first().id)

    private data class FilterParams(
        val day: PongalDay,
        val style: KolamStyle?,
        val query: String,
        val favoritesOnly: Boolean,
        val easyOnly: Boolean,
        val favoriteIds: Set<String>
    )

    private val filterFlow = combine(
        _selectedDay,
        _selectedStyle,
        _searchQuery,
        combine(_favoritesOnly, _easyOnly) { fav, easy -> fav to easy },
        prefsRepo.favoritesFlow
    ) { day, style, query, flags, favIds ->
        FilterParams(day, style, query, flags.first, flags.second, favIds)
    }

    private data class NavigationParams(
        val language: AppLanguage,
        val tab: AppTab,
        val detailId: String?,
        val studioId: String?
    )

    private val navFlow = combine(
        prefsRepo.languageFlow,
        _currentTab,
        _activeDetailDesignId,
        _studioStencilDesignId
    ) { lang, tab, detailId, studioId ->
        NavigationParams(lang, tab, detailId, studioId)
    }

    val uiState: StateFlow<KolamUiState> = combine(filterFlow, navFlow) { filters, nav ->
        val q = filters.query.trim().lowercase()
        val filtered = KolamCatalog.designs.filter { design ->
            val dayMatch = filters.day == PongalDay.ALL || design.pongalDay == filters.day
            val styleMatch = filters.style == null || design.style == filters.style
            val favMatch = !filters.favoritesOnly || design.id in filters.favoriteIds
            val easyMatch = !filters.easyOnly || design.difficulty == com.example.model.KolamDifficulty.EASY
            val queryMatch = q.isEmpty() ||
                design.name.en.lowercase().contains(q) ||
                design.name.ta.lowercase().contains(q) ||
                design.shortTagline.en.lowercase().contains(q) ||
                design.shortTagline.ta.lowercase().contains(q) ||
                design.pulliSpec.en.lowercase().contains(q) ||
                design.pulliSpec.ta.lowercase().contains(q) ||
                design.pongalDay.label.en.lowercase().contains(q) ||
                design.pongalDay.label.ta.lowercase().contains(q)
            dayMatch && styleMatch && favMatch && easyMatch && queryMatch
        }

        KolamUiState(
            language = nav.language,
            currentTab = nav.tab,
            selectedDay = filters.day,
            selectedStyle = filters.style,
            searchQuery = filters.query,
            favoritesOnly = filters.favoritesOnly,
            easyOnly = filters.easyOnly,
            favoriteIds = filters.favoriteIds,
            filteredDesigns = filtered,
            activeDetailDesign = nav.detailId?.let { KolamCatalog.byId(it) },
            studioStencilDesign = nav.studioId?.let { KolamCatalog.byId(it) }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = KolamUiState()
    )

    fun toggleLanguage() {
        viewModelScope.launch {
            val next = if (uiState.value.language == AppLanguage.TAMIL) {
                AppLanguage.ENGLISH
            } else {
                AppLanguage.TAMIL
            }
            prefsRepo.setLanguage(next)
        }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setLanguage(language)
        }
    }

    fun selectTab(tab: AppTab) {
        _currentTab.value = tab
    }

    fun selectDay(day: PongalDay) {
        _selectedDay.value = day
    }

    fun selectStyle(style: KolamStyle?) {
        _selectedStyle.value = if (_selectedStyle.value == style) null else style
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleFavoritesOnly() {
        _favoritesOnly.value = !_favoritesOnly.value
    }

    fun toggleEasyOnly() {
        _easyOnly.value = !_easyOnly.value
    }

    fun clearFilters() {
        _selectedDay.value = PongalDay.ALL
        _selectedStyle.value = null
        _searchQuery.value = ""
        _favoritesOnly.value = false
        _easyOnly.value = false
    }

    fun toggleFavorite(kolamId: String) {
        viewModelScope.launch {
            prefsRepo.toggleFavorite(kolamId)
        }
    }

    fun openDetail(kolamId: String) {
        _activeDetailDesignId.value = kolamId
    }

    fun closeDetail() {
        _activeDetailDesignId.value = null
    }

    fun openInStudio(kolamId: String?) {
        _studioStencilDesignId.value = kolamId
        _activeDetailDesignId.value = null
        _currentTab.value = AppTab.STUDIO
    }

    fun setStudioStencil(kolamId: String?) {
        _studioStencilDesignId.value = kolamId
    }

    fun jumpToDayFromTraditions(day: PongalDay) {
        _selectedDay.value = day
        _favoritesOnly.value = false
        _selectedStyle.value = null
        _currentTab.value = AppTab.GALLERY
    }
}
