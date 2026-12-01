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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.devwithzachary.mineserve.designsystem.components.MineServeCard
import com.devwithzachary.mineserve.designsystem.components.MineServeTableMonoText
import com.devwithzachary.mineserve.net.portforward.PortForwardManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

@Composable
internal fun DashboardLanAddress(webAdminPort: Int?) {
    val context = LocalContext.current
    val addresses = remember(context) { observeLanAddress(context) }
    val ip by addresses.collectAsStateWithLifecycle(initialValue = null)
    val webAddress = ip?.let { address -> webAdminPort?.let { "http://$address:$it" } }
    val copyAddress = webAddress ?: ip

    MineServeCard(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text("區域網路 IP", style = MaterialTheme.typography.titleSmall)
                if (ip == null) {
                    Text(
                        "連上 Wi-Fi 或乙太網路後，即可查看區域網路 IP。",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    MineServeTableMonoText(text = ip.orEmpty(), color = MaterialTheme.colorScheme.onSurface)
                    if (webAddress != null) {
                        Text(
                            "網頁管理",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        MineServeTableMonoText(text = webAddress, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            if (copyAddress != null) {
                val copyLabel = if (webAddress != null) "複製管理網址" else "複製區域網路 IP"
                IconButton(onClick = {
                    val clipboard = context.getSystemService(ClipboardManager::class.java)
                    clipboard?.setPrimaryClip(ClipData.newPlainText("MineServe address", copyAddress))
                }) {
                    Icon(Icons.Rounded.ContentCopy, contentDescription = copyLabel)
                }
            }
        }
    }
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
