package be.mygod.vpnhotspot

import android.content.Context
import android.content.Intent
import android.util.Log
import be.mygod.vpnhotspot.util.Services

/**
 * Integration facade for the host app (v2rayNG / VpnHotspotNG).
 */
object HotspotBridge {
    private const val TAG = "HotspotBridge"

    /** SharedPreferences key on the hotspot preference store. */
    const val PREF_AUTO_LOCAL_ONLY_HOTSPOT = "pref_auto_local_only_hotspot_after_vpn"

    fun onHostReady(context: Context) {
        Log.i(TAG, "Host ready: ${context.packageName}")
    }

    fun openHotspotUi(context: Context) {
        val intent = Intent(context, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    /**
     * After host VPN is up: optionally start LocalOnlyHotspot when the preference is enabled.
     * Full system Wi-Fi tethering still needs Root and is configured in the hotspot panel.
     */
    fun onVpnConnected(context: Context) {
        onHostReady(context)
        val app = runCatching { App.app }.getOrNull()
        val auto = app?.pref?.getBoolean(PREF_AUTO_LOCAL_ONLY_HOTSPOT, false) == true
        Log.i(TAG, "VPN connected; autoLocalOnlyHotspot=$auto")
        if (auto && app != null) {
            try {
                app.startServiceWithLocation<LocalOnlyHotspotService>(context)
            } catch (e: Exception) {
                Log.w(TAG, "Failed to auto-start LocalOnlyHotspotService", e)
            }
        }
    }

    fun onVpnDisconnected(context: Context) {
        Log.i(TAG, "VPN disconnected")
        try {
            context.stopService(Intent(context, LocalOnlyHotspotService::class.java))
        } catch (e: Exception) {
            Log.w(TAG, "stop LocalOnlyHotspotService: ${e.message}")
        }
        // Keep Services reference warm for subsequent starts.
        runCatching { Services.context }
    }
}
