package id.antasari.p7_modern_ui2_230104040122.ui.screen


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui2_230104040122.ui.components.AppCard
import id.antasari.p7_modern_ui2_230104040122.ui.components.AppTopBar
import id.antasari.p7_modern_ui2_230104040122.ui.components.PrimaryButton
import id.antasari.p7_modern_ui2_230104040122.ui.components.SectionHeader

@Composable
fun HomeScreen(
    userName: String,
    onViewSecurityDetailsClick: () -> Unit,
    onOpenSettingsClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    val recentActivities = listOf(
        "Login with password – 2 minutes ago",
        "Biometric enabled – Today",
        "Password changed – 3 days ago"
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column {
            AppTopBar(
                title = "Secure Dashboard",
                showNotification = true,
                onNotificationClick = { /* TODO */ }
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Hi, $userName 👋",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Your security overview",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                item {
                    AppCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Security,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    "SecureAuth Status",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    "All systems protected",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        PrimaryButton(
                            text = "View security details",
                            onClick = onViewSecurityDetailsClick
                        )
                    }
                }

                item {
                    SectionHeader(
                        title = "Quick actions",
                        actionText = "Settings",
                        onActionClick = onOpenSettingsClick
                    )
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AppCard(
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Sign-in methods",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                "Manage passwords & biometrics",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        AppCard(
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Devices,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Security settings",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                "Devices, alerts, and more",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(4.dp))
                            IconButton(onClick = onOpenSettingsClick) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null
                                )
                            }
                        }
                    }
                }

                item {
                    SectionHeader(title = "Recent activity")
                }

                items(recentActivities) { item ->
                    AppCard {
                        Text(
                            text = item,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                item {
                    Spacer(Modifier.height(8.dp))
                    PrimaryButton(
                        text = "Log out",
                        onClick = onLogoutClick
                    )
                }

                item {
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}
