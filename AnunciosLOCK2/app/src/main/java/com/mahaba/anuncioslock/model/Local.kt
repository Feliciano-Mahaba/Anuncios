package com.mahaba.anuncioslock.model

data class Local(
    val id: Long? = null,
    val nome: String,
    val latitude: Double,
    val longitude: Double,
    val raio: Double,
    val tipo: String
)