// =========================
// DETEÇÃO WIFI (SSID)
// =========================

package com.mahaba.anuncioslock.location

import android.content.Context
import android.net.wifi.WifiManager

object WifiDetector {

    fun getSSID(context: Context): String {

        val wifi = context.applicationContext
            .getSystemService(Context.WIFI_SERVICE) as WifiManager

        val info = wifi.connectionInfo

        return info.ssid?.replace("\"", "") ?: "UNKNOWN"
    }
}