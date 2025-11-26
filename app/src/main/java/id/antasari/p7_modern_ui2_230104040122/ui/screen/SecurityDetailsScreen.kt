package id.antasari.p7_modern_ui2_230104040122.ui.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui2_230104040122.ui.components.AppCard
import id.antasari.p7_modern_ui2_230104040122.ui.components.AppTopBar
import id.antasari.p7_modern_ui2_230104040122.ui.components.SectionHeader

@Composable
fun SecurityDetailsScreen(
    userName: String,
    onBackClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column {
            AppTopBar(
                title = "Security details",
                showBack = true,
                onBackClick = onBackClick
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Account of $userName",
                    style = MaterialTheme.typography.bodyMedium
                )

                AppCard {
                    Row {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Overall security",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Score 92 / 100 – Very strong",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                SectionHeader(title = "Categories")

                AppCard {
                    Row {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Sign-in & passwords",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "All sign-in methods are protected.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                AppCard {
                    Row {
                        Icon(
                            imageVector = Icons.Default.Devices,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Devices & sessions",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Only trusted devices are signed in.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                AppCard {
                    Row {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Alerts & notifications",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Login alerts and new device alerts are enabled.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}
