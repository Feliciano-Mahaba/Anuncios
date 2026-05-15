package com.mahaba.anuncioslock

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mahaba.anuncioslock.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.mahaba.anuncioslock.model.Utilizador

class VerSaldo : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_ver_saldo)

        val root = findViewById<android.view.View>(R.id.mainSaldo)

        val txtSaldo = findViewById<TextView>(R.id.txtSaldo)
        val btnAtualizar = findViewById<Button>(R.id.btnAtualizarSaldo)

        // =========================
        // EDGE TO EDGE
        // =========================
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // =========================
        // CARREGAR SALDO AO ABRIR
        // =========================
        carregarSaldo(txtSaldo)

        // =========================
        // BOTÃO ATUALIZAR
        // =========================
        btnAtualizar.setOnClickListener {
            carregarSaldo(txtSaldo)
        }
    }

    // =========================
    // FUNÇÃO PARA BUSCAR SALDO NO SPRING
    // =========================
    private fun carregarSaldo(txtSaldo: TextView) {

        val userId = 1L // depois substitui pelo login real

        RetrofitClient.RetrofitClient.api.getUtilizador(userId)
            .enqueue(object : Callback<Utilizador> {

                override fun onResponse(
                    call: Call<Utilizador>,
                    response: Response<Utilizador>
                ) {
                    if (response.isSuccessful) {

                        val user = response.body()

                        txtSaldo.text = "${user?.saldo ?: 0.0} Kz"

                    } else {
                        Toast.makeText(
                            this@VerSaldo,
                            "Erro ao carregar saldo",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<Utilizador>, t: Throwable) {
                    Toast.makeText(
                        this@VerSaldo,
                        t.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
}