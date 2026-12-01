package com.devwithzachary.mineserve.ui.screens.dashboard

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.net.ConnectivityManager
import android.net.LinkProperties
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.devwithzachary.mineserve.R
import com.devwithzachary.mineserve.designsystem.components.MineServeCard
import com.devwithzachary.mineserve.designsystem.theme.LocalMineServeMonoFontFamily
import com.devwithzachary.mineserve.net.portforward.PortForwardManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

@Composable
internal fun DashboardLanAddress(webAdminPort: Int?) {
    val ip = rememberLanIp()
    MineServeCard(modifier = Modifier.fillMaxWidth()) {
        Column {
            LanAddressRow(
                label = stringResource(R.string.lan_ip),
                address = ip,
                addressStyle = MaterialTheme.typography.titleLarge
            )
            if (webAdminPort != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                LanAddressRow(
                    stringResource(R.string.lan_panel_address),
                    ip?.let { "http://$it:$webAdminPort" }
                )
            }
        }
    }
}

@Composable
internal fun LanAddressRow(
    label: String,
    address: String?,
    modifier: Modifier = Modifier,
    addressStyle: TextStyle = MaterialTheme.typography.bodyMedium
) {
    val context = LocalContext.current
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(
            modifier = Modifier.weight(1f).padding(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(
                text = address ?: stringResource(R.string.lan_ip_unavailable),
                style = if (address == null) MaterialTheme.typography.bodySmall else addressStyle.copy(
                    fontFamily = LocalMineServeMonoFontFamily.current
                ),
                color = if (address == null) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary,
                maxLines = if (address == null) 2 else 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (address != null) {
            val copyLabel = stringResource(R.string.lan_copy_address, label)
            IconButton(onClick = {
                context.getSystemService(ClipboardManager::class.java)
                    ?.setPrimaryClip(ClipData.newPlainText(label, address))
            }) {
                Icon(Icons.Rounded.ContentCopy, contentDescription = copyLabel)
            }
        }
    }
}

@Composable
internal fun rememberLanIp(): String? {
    if (LocalInspectionMode.current) return "192.168.1.42"
    val context = LocalContext.current
    val addresses = remember(context) { observeLanAddress(context) }
    val ip by addresses.collectAsStateWithLifecycle(initialValue = null)
    return ip
}

private fun observeLanAddress(context: Context) = callbackFlow {
    val manager = context.getSystemService(ConnectivityManager::class.java)
    val request = NetworkRequest.Builder()
        .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
        .addTransportType(NetworkCapabilities.TRANSPORT_ETHERNET)
        .build()
    val callback = object : ConnectivityManager.NetworkCallback() {
        override fun onLinkPropertiesChanged(network: Network, linkProperties: LinkProperties) {
            trySend(Unit)
        }

        override fun onLost(network: Network) {
            trySend(Unit)
        }
    }
    manager?.registerNetworkCallback(request, callback)
    trySend(Unit)
    awaitClose { manager?.unregisterNetworkCallback(callback) }
}.map {
    PortForwardManager.getInstance(context).getLocalWifiIpAddress(allowNonLanFallback = false)
}.flowOn(Dispatchers.IO)
