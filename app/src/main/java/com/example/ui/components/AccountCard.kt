package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.AccountUiState
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberGoldContainer
import com.example.ui.theme.BorderSlate
import com.example.ui.theme.CoralLocked
import com.example.ui.theme.CoralLockedContainer
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonCyanContainer
import com.example.ui.theme.OnNeonCyan
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceVault
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.UnlockedEmerald
import com.example.ui.theme.UnlockedEmeraldContainer

@Composable
fun SteamAccountCard(
    item: AccountUiState,
    onOpenUnlock: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = item.progressFraction,
        label = "account_progress_${item.account.id}"
    )

    val borderColor = when {
        item.isUnlocked -> UnlockedEmerald.copy(alpha = 0.7f)
        item.watchCount > 0 -> NeonCyan.copy(alpha = 0.5f)
        else -> BorderSlate
    }

    val statusLabel = when {
        item.isUnlocked -> stringResource(R.string.status_unlocked)
        item.watchCount > 0 -> stringResource(R.string.status_in_progress)
        else -> stringResource(R.string.status_locked)
    }

    val statusColor = when {
        item.isUnlocked -> UnlockedEmerald
        item.watchCount > 0 -> AmberGold
        else -> CoralLocked
    }

    val statusContainer = when {
        item.isUnlocked -> UnlockedEmeraldContainer
        item.watchCount > 0 -> AmberGoldContainer
        else -> CoralLockedContainer
    }

    val buttonLabel = when {
        item.isUnlocked -> stringResource(R.string.btn_view_credentials)
        item.watchCount > 0 -> stringResource(R.string.btn_continue_watch)
        else -> stringResource(R.string.btn_unlock_credentials)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("steam_account_card_${item.account.id}"),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceCard,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (item.isUnlocked) UnlockedEmeraldContainer else NeonCyanContainer
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "#${item.account.id.toString().padStart(2, '0')}",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (item.isUnlocked) UnlockedEmerald else NeonCyan
                        )
                    }

                    Column {
                        Text(
                            text = item.account.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = item.account.tierTag,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Surface(
                    color = statusContainer,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, statusColor.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = when {
                                item.isUnlocked -> Icons.Default.VerifiedUser
                                item.watchCount > 0 -> Icons.Default.PlayArrow
                                else -> Icons.Default.Lock
                            },
                            contentDescription = null,
                            tint = statusColor,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = statusLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = statusColor
                        )
                    }
                }
            }

            // Watch progress tracker
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Watch Progress: ${item.watchCount} / ${item.requiredCount}",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (item.isUnlocked) UnlockedEmerald else TextPrimary
                    )
                    Text(
                        text = if (item.isUnlocked) "48/48 Done" else "${item.remainingWatches} left",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                }

                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = if (item.isUnlocked) UnlockedEmerald else NeonCyan,
                    trackColor = SurfaceVault
                )
            }

            // Masked preview when locked vs Ready badge when unlocked
            Surface(
                color = SurfaceVault,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, BorderSlate)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (item.isUnlocked) {
                            "ID & Password Ready to Copy"
                        } else {
                            "ID: ••••••••••   |   PASS: ••••••••••"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = if (item.isUnlocked) UnlockedEmerald else TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Icon(
                        imageVector = if (item.isUnlocked) Icons.Default.LockOpen else Icons.Default.Lock,
                        contentDescription = null,
                        tint = if (item.isUnlocked) UnlockedEmerald else TextMuted,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Button(
                onClick = onOpenUnlock,
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("unlock_account_button_${item.account.id}"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (item.isUnlocked) UnlockedEmerald else NeonCyan,
                    contentColor = OnNeonCyan
                )
            ) {
                Icon(
                    imageVector = if (item.isUnlocked) Icons.Default.Key else Icons.Default.LockOpen,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = buttonLabel,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
