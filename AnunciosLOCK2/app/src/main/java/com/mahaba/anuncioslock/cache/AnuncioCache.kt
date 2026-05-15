// =========================
// CACHE EM MEMÓRIA (rápido)
// depois pode evoluir para ROOM
// =========================

package com.mahaba.anuncioslock.cache

import com.mahaba.anuncioslock.model.Anuncio

object AnuncioCache {

    private var lista: List<Anuncio> = emptyList()

    fun salvar(data: List<Anuncio>) {
        lista = data
    }

    fun obter(): List<Anuncio> {
        return lista
    }

    fun limpar() {
        lista = emptyList()
    }
}