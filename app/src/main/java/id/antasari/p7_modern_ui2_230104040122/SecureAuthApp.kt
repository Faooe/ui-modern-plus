package id.antasari.p7_modern_ui2_230104040122

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import id.antasari.p7_modern_ui2_230104040122.auth.AuthUiState
import id.antasari.p7_modern_ui2_230104040122.auth.AuthViewModel
import id.antasari.p7_modern_ui2_230104040122.auth.AuthViewModelFactory
import id.antasari.p7_modern_ui2_230104040122.data.AccountStorage
import id.antasari.p7_modern_ui2_230104040122.navigation.AppNavHost
import id.antasari.p7_modern_ui2_230104040122.ui.theme.P7ModernUiTheme

@Composable
fun SecureAuthApp() {
    val context = LocalContext.current
    val storage = remember { AccountStorage(context) }
    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(storage)
    )

    val uiState: AuthUiState = authViewModel.uiState
    val navController = rememberNavController()

    P7ModernUiTheme(darkTheme = uiState.isDarkTheme) {
        AppNavHost(
            navController = navController,
            authViewModel = authViewModel
        )
    }
}