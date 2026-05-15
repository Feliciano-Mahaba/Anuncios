// =========================
// SERVIÇO EM BACKGROUND
// Atualiza anúncios mesmo app fechado
// =========================

package com.mahaba.anuncioslock.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.mahaba.anuncioslock.location.LocalDetector
import com.mahaba.anuncioslock.network.RetrofitClient
import com.mahaba.anuncioslock.cache.AnuncioCache
import com.mahaba.anuncioslock.model.Anuncio
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class AnuncioService : Service() {

    private val timer = Timer()

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        LocalDetector.init(this)

        // atualiza a cada 10 segundos
        timer.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                atualizarAnuncios()
            }
        }, 0, 10000)

        return START_STICKY
    }

    private fun atualizarAnuncios() {

        val localId = LocalDetector.localAtualId ?: return

        RetrofitClient.api.getAnunciosPorLocal(localId)
            .enqueue(object : Callback<List<Anuncio>> {

                override fun onResponse(
                    call: Call<List<Anuncio>>,
                    response: Response<List<Anuncio>>
                ) {
                    if (response.isSuccessful) {

                        val lista = response.body() ?: emptyList()

                        // CACHE GLOBAL
                        AnuncioCache.salvar(lista)
                    }
                }

                override fun onFailure(call: Call<List<Anuncio>>, t: Throwable) {}
            })
    }

    override fun onBind(intent: Intent?): IBinder? = null
}