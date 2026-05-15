package com.mahaba.anuncioslock

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RelativeLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Definicoes : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_definicoes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainDefinicoes)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        //Perfil
        val btPerfildef = findViewById<Button>(R.id.btnAlterarPerfil)
        btPerfildef.setOnClickListener {
            val intent = Intent(this, AlterarPerfil::class.java)
            startActivity(intent)
        }






    }
}