package com.mahaba.anuncioslock

// IMPORTS

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// MODELOS
import com.mahaba.anuncioslock.model.LoginRequest
import com.mahaba.anuncioslock.model.Utilizador

// RETROFIT
import com.mahaba.anuncioslock.network.RetrofitClient

// CALLBACKS RETROFIT
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // DEFINE O LAYOUT
        setContentView(R.layout.activity_login)

        // AJUSTE DOS INSETS DA TELA
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLogin)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }


        // CAMPOS DO FORMULÁRIO

        // campo email
        val edtEmail = findViewById<EditText>(R.id.edtEmail)

        // campo senha
        val edtSenha = findViewById<EditText>(R.id.edtSenha)

        // botão login
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // texto ir cadastro
        val logar = findViewById<TextView>(R.id.txtIrCadastro)


        // EVENTO LOGIN
        btnLogin.setOnClickListener {

            // PEGA EMAIL DIGITADO
            val email = edtEmail.text.toString()

            // PEGA SENHA DIGITADA
            val senha = edtSenha.text.toString()


            // CRIA OBJETO PARA ENVIAR AO SPRING
            val request = LoginRequest(email, senha)


            // ENVIA REQUISIÇÃO
            RetrofitClient.api.login(request)

                .enqueue(object : Callback<Utilizador> {

                    // RESPOSTA DO SERVIDOR
                    override fun onResponse(
                        call: Call<Utilizador>,
                        response: Response<Utilizador>
                    ) {

                        // LOGIN CORRETO
                        if (response.isSuccessful) {

                            Toast.makeText(
                                this@Login,
                                "Login realizado com sucesso",
                                Toast.LENGTH_SHORT
                            ).show()

                            // ABRIR PAGINA PRINCIPAL
                            val intent = Intent(
                                this@Login,
                                PaginaPrincipal::class.java
                            )

                            startActivity(intent)

                        } else {

                            // LOGIN INVÁLIDO
                            Toast.makeText(
                                this@Login,
                                "Email ou senha inválidos",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }


                    // ERRO DE CONEXÃO
                    override fun onFailure(
                        call: Call<Utilizador>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@Login,
                            "Erro: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }


        // IR PARA CADASTRO
        logar.setOnClickListener {

            val intent = Intent(this, Cadastro::class.java)

            startActivity(intent)
        }
    }
}