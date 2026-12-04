package com.example.ui.components

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AdSlot
import com.example.data.VaultCatalog
import com.example.ui.AccountUiState
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberGoldContainer
import com.example.ui.theme.BorderSlate
import com.example.ui.theme.CoralLocked
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonCyanContainer
import com.example.ui.theme.OnNeonCyan
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceCardElevated
import com.example.ui.theme.SurfaceVault
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.UnlockedEmerald
import com.example.ui.theme.UnlockedEmeraldContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountUnlockSheet(
    item: AccountUiState,
    activeModalAdIndex: Int,
    onWatchPlusOne: () -> Unit,
    onOpenAdSlot: (AdSlot) -> Unit,
    onResetProgress: () -> Unit,
    onDismiss: () -> Unit
) {
    BackHandler { onDismiss() }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    val animatedProgress by animateFloatAsState(
        targetValue = item.progressFraction,
        label = "modal_watch_progress"
    )

    val modalAdSlots = listOf(
        VaultCatalog.adSlot(10),
        VaultCatalog.adSlot(11),
        VaultCatalog.adSlot(12)
    )
    val highlightedAd = modalAdSlots[activeModalAdIndex % modalAdSlots.size]

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SurfaceVault,
        contentColor = TextPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .navigationBarsPadding()
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.account.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = TextPrimary
                    )
                    Text(
                        text = item.account.tierTag,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (item.watchCount > 0) {
                        IconButton(
                            onClick = onResetProgress,
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = stringResource(R.string.reset_progress_label),
                                tint = TextSecondary
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = TextSecondary
                        )
                    }
                }
            }

            // Bilingual Hindi + English 48-Watch Instruction Banner
            Surface(
                color = AmberGoldContainer,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, AmberGold.copy(alpha = 0.55f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bolt,
                            contentDescription = null,
                            tint = AmberGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = stringResource(R.string.watch_rule_title),
                            style = MaterialTheme.typography.titleSmall,
                            color = AmberGold
                        )
                    }
                    Text(
                        text = stringResource(R.string.watch_rule_bilingual),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary
                    )
                }
            }

            // Watch Progress Tracker Card
            Surface(
                color = SurfaceCard,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(
                    1.dp,
                    if (item.isUnlocked) UnlockedEmerald.copy(alpha = 0.6f) else NeonCyan.copy(alpha = 0.45f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Watch Progress: ${item.watchCount} / ${item.requiredCount}",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (item.isUnlocked) UnlockedEmerald else NeonCyan,
                            modifier = Modifier.testTag("modal_watch_progress_text")
                        )
                        Surface(
                            color = if (item.isUnlocked) UnlockedEmeraldContainer else NeonCyanContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (item.isUnlocked) "48/48 COMPLETE" else "${item.remainingWatches} LEFT",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (item.isUnlocked) UnlockedEmerald else NeonCyan,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    LinearProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = if (item.isUnlocked) UnlockedEmerald else NeonCyan,
                        trackColor = SurfaceVault
                    )

                    if (!item.isUnlocked) {
                        Button(
                            onClick = onWatchPlusOne,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("watch_plus_one_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NeonCyan,
                                contentColor = OnNeonCyan
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayCircle,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.btn_watch_ad_plus_one),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }

            // Strict Credential Reveal Gate: Only revealed when watchCount >= 48
            if (!item.isUnlocked) {
                Surface(
                    color = SurfaceCardElevated,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CoralLocked.copy(alpha = 0.45f)),
                    modifier = Modifier.testTag("locked_credentials_box")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CoralLocked.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = CoralLocked
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.credentials_locked_title),
                                style = MaterialTheme.typography.titleSmall,
                                color = CoralLocked
                            )
                            Text(
                                text = "Complete ${item.remainingWatches} more watches to reveal Account ID & Password.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = item.isUnlocked,
                enter = fadeIn() + expandVertically()
            ) {
                Surface(
                    color = UnlockedEmeraldContainer,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, UnlockedEmerald.copy(alpha = 0.7f)),
                    modifier = Modifier.testTag("unlocked_credentials_box")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.VerifiedUser,
                                contentDescription = null,
                                tint = UnlockedEmerald
                            )
                            Text(
                                text = stringResource(R.string.credentials_unlocked_title),
                                style = MaterialTheme.typography.titleMedium,
                                color = UnlockedEmerald
                            )
                        }

                        // Account ID Row + Copy ID Button
                        CredentialRow(
                            label = "Account Name (ID)",
                            value = item.account.accountId,
                            buttonLabel = stringResource(R.string.btn_copy_id),
                            buttonTag = "copy_id_button",
                            onCopy = {
                                clipboardManager.setText(AnnotatedString(item.account.accountId))
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.copied_id_toast),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        )

                        // Password Row + Copy Password Button
                        CredentialRow(
                            label = "Password",
                            value = item.account.password,
                            buttonLabel = stringResource(R.string.btn_copy_password),
                            buttonTag = "copy_password_button",
                            onCopy = {
                                clipboardManager.setText(AnnotatedString(item.account.password))
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.copied_password_toast),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        )
                    }
                }
            }

            // Active Ad Units inside the Unlock Sheet (Ad Units #10, #11, #12)
            Text(
                text = "Active Reward & Sponsor Ad Units",
                style = MaterialTheme.typography.titleSmall,
                color = TextSecondary
            )

            NativeAdCard(
                adSlot = highlightedAd,
                onWatchClick = { onOpenAdSlot(highlightedAd) }
            )

            // Also show Ad Unit #12 Banner inside the modal so all modal slots are accessible
            val secondaryModalAd = if (highlightedAd.unitNumber == 12) {
                VaultCatalog.adSlot(10)
            } else {
                VaultCatalog.adSlot(12)
            }
            BannerAdUnit(
                adSlot = secondaryModalAd,
                onWatchClick = { onOpenAdSlot(secondaryModalAd) }
            )
        }
    }
}

@Composable
private fun CredentialRow(
    label: String,
    value: String,
    buttonLabel: String,
    buttonTag: String,
    onCopy: () -> Unit
) {
    Surface(
        color = SurfaceVault,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BorderSlate)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            OutlinedButton(
                onClick = onCopy,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag(buttonTag),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, UnlockedEmerald)
            ) {
                Icon(
                    imageVector = Icons.Default.ContentCopy,
                    contentDescription = buttonLabel,
                    tint = UnlockedEmerald,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = buttonLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = UnlockedEmerald
                )
            }
        }
    }
}
