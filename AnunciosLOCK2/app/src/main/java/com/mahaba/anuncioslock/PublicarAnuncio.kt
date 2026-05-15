// =========================
// PUBLICAR ANÚNCIO (VERSÃO PROFISSIONAL)
// - Carrega locais do Spring
// - Seleciona imagem da galeria
// - Envia anúncio correto para backend
// =========================

package com.mahaba.anuncioslock

import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.mahaba.anuncioslock.model.Anuncio
import com.mahaba.anuncioslock.model.Local
import com.mahaba.anuncioslock.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PublicarAnuncio : AppCompatActivity() {

    // =========================
    // ESTADO GLOBAL
    // =========================
    private var imagemUri: Uri? = null
    private var listaLocais: List<Local> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_publicar_anuncio)

        // =========================
        // COMPONENTES UI
        // =========================
        val titulo = findViewById<EditText>(R.id.edtTitulo)
        val descricao = findViewById<EditText>(R.id.edtDescricao)
        val spinnerLocal = findViewById<Spinner>(R.id.spinnerLocal)
        val imgPreview = findViewById<ImageView>(R.id.imgPreview)
        val btnImagem = findViewById<Button>(R.id.btnImagem)
        val btnPublicar = findViewById<Button>(R.id.btnPublicar)

        // =========================
        // CARREGAR LOCAIS DO SPRING
        // =========================
        carregarLocais(spinnerLocal)

        // =========================
        // SELECIONAR IMAGEM
        // =========================
        val pickImage =
            registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->

                if (uri != null) {
                    imagemUri = uri
                    imgPreview.setImageURI(uri)
                }
            }

        btnImagem.setOnClickListener {
            pickImage.launch("image/*")
        }

        // =========================
        // PUBLICAR ANÚNCIO
        // =========================
        btnPublicar.setOnClickListener {

            val tituloTexto = titulo.text.toString().trim()
            val descricaoTexto = descricao.text.toString().trim()

            if (tituloTexto.isEmpty() || descricaoTexto.isEmpty()) {
                Toast.makeText(this, "Preencha título e descrição", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (listaLocais.isEmpty()) {
                Toast.makeText(this, "Nenhum local disponível", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // pega ID real do local
            val localId = listaLocais[spinnerLocal.selectedItemPosition].id

            val anuncio = Anuncio(
                id = 0,
                titulo = tituloTexto,
                descricao = descricaoTexto,
                imagem = null, // depois fazemos upload real
                dataCriacao = "",
                localId = localId
            )

            RetrofitClient.api.criarAnuncio(anuncio)
                .enqueue(object : Callback<Anuncio> {

                    override fun onResponse(
                        call: Call<Anuncio>,
                        response: Response<Anuncio>
                    ) {

                        if (response.isSuccessful) {

                            Toast.makeText(
                                this@PublicarAnuncio,
                                "Anúncio publicado com sucesso",
                                Toast.LENGTH_SHORT
                            ).show()

                            finish()

                        } else {

                            Toast.makeText(
                                this@PublicarAnuncio,
                                "Erro ao publicar anúncio",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(call: Call<Anuncio>, t: Throwable) {

                        Toast.makeText(
                            this@PublicarAnuncio,
                            "Erro: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }
    }

    // =========================
    // CARREGAR LOCAIS DO SPRING BOOT
    // =========================
    private fun carregarLocais(spinner: Spinner) {

        RetrofitClient.api.getLocais()
            .enqueue(object : Callback<List<Local>> {

                override fun onResponse(
                    call: Call<List<Local>>,
                    response: Response<List<Local>>
                ) {

                    if (response.isSuccessful) {

                        listaLocais = response.body() ?: emptyList()

                        val nomes = listaLocais.map { it.nome }

                        val adapter = ArrayAdapter(
                            this@PublicarAnuncio,
                            android.R.layout.simple_spinner_dropdown_item,
                            nomes
                        )

                        spinner.adapter = adapter
                    }
                }

                override fun onFailure(call: Call<List<Local>>, t: Throwable) {
                    Toast.makeText(
                        this@PublicarAnuncio,
                        "Erro ao carregar locais",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }
}