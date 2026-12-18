package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.kolamDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "pongal_kolam_prefs"
)

class KolamPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val FAVORITES = stringSetPreferencesKey("favorite_kolam_ids")
    }

    val languageFlow: Flow<AppLanguage> = context.kolamDataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[Keys.LANGUAGE])
    }

    val favoritesFlow: Flow<Set<String>> = context.kolamDataStore.data.map { prefs ->
        prefs[Keys.FAVORITES] ?: emptySet()
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.kolamDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun toggleFavorite(kolamId: String) {
        context.kolamDataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES] ?: emptySet()
            prefs[Keys.FAVORITES] = if (kolamId in current) {
                current - kolamId
            } else {
                current + kolamId
            }
        }
    }
}
