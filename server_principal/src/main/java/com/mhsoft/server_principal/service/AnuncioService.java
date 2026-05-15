// =========================
// SERVICE (REGRAS DE NEGÓCIO)
// =========================

package com.mhsoft.server_principal.service;

import com.mhsoft.server_principal.model.Anuncio;
import com.mhsoft.server_principal.repository.AnuncioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnuncioService {

    private final AnuncioRepository repository;

    public AnuncioService(AnuncioRepository repository) {
        this.repository = repository;
    }

    // =========================
    // CRIAR ANÚNCIO
    // =========================
    public Anuncio criar(Anuncio anuncio) {

        // define data automaticamente
        anuncio.setDataCriacao(LocalDateTime.now());

        return repository.save(anuncio);
    }

    // =========================
    // LISTAR TODOS
    // =========================
    public List<Anuncio> listarTodos() {
        return repository.findAll();
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    public Anuncio buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Anúncio não encontrado"));
    }

    // =========================
    // ATUALIZAR
    // =========================
    public Anuncio atualizar(Long id, Anuncio novo) {

        Anuncio antigo = buscarPorId(id);

        antigo.setTitulo(novo.getTitulo());
        antigo.setDescricao(novo.getDescricao());
        antigo.setImagem(novo.getImagem());
        antigo.setLocal(novo.getLocal());

        return repository.save(antigo);
    }

    // =========================
    // DELETE
    // =========================
    public void deletar(Long id) {
        repository.deleteById(id);
    }

    // =========================
    // LISTAR POR LOCAL
    // =========================
    public List<Anuncio> porLocal(Long localId) {
        return repository.findByLocalId(localId);
    }
}