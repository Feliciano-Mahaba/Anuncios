// =========================
// DETECÇÃO REAL DE LOCAL
// GPS + WiFi pronto para anúncios
// =========================

package com.mahaba.anuncioslock.location

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.*

object LocalDetector {

    private lateinit var fusedClient: FusedLocationProviderClient

    var localAtualId: Long? = null

    fun init(context: Context) {
        fusedClient = LocationServices.getFusedLocationProviderClient(context)
    }

    // pega localização atual do utilizador
    @SuppressLint("MissingPermission")
    fun getLocation(callback: (Location?) -> Unit) {

        fusedClient.lastLocation
            .addOnSuccessListener { location ->
                callback(location)
            }
            .addOnFailureListener {
                callback(null)
            }
    }

    // regra de entrada no local
    fun estaNoLocal(distancia: Float): Boolean {
        return distancia <= 100 // 100 metros
    }
}