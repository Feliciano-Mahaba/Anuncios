package com.mahaba.anuncioslock.network

import com.mahaba.anuncioslock.model.*
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @POST("utilizadores")
    fun criarUtilizador(@Body utilizador: Utilizador): Call<Utilizador>

    @POST("utilizadores/login")
    fun login(@Body request: LoginRequest): Call<Utilizador>

    @POST("locais")
    fun criarLocal(@Body local: Local): Call<Local>

    @POST("anuncios")
    fun criarAnuncio(@Body anuncio: Anuncio): Call<Anuncio>

    @GET("anuncios")
    fun listarAnuncios(): Call<List<Anuncio>>

    @GET("anuncios/local/{id}")
    fun getAnunciosPorLocal(@Path("id") id: Long): Call<List<Anuncio>>

    @GET("locais")
    fun getLocais(): Call<List<Local>>

    @GET("utilizadores/{id}")
    fun getUtilizador(@Path("id") id: Long): Call<Utilizador>

    @POST("utilizadores/{id}/saldo")
    fun adicionarSaldo(
        @Path("id") id: Long,
        @Query("valor") valor: Double
    ): Call<Utilizador>
}