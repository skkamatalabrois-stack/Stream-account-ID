package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AdSlot
import com.example.data.REQUIRED_WATCH_COUNT
import com.example.data.SteamAccount
import com.example.data.VaultCatalog
import com.example.data.WatchProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AccountUiState(
    val account: SteamAccount,
    val watchCount: Int,
    val requiredCount: Int = REQUIRED_WATCH_COUNT
) {
    val isUnlocked: Boolean get() = watchCount >= requiredCount
    val progressFraction: Float get() = (watchCount.toFloat() / requiredCount.toFloat()).coerceIn(0f, 1f)
    val remainingWatches: Int get() = (requiredCount - watchCount).coerceAtLeast(0)
}

data class ActiveAdOverlay(
    val adSlot: AdSlot,
    val targetAccountId: Int,
    val targetAccountTitle: String,
    val isAutoMilestone: Boolean = false
)

data class VaultUiState(
    val accounts: List<AccountUiState> = emptyList(),
    val selectedAccountId: Int? = null,
    val totalAdsWatched: Int = 0,
    val activeAdOverlay: ActiveAdOverlay? = null,
    val activeModalAdIndex: Int = 0
) {
    val selectedAccount: AccountUiState?
        get() = accounts.firstOrNull { it.account.id == selectedAccountId }

    val unlockedCount: Int
        get() = accounts.count { it.isUnlocked }

    val totalAdSlotsCount: Int
        get() = VaultCatalog.adSlots.size
}

class VaultViewModel(
    private val repository: WatchProgressRepository
) : ViewModel() {

    private val selectedAccountIdFlow = MutableStateFlow<Int?>(null)
    private val activeAdOverlayFlow = MutableStateFlow<ActiveAdOverlay?>(null)
    private val activeModalAdIndexFlow = MutableStateFlow(0)

    val uiState: StateFlow<VaultUiState> = combine(
        repository.watchCountsFlow,
        repository.totalAdsWatchedFlow,
        selectedAccountIdFlow,
        activeAdOverlayFlow,
        activeModalAdIndexFlow
    ) { watchCounts, totalAds, selectedId, adOverlay, modalAdIdx ->
        val accountItems = VaultCatalog.steamAccounts.map { account ->
            AccountUiState(
                account = account,
                watchCount = watchCounts[account.id] ?: 0
            )
        }
        VaultUiState(
            accounts = accountItems,
            selectedAccountId = selectedId,
            totalAdsWatched = totalAds,
            activeAdOverlay = adOverlay,
            activeModalAdIndex = modalAdIdx
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = VaultUiState(
            accounts = VaultCatalog.steamAccounts.map { AccountUiState(it, 0) }
        )
    )

    fun openAccountSheet(accountId: Int) {
        selectedAccountIdFlow.value = accountId
    }

    fun closeAccountSheet() {
        selectedAccountIdFlow.value = null
    }

    /**
     * Triggered by "Watch Ad / Count (+1)" inside the account unlock sheet.
     * Immediately increments watch count by 1, rotates the modal ad slot preview,
     * and pops Interstitial Ad Unit #11 on milestone checkpoints (12, 24, 36, 48).
     */
    fun watchAndCountInModal(accountId: Int) {
        val currentAccount = uiState.value.accounts.firstOrNull { it.account.id == accountId } ?: return
        if (currentAccount.isUnlocked) return

        val nextCount = (currentAccount.watchCount + 1).coerceAtMost(REQUIRED_WATCH_COUNT)
        viewModelScope.launch {
            repository.incrementWatch(accountId, 1)
        }
        activeModalAdIndexFlow.value = (activeModalAdIndexFlow.value + 1) % 3

        if (nextCount == 12 || nextCount == 24 || nextCount == 36 || nextCount == REQUIRED_WATCH_COUNT) {
            activeAdOverlayFlow.value = ActiveAdOverlay(
                adSlot = VaultCatalog.adSlot(11),
                targetAccountId = accountId,
                targetAccountTitle = currentAccount.account.title,
                isAutoMilestone = true
            )
        }
    }

    /**
     * Triggered when the user taps any of the 12 visible Ad Units (#1..#12) to view/watch an ad.
     * Targets the currently selected account (or the first locked account if none is selected).
     */
    fun openAdSlot(adSlot: AdSlot) {
        val currentState = uiState.value
        val target = currentState.selectedAccount?.takeIf { !it.isUnlocked }
            ?: currentState.accounts.firstOrNull { !it.isUnlocked }
            ?: currentState.accounts.first()

        activeAdOverlayFlow.value = ActiveAdOverlay(
            adSlot = adSlot,
            targetAccountId = target.account.id,
            targetAccountTitle = target.account.title,
            isAutoMilestone = false
        )
    }

    fun claimAdRewardAndClose() {
        val overlay = activeAdOverlayFlow.value ?: return
        val currentAccount = uiState.value.accounts.firstOrNull { it.account.id == overlay.targetAccountId }
        activeAdOverlayFlow.value = null

        if (!overlay.isAutoMilestone && currentAccount != null && !currentAccount.isUnlocked) {
            viewModelScope.launch {
                repository.incrementWatch(overlay.targetAccountId, 1)
            }
        }
    }

    fun dismissAdOverlayWithoutReward() {
        activeAdOverlayFlow.value = null
    }

    fun resetAccountWatch(accountId: Int) {
        viewModelScope.launch {
            repository.resetAccountWatch(accountId)
        }
    }

    companion object {
        fun factory(repository: WatchProgressRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return VaultViewModel(repository) as T
                }
            }
    }
}
