package id.antasari.p7_modern_ui2_230104040122.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.p7_modern_ui2_230104040122.auth.AuthViewModel
import id.antasari.p7_modern_ui2_230104040122.biometric.isBiometricAvailable
import id.antasari.p7_modern_ui2_230104040122.biometric.showBiometricPrompt
import id.antasari.p7_modern_ui2_230104040122.ui.screen.CreateAccountScreen
import id.antasari.p7_modern_ui2_230104040122.ui.screen.HomeScreen
import id.antasari.p7_modern_ui2_230104040122.ui.screen.LoginScreen
import id.antasari.p7_modern_ui2_230104040122.ui.screen.SecurityDetailsScreen
import id.antasari.p7_modern_ui2_230104040122.ui.screen.SettingsScreen

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val SECURITY_DETAILS = "security_details"
    const val SETTINGS = "settings"
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    val uiState = authViewModel.uiState
    val context = LocalContext.current

    // Cek ketersediaan biometric sekali di awal
    LaunchedEffect(Unit) {
        authViewModel.setBiometricAvailable(isBiometricAvailable(context))
    }

    NavHost(
        navController = navController,
        startDestination = if (uiState.isSignedIn) Routes.HOME else Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            val newState = authViewModel.uiState

            LoginScreen(
                errorMessage = newState.loginError,
                // tombol aktif kalau device support & user meng-aktifkan di settings / setelah register
                isBiometricEnabled = newState.isBiometricAvailable && newState.isBiometricEnabled,
                onSignInClick = { email, password ->
                    authViewModel.login(email, password) {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                },
                onCreateAccountClick = {
                    navController.navigate(Routes.REGISTER)
                },
                onBiometricClick = {
                    // 🔒 Aman: jangan paksa cast, supaya nggak force close
                    val activity = context as? FragmentActivity
                    if (activity != null) {
                        showBiometricPrompt(
                            activity = activity,
                            onSuccess = {
                                authViewModel.onBiometricAuthenticated {
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.LOGIN) { inclusive = true }
                                    }
                                }
                            },
                            onError = {
                                // TODO: bisa kamu sambungkan ke Snackbar / Toast kalau mau
                                // misal: "Biometric error: $it"
                            }
                        )
                    } else {
                        // Kalau entah kenapa context bukan FragmentActivity,
                        // kita diam saja, yang penting tidak crash
                    }
                }
            )
        }

        composable(Routes.REGISTER) {
            CreateAccountScreen(
                onSignUpClick = { name, email, password ->
                    authViewModel.register(name, email, password) {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                },
                onBackToLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.HOME) {
            val state = authViewModel.uiState
            HomeScreen(
                userName = state.name.ifBlank { "User" },
                onViewSecurityDetailsClick = {
                    navController.navigate(Routes.SECURITY_DETAILS)
                },
                onOpenSettingsClick = {
                    navController.navigate(Routes.SETTINGS)
                },
                onLogoutClick = {
                    authViewModel.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.SECURITY_DETAILS) {
            val state = authViewModel.uiState
            SecurityDetailsScreen(
                userName = state.name.ifBlank { "User" },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.SETTINGS) {
            val state = authViewModel.uiState
            SettingsScreen(
                biometricEnabled = state.isBiometricEnabled,
                darkTheme = state.isDarkTheme,
                loginAlerts = state.loginAlertsEnabled,
                newDeviceAlerts = state.newDeviceAlertsEnabled,
                wifiWarning = state.publicWifiWarningEnabled,
                onBackClick = { navController.popBackStack() },
                onBiometricToggle = { enabled ->
                    authViewModel.setBiometricEnabled(enabled)
                },
                onDarkThemeToggle = { enabled ->
                    authViewModel.toggleDarkTheme(enabled)
                },
                onLoginAlertsToggle = { enabled ->
                    authViewModel.updateAlerts(
                        loginAlerts = enabled,
                        newDeviceAlerts = state.newDeviceAlertsEnabled,
                        wifiWarning = state.publicWifiWarningEnabled
                    )
                },
                onNewDeviceAlertsToggle = { enabled ->
                    authViewModel.updateAlerts(
                        loginAlerts = state.loginAlertsEnabled,
                        newDeviceAlerts = enabled,
                        wifiWarning = state.publicWifiWarningEnabled
                    )
                },
                onWifiWarningToggle = { enabled ->
                    authViewModel.updateAlerts(
                        loginAlerts = state.loginAlertsEnabled,
                        newDeviceAlerts = state.newDeviceAlertsEnabled,
                        wifiWarning = enabled
                    )
                },
                onDeleteAccountClick = {
                    authViewModel.deleteAccount {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(Routes.HOME) { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}
