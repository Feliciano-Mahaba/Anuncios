// =========================
// FEED REAL-TIME
// =========================

package com.mahaba.anuncioslock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.mahaba.anuncioslock.adapter.AnuncioAdapter
import com.mahaba.anuncioslock.cache.AnuncioCache
import com.mahaba.anuncioslock.service.AnuncioService
import android.content.Intent
import androidx.recyclerview.widget.RecyclerView

class VerAnuncios : AppCompatActivity() {

    private lateinit var adapter: AnuncioAdapter
    private lateinit var recycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_ver_anuncios)

        recycler = findViewById(R.id.recyclerAnuncios)

        adapter = AnuncioAdapter(emptyList())

        recycler.layoutManager = LinearLayoutManager(this)

        recycler.adapter = adapter

        // inicia service (REAL TIME)
        startService(Intent(this, AnuncioService::class.java))

        // atualiza UI automaticamente
        atualizarUI()
    }

    override fun onResume() {
        super.onResume()
        atualizarUI()
    }

    private fun atualizarUI() {
        adapter.atualizar(AnuncioCache.obter())
    }
}