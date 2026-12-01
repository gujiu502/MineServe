package com.devwithzachary.mineserve.ui.screens.cloud

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.devwithzachary.mineserve.cloud.CloudAccountProfile
import com.devwithzachary.mineserve.cloud.CloudAccountState
import com.devwithzachary.mineserve.designsystem.components.MineServeCard
import com.devwithzachary.mineserve.designsystem.components.MineServeDialog
import com.devwithzachary.mineserve.designsystem.components.MineServeTableContainer
import com.devwithzachary.mineserve.designsystem.components.MineServeTableMonoText
import com.devwithzachary.mineserve.designsystem.components.MineServeTableRow
import com.devwithzachary.mineserve.designsystem.theme.LocalMineServeMonoFontFamily
import com.devwithzachary.mineserve.ui.theme.LayoutManager
import kotlinx.coroutines.delay
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MineServeCloudScreen(
    cloudState: CloudAccountState,
    onBack: () -> Unit,
    onRefreshCloud: () -> Unit,
    onSignOutCloud: () -> Unit,
    onRequestCloudOtp: (email: String, onResult: (Result<Unit>) -> Unit) -> Unit = { _, _ -> },
    onVerifyCloudOtp: (email: String, code: String, onResult: (Result<CloudAccountProfile>) -> Unit) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier
) {
    val monoFont = LocalMineServeMonoFontFamily.current
    var otpEmail by remember { mutableStateOf("") }
    var otpCode by remember { mutableStateOf("") }
    var otpSent by remember { mutableStateOf(false) }
    var otpBusy by remember { mutableStateOf(false) }
    var otpFeedback by remember { mutableStateOf<String?>(null) }
    var otpIsError by remember { mutableStateOf(false) }
    var showSignOutConfirm by remember { mutableStateOf(false) }

    LaunchedEffect(cloudState.isLinked) {
        if (cloudState.isLinked) {
            otpSent = false
            otpCode = ""
            otpFeedback = null
            otpIsError = false
        }
        while (cloudState.isLinked) {
            onRefreshCloud()
            delay(15_000L)
        }
    }

    val profile = cloudState.profile

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("MineServe 雲端", fontWeight = FontWeight.Bold)
                        Surface(
                            shape = ShapeDefaults.Small,
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = "CLOUD",
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    navigationIconContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = LayoutManager.screenHorizontalPadding, vertical = LayoutManager.screenVerticalPadding)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(LayoutManager.cardSpacing)
        ) {
            // Account Status Card
            MineServeCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Cloud,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = if (cloudState.isLinked) "連結帳號" else "登入MineServe雲端服務",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (cloudState.isLinked && profile != null) {
                            Surface(
                                shape = ShapeDefaults.Small,
                                color = MaterialTheme.colorScheme.tertiaryContainer
                            ) {
                                Text(
                                    text = profile.tier,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    if (!cloudState.isLinked) {
                        Text(
                            text = "輸入 MineServe 雲端帳號的電子郵件地址。",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        OutlinedTextField(
                            value = otpEmail,
                            onValueChange = {
                                otpEmail = it
                                if (otpIsError) otpFeedback = null
                            },
                            label = { Text("電子郵件地址") },
                            singleLine = true,
                            enabled = !otpBusy && !otpSent,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            modifier = Modifier.fillMaxWidth()
                        )

                        if (!otpSent) {
                            Button(
                                onClick = {
                                    val trimmed = otpEmail.trim()
                                    if (trimmed.isBlank() || !trimmed.contains("@")) {
                                        otpIsError = true
                                        otpFeedback = "Please enter a valid email address."
                                        return@Button
                                    }
                                    otpBusy = true
                                    otpFeedback = null
                                    otpIsError = false
                                    onRequestCloudOtp(trimmed) { result ->
                                        otpBusy = false
                                        result.fold(
                                            onSuccess = {
                                                otpSent = true
                                                otpCode = ""
                                                otpIsError = false
                                                otpFeedback = "A 6-digit verification code has been sent to $trimmed."
                                            },
                                            onFailure = { err ->
                                                otpIsError = true
                                                otpFeedback = err.message ?: "無法傳送驗證碼。"
                                            }
                                        )
                                    }
                                },
                                enabled = !otpBusy && otpEmail.isNotBlank(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                shape = ShapeDefaults.Medium,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (otpBusy) {
                                    CircularProgressIndicator(
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                }
                                Text("送出登入代碼", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            OutlinedTextField(
                                value = otpCode,
                                onValueChange = { input ->
                                    otpCode = input.filter { it.isDigit() }.take(6)
                                    if (otpIsError) otpFeedback = null
                                },
                                label = { Text("6位數驗證碼") },
                                textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = monoFont),
                                singleLine = true,
                                enabled = !otpBusy,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Button(
                                onClick = {
                                    otpBusy = true
                                    otpFeedback = null
                                    otpIsError = false
                                    onVerifyCloudOtp(otpEmail.trim(), otpCode) { result ->
                                        otpBusy = false
                                        result.fold(
                                            onSuccess = {
                                                otpSent = false
                                                otpCode = ""
                                                otpFeedback = null
                                                otpIsError = false
                                            },
                                            onFailure = { err ->
                                                otpIsError = true
                                                otpFeedback = err.message ?: "驗證碼不正確。"
                                            }
                                        )
                                    }
                                },
                                enabled = !otpBusy && otpCode.length == 6,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                shape = ShapeDefaults.Medium,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (otpBusy) {
                                    CircularProgressIndicator(
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                }
                                Text("驗證並登入", fontWeight = FontWeight.Bold)
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                TextButton(
                                    onClick = {
                                        otpSent = false
                                        otpCode = ""
                                        otpFeedback = null
                                        otpIsError = false
                                    },
                                    enabled = !otpBusy
                                ) {
                                    Text("更改電子郵件")
                                }
                                TextButton(
                                    onClick = {
                                        otpBusy = true
                                        otpFeedback = null
                                        otpIsError = false
                                        onRequestCloudOtp(otpEmail.trim()) { result ->
                                            otpBusy = false
                                            result.fold(
                                                onSuccess = {
                                                    otpIsError = false
                                                    otpFeedback = "New 6-digit code sent to ${otpEmail.trim()}."
                                                },
                                                onFailure = { err ->
                                                    otpIsError = true
                                                    otpFeedback = err.message ?: "無法重新發送代碼。"
                                                }
                                            )
                                        }
                                    },
                                    enabled = !otpBusy
                                ) {
                                    Text("重新發送代碼")
                                }
                            }
                        }

                        otpFeedback?.let { msg ->
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (otpIsError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                            )
                        }
                    } else {
                        Text(
                            text = profile?.email ?: "帳號已連結",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (profile != null && profile.storageQuotaBytes > 0L) {
                            val usedMb = profile.storageUsedBytes / (1024.0 * 1024.0)
                            val quotaGb = profile.storageQuotaBytes / (1024L * 1024L * 1024L)
                            val progress = (profile.storageUsedBytes.toFloat() / profile.storageQuotaBytes.toFloat()).coerceIn(0f, 1f)
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                MineServeTableMonoText(
                                    text = String.format(Locale.US, "Cloud Backups: %.1f MB / %d GB", usedMb, quotaGb),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                LinearProgressIndicator(
                                    progress = { progress },
                                    color = MaterialTheme.colorScheme.tertiary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                )
                            }
                        }

                        if (profile != null && profile.activeSubdomains.isNotEmpty()) {
                            Text(
                                text = "活躍地址",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            MineServeTableContainer {
                                profile.activeSubdomains.forEachIndexed { index, sub ->
                                    val info = profile.activeSubdomainDetails.firstOrNull { it.subdomain.equals(sub, ignoreCase = true) }
                                    val dom = info?.domain?.ifBlank { "play.mineserve.app" } ?: "play.mineserve.app"
                                    val reg = info?.region?.let { " ($it)" }.orEmpty()
                                    MineServeTableRow(showDivider = index < profile.activeSubdomains.lastIndex) {
                                        MineServeTableMonoText(
                                            text = "$sub.$dom$reg",
                                            color = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            FilledTonalButton(
                                onClick = { showSignOutConfirm = true },
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                                ),
                                shape = ShapeDefaults.Small,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("登出", fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }

            val isPaidSubscriber = cloudState.isLinked && (profile?.tier == "PLUS" || profile?.tier == "PRO")

            if (isPaidSubscriber) {
                Text(
                    text = "如何使用雲端功能",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 4.dp)
                )

                CloudSetupGuideCard(
                    title = "自定義伺服器域名與遠程管理面板",
                    steps = listOf(
                        "1. Open any server and go to the Settings tab -> Public Multiplayer Tunneling.",
                        "2. Tap the MineServe Cloud provider chip.",
                        "3. Pick one of your claimed addresses (or enter a subdomain, choose your closest relay region, and tap Reserve Cloud Address).",
                        "4. Toggle the Public Tunnel switch ON in the server header to go live. If Web Remote Admin is enabled in App Settings, your panel is also live at https://<subdomain>.panel.mineserve.app."
                    )
                )

                CloudSetupGuideCard(
                    title = "加密雲端備份",
                    steps = listOf(
                        "1. Open any server and go to the Backups tab -> Cloud Backup Sync.",
                        "2. Turn on Enable Cloud Backup Sync (and optionally Auto-Sync on Backup Creation).",
                        "3. Tap the MineServe Cloud storage provider chip.",
                        "4. Tap Cloud on any local backup to upload, or manage and restore snapshots under MineServe Cloud Snapshots."
                    )
                )
            }
        }
    }

    if (showSignOutConfirm) {
        MineServeDialog(
            onDismissRequest = { showSignOutConfirm = false },
            title = "退出MineServe Cloud?",
            confirmLabel = "登出",
            onConfirm = {
                showSignOutConfirm = false
                onSignOutCloud()
            },
            icon = Icons.Rounded.Logout,
            isDestructive = true
        ) {
            Text(
                text = "此操作將斷開您的設備與MineServe Cloud的連接。本地伺服器和備份不受影響。",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CloudSetupGuideCard(
    title: String,
    steps: List<String>
) {
    MineServeCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            steps.forEach { step ->
                Text(
                    text = step,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@com.devwithzachary.mineserve.ui.preview.MineServeScreenPreviews
@Composable
private fun MineServeCloudLinkedPreview() {
    com.devwithzachary.mineserve.ui.preview.MineServePreviewContainer {
        MineServeCloudScreen(
            cloudState = com.devwithzachary.mineserve.ui.preview.MineServePreviewFixtures.sampleCloudLinkedState,
            onBack = {},
            onRefreshCloud = {},
            onSignOutCloud = {}
        )
    }
}

@com.devwithzachary.mineserve.ui.preview.MineServeScreenPreviews
@Composable
private fun MineServeCloudUnlinkedPreview() {
    com.devwithzachary.mineserve.ui.preview.MineServePreviewContainer {
        MineServeCloudScreen(
            cloudState = com.devwithzachary.mineserve.ui.preview.MineServePreviewFixtures.sampleCloudUnlinkedState,
            onBack = {},
            onRefreshCloud = {},
            onSignOutCloud = {}
        )
    }
}
