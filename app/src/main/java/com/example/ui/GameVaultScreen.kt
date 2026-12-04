package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AdSlot
import com.example.data.VaultCatalog
import com.example.ui.components.AccountUnlockSheet
import com.example.ui.components.AdWatchDialog
import com.example.ui.components.BannerAdUnit
import com.example.ui.components.NativeAdCard
import com.example.ui.components.SteamAccountCard
import com.example.ui.theme.AmberGold
import com.example.ui.theme.BgObsidian
import com.example.ui.theme.BorderSlate
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonCyanContainer
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceVault
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.UnlockedEmerald

@Composable
fun GameVaultScreen(
    uiState: VaultUiState,
    onOpenAccount: (Int) -> Unit,
    onCloseAccount: () -> Unit,
    onWatchPlusOneInModal: (Int) -> Unit,
    onOpenAdSlot: (AdSlot) -> Unit,
    onClaimAdReward: () -> Unit,
    onDismissAdOverlay: () -> Unit,
    onResetAccountWatch: (Int) -> Unit
) {
    Scaffold(
        containerColor = BgObsidian,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            // Ad Unit #1: Top Sticky Leaderboard Banner
            Surface(
                color = SurfaceVault.copy(alpha = 0.96f),
                shadowElevation = 6.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    BannerAdUnit(
                        adSlot = VaultCatalog.adSlot(1),
                        onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(1)) },
                        modifier = Modifier.widthIn(max = 960.dp)
                    )
                }
            }
        },
        bottomBar = {
            // Ad Unit #9: Bottom Sticky Banner
            Surface(
                color = SurfaceVault.copy(alpha = 0.96f),
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    BannerAdUnit(
                        adSlot = VaultCatalog.adSlot(9),
                        onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(9)) },
                        modifier = Modifier.widthIn(max = 960.dp)
                    )
                }
            }
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            val isWideScreen = maxWidth >= 600.dp

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 960.dp)
                    .testTag("vault_accounts_list"),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Hero Banner with Custom Artwork
                item(key = "hero_banner") {
                    HeroVaultCard(
                        unlockedCount = uiState.unlockedCount,
                        totalAccounts = uiState.accounts.size,
                        activeAdUnits = uiState.totalAdSlotsCount,
                        totalAdsWatched = uiState.totalAdsWatched
                    )
                }

                // Ad Unit #2: Hero Sponsor Ad Card
                item(key = "ad_slot_2") {
                    NativeAdCard(
                        adSlot = VaultCatalog.adSlot(2),
                        onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(2)) }
                    )
                }

                // Bilingual 48-Watch Instruction Banner on Main Screen
                item(key = "bilingual_instruction_banner") {
                    Surface(
                        color = SurfaceCard,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = NeonCyan,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = stringResource(R.string.watch_rule_bilingual),
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary
                            )
                        }
                    }
                }

                // 12 Steam Accounts grouped in pairs with Ad Units #3, #4, #5, #6, #7 interleaved
                val accountPairs = uiState.accounts.chunked(2)
                val interleavedAdUnits = listOf(3, 4, 5, 6, 7)

                accountPairs.forEachIndexed { pairIndex, pair ->
                    if (isWideScreen && pair.size == 2) {
                        item(key = "account_pair_$pairIndex") {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                SteamAccountCard(
                                    item = pair[0],
                                    onOpenUnlock = { onOpenAccount(pair[0].account.id) },
                                    modifier = Modifier.weight(1f)
                                )
                                SteamAccountCard(
                                    item = pair[1],
                                    onOpenUnlock = { onOpenAccount(pair[1].account.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    } else {
                        pair.forEach { accountItem ->
                            item(key = "account_${accountItem.account.id}") {
                                SteamAccountCard(
                                    item = accountItem,
                                    onOpenUnlock = { onOpenAccount(accountItem.account.id) }
                                )
                            }
                        }
                    }

                    // Place Ad Units #3..#7 between account sections
                    if (pairIndex < interleavedAdUnits.size) {
                        val adUnitNum = interleavedAdUnits[pairIndex]
                        item(key = "ad_slot_$adUnitNum") {
                            NativeAdCard(
                                adSlot = VaultCatalog.adSlot(adUnitNum),
                                onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(adUnitNum)) }
                            )
                        }
                    }
                }

                // Ad Unit #8: Pre-Footer Sponsor Ad Card
                item(key = "ad_slot_8") {
                    NativeAdCard(
                        adSlot = VaultCatalog.adSlot(8),
                        onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(8)) }
                    )
                }

                // Quick Access Strip for Modal / Flow Ad Units #10, #11, #12
                item(key = "flow_ad_units_showcase") {
                    FlowAdUnitsShowcase(
                        onOpenAdSlot = onOpenAdSlot
                    )
                }

                // Community & Steam Guard Disclaimer Card
                item(key = "disclaimer_card") {
                    DisclaimerFooterCard()
                }
            }
        }
    }

    // 48-Watch & Credentials Modal Bottom Sheet
    val selectedAccount = uiState.selectedAccount
    if (selectedAccount != null) {
        AccountUnlockSheet(
            item = selectedAccount,
            activeModalAdIndex = uiState.activeModalAdIndex,
            onWatchPlusOne = { onWatchPlusOneInModal(selectedAccount.account.id) },
            onOpenAdSlot = onOpenAdSlot,
            onResetProgress = { onResetAccountWatch(selectedAccount.account.id) },
            onDismiss = onCloseAccount
        )
    }

    // Active Sponsored Ad Overlay
    val adOverlay = uiState.activeAdOverlay
    if (adOverlay != null) {
        AdWatchDialog(
            overlay = adOverlay,
            onClaimReward = onClaimAdReward,
            onDismiss = onDismissAdOverlay
        )
    }
}

