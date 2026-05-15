package com.mahaba.anuncioslock

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RelativeLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PaginaPrincipal : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pagina_principal)

        //publicar anuncio
        val btPublicar = findViewById<RelativeLayout>(R.id.cardPublicar)
        btPublicar.setOnClickListener {
            val intent = Intent(this, PublicarAnuncio::class.java)
            startActivity(intent)
        }


        //ver anuncio
        val btVerAnuncio = findViewById<RelativeLayout>(R.id.cardVerAnuncios)
        btVerAnuncio.setOnClickListener {
            val intent = Intent(this, VerAnuncios::class.java)
            startActivity(intent)
        }


        //adicionar Locais
        val btAdicionarLocais = findViewById<RelativeLayout>(R.id.cardAdicionarLocal)
        btAdicionarLocais.setOnClickListener {
            val intent = Intent(this, AdicionarLocais::class.java)
            startActivity(intent)
        }


        //ver Saldo
        val btSaldo = findViewById<RelativeLayout>(R.id.cardSaldo)
        btSaldo.setOnClickListener {
            val intent = Intent(this, VerSaldo::class.java)
            startActivity(intent)
        }




        //Definicao
        val btDefinicoes = findViewById<RelativeLayout>(R.id.cardDefinicoes)
        btDefinicoes.setOnClickListener {
            val intent = Intent(this, Definicoes::class.java)
            startActivity(intent)
        }


        //ver Saldo
        val btSair = findViewById<RelativeLayout>(R.id.cardSair)
        btSair.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }