package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.watchDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "gamevault_watch_progress"
)

class WatchProgressRepository(private val context: Context) {

    private fun accountWatchKey(accountId: Int) = intPreferencesKey("account_watch_$accountId")
    private val totalAdsWatchedKey = intPreferencesKey("total_ads_watched")

    val watchCountsFlow: Flow<Map<Int, Int>> = context.watchDataStore.data.map { prefs ->
        VaultCatalog.steamAccounts.associate { account ->
            val saved = prefs[accountWatchKey(account.id)] ?: 0
            account.id to saved.coerceIn(0, REQUIRED_WATCH_COUNT)
        }
    }

    val totalAdsWatchedFlow: Flow<Int> = context.watchDataStore.data.map { prefs ->
        prefs[totalAdsWatchedKey] ?: 0
    }

    suspend fun incrementWatch(accountId: Int, delta: Int = 1) {
        context.watchDataStore.edit { prefs ->
            val current = prefs[accountWatchKey(accountId)] ?: 0
            val next = (current + delta).coerceIn(0, REQUIRED_WATCH_COUNT)
            prefs[accountWatchKey(accountId)] = next
            val totalAds = prefs[totalAdsWatchedKey] ?: 0
            prefs[totalAdsWatchedKey] = totalAds + delta
        }
    }

    suspend fun resetAccountWatch(accountId: Int) {
        context.watchDataStore.edit { prefs ->
            prefs[accountWatchKey(accountId)] = 0
        }
    }
}
