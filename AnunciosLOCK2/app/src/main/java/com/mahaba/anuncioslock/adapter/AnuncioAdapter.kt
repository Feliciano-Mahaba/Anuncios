// =========================
// ADAPTER DO RECYCLERVIEW
// Mostra anúncios na lista
// =========================

package com.mahaba.anuncioslock.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mahaba.anuncioslock.R
import com.mahaba.anuncioslock.model.Anuncio

class AnuncioAdapter(
    private var lista: List<Anuncio>
) : RecyclerView.Adapter<AnuncioAdapter.ViewHolder>() {

    // referência dos elementos do item
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titulo: TextView = view.findViewById(R.id.txtTitulo)
        val descricao: TextView = view.findViewById(R.id.edtDescricao)
        val data: TextView = view.findViewById(R.id.txtDadosAtuais)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_ver_anuncios, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = lista[position]

        holder.titulo.text = item.titulo
        holder.descricao.text = item.descricao
        holder.data.text = item.dataCriacao
    }

    override fun getItemCount(): Int = lista.size

    // atualiza lista dinamicamente
    fun atualizar(novaLista: List<Anuncio>) {
        lista = novaLista
        notifyDataSetChanged()
    }
}