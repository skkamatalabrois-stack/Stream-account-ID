package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.WatchProgressRepository
import com.example.ui.GameVaultScreen
import com.example.ui.VaultViewModel
import com.example.ui.theme.GameVaultTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        val repository = WatchProgressRepository(applicationContext)

        setContent {
            GameVaultTheme {
                val viewModel: VaultViewModel = viewModel(
                    factory = VaultViewModel.factory(repository)
                )
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                GameVaultScreen(
                    uiState = uiState,
                    onOpenAccount = viewModel::openAccountSheet,
                    onCloseAccount = viewModel::closeAccountSheet,
                    onWatchPlusOneInModal = viewModel::watchAndCountInModal,
                    onOpenAdSlot = viewModel::openAdSlot,
                    onClaimAdReward = viewModel::claimAdRewardAndClose,
                    onDismissAdOverlay = viewModel::dismissAdOverlayWithoutReward,
                    onResetAccountWatch = viewModel::resetAccountWatch
                )
            }
        }
    }
}
