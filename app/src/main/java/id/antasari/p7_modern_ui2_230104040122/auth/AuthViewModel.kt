package id.antasari.p7_modern_ui2_230104040122.auth

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import id.antasari.p7_modern_ui2_230104040122.data.AccountStorage
import id.antasari.p7_modern_ui2_230104040122.data.StoredAccount

data class AuthUiState(
    val name: String = "",
    val email: String = "",
    val isSignedIn: Boolean = false,
    val loginError: String? = null,
    val isBiometricAvailable: Boolean = false,
    val isBiometricEnabled: Boolean = false,
    val isDarkTheme: Boolean = false,
    val loginAlertsEnabled: Boolean = true,
    val newDeviceAlertsEnabled: Boolean = true,
    val publicWifiWarningEnabled: Boolean = true
)

class AuthViewModel(
    private val storage: AccountStorage
) : ViewModel() {

    var uiState by mutableStateOf(AuthUiState())
        private set

    private var storedPassword: String? = null

    init {
        val account = storage.loadAccount()
        if (account != null) {
            storedPassword = account.password
            uiState = uiState.copy(
                name = account.name,
                email = account.email,
                isBiometricEnabled = account.biometricEnabled,
                isDarkTheme = account.isDarkTheme,
                loginAlertsEnabled = account.loginAlertsEnabled,
                newDeviceAlertsEnabled = account.newDeviceAlertsEnabled,
                publicWifiWarningEnabled = account.publicWifiWarningEnabled
            )
        }
    }

    fun setBiometricAvailable(available: Boolean) {
        uiState = uiState.copy(isBiometricAvailable = available)
    }

    fun register(
        name: String,
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        if (name.isBlank() || email.isBlank() || password.isBlank()) {
            uiState = uiState.copy(loginError = "All fields are required")
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            uiState = uiState.copy(loginError = "Invalid email format")
            return
        }

        // ✅ Setelah register, kita otomatis aktifkan biometric
        val account = StoredAccount(
            name = name,
            email = email,
            password = password,
            biometricEnabled = true, // <- langsung diaktifkan
            isDarkTheme = uiState.isDarkTheme,
            loginAlertsEnabled = uiState.loginAlertsEnabled,
            newDeviceAlertsEnabled = uiState.newDeviceAlertsEnabled,
            publicWifiWarningEnabled = uiState.publicWifiWarningEnabled
        )
        storage.saveAccount(account)
        storedPassword = password

        uiState = uiState.copy(
            name = name,
            email = email,
            isBiometricEnabled = true,   // <- state juga diset true
            loginError = null
        )

        onSuccess()
    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            uiState = uiState.copy(loginError = "Email and password are required")
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            uiState = uiState.copy(loginError = "Invalid email format")
            return
        }
        if (email != uiState.email || password != storedPassword) {
            uiState = uiState.copy(loginError = "Email or password is incorrect")
            return
        }

        uiState = uiState.copy(isSignedIn = true, loginError = null)
        onSuccess()
    }

    fun logout() {
        uiState = uiState.copy(isSignedIn = false)
    }

    fun deleteAccount(onDeleted: () -> Unit) {
        storage.clearAccount()
        storedPassword = null
        uiState = AuthUiState(isDarkTheme = uiState.isDarkTheme)
        onDeleted()
    }

    fun onBiometricAuthenticated(onSuccess: () -> Unit) {
        uiState = uiState.copy(isSignedIn = true, loginError = null)
        onSuccess()
    }

    fun toggleDarkTheme(enabled: Boolean) {
        uiState = uiState.copy(isDarkTheme = enabled)
        storage.updateDarkTheme(enabled)
    }

    fun setBiometricEnabled(enabled: Boolean) {
        uiState = uiState.copy(isBiometricEnabled = enabled)
        storage.updateBiometricEnabled(enabled)
    }

    fun updateAlerts(
        loginAlerts: Boolean,
        newDeviceAlerts: Boolean,
        wifiWarning: Boolean
    ) {
        uiState = uiState.copy(
            loginAlertsEnabled = loginAlerts,
            newDeviceAlertsEnabled = newDeviceAlerts,
            publicWifiWarningEnabled = wifiWarning
        )
        storage.updateAlerts(loginAlerts, newDeviceAlerts, wifiWarning)
    }
}

class AuthViewModelFactory(
    private val storage: AccountStorage
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            return AuthViewModel(storage) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
