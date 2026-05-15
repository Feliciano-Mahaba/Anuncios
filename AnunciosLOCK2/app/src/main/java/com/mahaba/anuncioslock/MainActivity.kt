package com.mahaba.anuncioslock

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent // 👉 Necessário para usar Intent

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge() //Ativa layout em tela cheia
        setContentView(R.layout.activity_main) //Liga o XML à Activity

        //Pega o botão CADASTRAR do XML
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        //Define o que acontece quando clicar
        btnCadastrar.setOnClickListener {
            val intent = Intent(this, Cadastro::class.java) // Cria a Intent
            startActivity(intent) //Abre a tela Cadastro
        }

        //Pega a view principal
        val mainView = findViewById<android.view.View>(R.id.main)

        //Ajusta a interface para não ficar escondida nas barras
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())



            // pra o botao de Login
            val btnLogin = findViewById<Button>(R.id.btnLogin)
            btnLogin.setOnClickListener {
                val intent = Intent(this, Login::class.java) // Cria a Intent
                startActivity(intent) //Abre a tela Cadastro
            }


            // Aplica espaçamento automático
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets // Retorna os dados
        }
    }
}