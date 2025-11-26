package id.antasari.p7_modern_ui2_230104040122.data


import android.content.Context
import android.content.SharedPreferences

data class StoredAccount(
    val name: String,
    val email: String,
    val password: String,
    val biometricEnabled: Boolean,
    val isDarkTheme: Boolean,
    val loginAlertsEnabled: Boolean,
    val newDeviceAlertsEnabled: Boolean,
    val publicWifiWarningEnabled: Boolean
)

class AccountStorage(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("secure_auth_prefs", Context.MODE_PRIVATE)

    fun saveAccount(account: StoredAccount) {
        prefs.edit()
            .putString("name", account.name)
            .putString("email", account.email)
            .putString("password", account.password)
            .putBoolean("biometricEnabled", account.biometricEnabled)
            .putBoolean("darkTheme", account.isDarkTheme)
            .putBoolean("loginAlerts", account.loginAlertsEnabled)
            .putBoolean("newDeviceAlerts", account.newDeviceAlertsEnabled)
            .putBoolean("wifiWarning", account.publicWifiWarningEnabled)
            .apply()
    }

    fun loadAccount(): StoredAccount? {
        val email = prefs.getString("email", null) ?: return null
        val name = prefs.getString("name", "") ?: ""
        val password = prefs.getString("password", "") ?: ""
        val biometricEnabled = prefs.getBoolean("biometricEnabled", false)
        val darkTheme = prefs.getBoolean("darkTheme", false)
        val loginAlerts = prefs.getBoolean("loginAlerts", true)
        val newDeviceAlerts = prefs.getBoolean("newDeviceAlerts", true)
        val wifiWarning = prefs.getBoolean("wifiWarning", true)

        return StoredAccount(
            name = name,
            email = email,
            password = password,
            biometricEnabled = biometricEnabled,
            isDarkTheme = darkTheme,
            loginAlertsEnabled = loginAlerts,
            newDeviceAlertsEnabled = newDeviceAlerts,
            publicWifiWarningEnabled = wifiWarning
        )
    }

    fun clearAccount() {
        prefs.edit().clear().apply()
    }

    fun updateDarkTheme(enabled: Boolean) {
        prefs.edit().putBoolean("darkTheme", enabled).apply()
    }

    fun updateBiometricEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("biometricEnabled", enabled).apply()
    }

    fun updateAlerts(
        loginAlerts: Boolean,
        newDeviceAlerts: Boolean,
        wifiWarning: Boolean
    ) {
        prefs.edit()
            .putBoolean("loginAlerts", loginAlerts)
            .putBoolean("newDeviceAlerts", newDeviceAlerts)
            .putBoolean("wifiWarning", wifiWarning)
            .apply()
    }
}