@Composable
private fun HeroVaultCard(
    unlockedCount: Int,
    totalAccounts: Int,
    activeAdUnits: Int,
    totalAdsWatched: Int
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(SurfaceCard)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_vault_banner_1796374153867),
            contentDescription = "Steam Vault Hero Banner",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            BgObsidian.copy(alpha = 0.25f),
                            BgObsidian.copy(alpha = 0.78f),
                            BgObsidian.copy(alpha = 0.96f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
                .align(Alignment.BottomStart),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                color = NeonCyanContainer.copy(alpha = 0.9f),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.6f))
            ) {
                Text(
                    text = stringResource(R.string.hero_badge),
                    style = MaterialTheme.typography.labelSmall,
                    color = NeonCyan,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Text(
                text = stringResource(R.string.hero_title),
                style = MaterialTheme.typography.headlineLarge,
                color = TextPrimary
            )

            Text(
                text = stringResource(R.string.hero_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatChip(
                    icon = Icons.Default.LockOpen,
                    label = "Unlocked: $unlockedCount/$totalAccounts",
                    accent = UnlockedEmerald,
                    modifier = Modifier.weight(1f)
                )
                StatChip(
                    icon = Icons.Default.Campaign,
                    label = "Ads: $activeAdUnits Active",
                    accent = AmberGold,
                    modifier = Modifier.weight(1f)
                )
                StatChip(
                    icon = Icons.Default.Shield,
                    label = "Watched: $totalAdsWatched",
                    accent = NeonCyan,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun StatChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = SurfaceVault.copy(alpha = 0.88f),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.size(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextPrimary,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun FlowAdUnitsShowcase(
    onOpenAdSlot: (AdSlot) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Rewarded & Interstitial Ad Units (#10 – #12)",
            style = MaterialTheme.typography.titleSmall,
            color = ElectricIndigo
        )
        NativeAdCard(
            adSlot = VaultCatalog.adSlot(10),
            onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(10)) }
        )
        NativeAdCard(
            adSlot = VaultCatalog.adSlot(11),
            onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(11)) }
        )
        NativeAdCard(
            adSlot = VaultCatalog.adSlot(12),
            onWatchClick = { onOpenAdSlot(VaultCatalog.adSlot(12)) }
        )
    }
}

@Composable
private fun DisclaimerFooterCard() {
    Surface(
        color = SurfaceVault,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BorderSlate),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("disclaimer_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Shield,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stringResource(R.string.disclaimer_title),
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary
                )
            }
            Text(
                text = stringResource(R.string.disclaimer_body),
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
    }
}
