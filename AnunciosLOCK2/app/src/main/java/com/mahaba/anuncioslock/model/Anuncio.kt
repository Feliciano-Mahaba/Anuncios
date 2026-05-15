package com.mahaba.anuncioslock.model

// =========================
// MODELO ANÚNCIO
// =========================
data class Anuncio(

    val id: Long,

    val titulo: String,

    val descricao: String,

    val imagem: String?,

    val dataCriacao: String,

    val localId: Long?
)