package com.mahaba.anuncioslock
import com.mahaba.anuncioslock.network.RetrofitClient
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
import com.mahaba.anuncioslock.model.Utilizador
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Cadastro : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)

        // LIGAÇÃO DOS CAMPOS DO XML COM O KOTLIN
        // Aqui estás a capturar os inputs do utilizador
        val etNome = findViewById<EditText>(R.id.etNome)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etSenha = findViewById<EditText>(R.id.etSenha)
        val btnCadastro = findViewById<Button>(R.id.btnCadastro)

        // BOTÃO PRINCIPAL DE CADASTRO
        // Aqui acontece todo o envio de dados para a API
        btnCadastro.setOnClickListener {

            // PEGA OS DADOS ESCRITOS PELO UTILIZADOR
            val nome = etNome.text.toString()
            val email = etEmail.text.toString()
            val saldo = etEmail.text.toString()
            val senha = etSenha.text.toString()

            // CRIA O OBJETO QUE SERÁ ENVIADO PARA O BACKEND (Spring Boot)
            Utilizador(nome,email,10.0,senha)
            // CHAMADA PARA A API (POST /utilizadores)
            RetrofitClient.api.criarUtilizador(utilizador)
                .enqueue(object : Callback<Utilizador> {

                    // RESPOSTA DO SERVIDOR (SUCESSO)
                    override fun onResponse(
                        call: Call<Utilizador>,
                        response: Response<Utilizador>
                    ) {
                        if (response.isSuccessful) {

                            // MOSTRA MENSAGEM DE SUCESSO
                            Toast.makeText(
                                this@Cadastro,
                                "Cadastro feito com sucesso",
                                Toast.LENGTH_LONG
                            ).show()

                            // LIMPA OS CAMPOS APÓS O ENVIO
                            etNome.text.clear()
                            etEmail.text.clear()
                            etSenha.text.clear()

                            // OPÇÃO: IR PARA OUTRA TELA
                            startActivity(
                                Intent(this@Cadastro, Login::class.java)
                            )
                        } else {
                            // ERRO VINDO DO SERVIDOR (ex: 400, 500)
                            Toast.makeText(
                                this@Cadastro,
                                "Erro no servidor",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }

                    // ERRO DE REDE (sem internet, API desligada, IP errado)
                    override fun onFailure(call: Call<Utilizador>, t: Throwable) {
                        Toast.makeText(
                            this@Cadastro,
                            "Erro de conexão: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }

        // LINK PARA ECRÃ DE LOGIN
        val logar = findViewById<TextView>(R.id.txtIrLogin)
        logar.setOnClickListener {
            startActivity(Intent(this, Login::class.java))
        }

        // AJUSTE DE LAYOUT PARA NÃO FICAR POR BAIXO DAS BARRAS DO SISTEMA
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}