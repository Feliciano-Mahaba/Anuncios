// =========================
// CONTROLLER (ROTAS REST)
// =========================

package com.mhsoft.server_principal.controller;

import com.mhsoft.server_principal.model.Anuncio;
import com.mhsoft.server_principal.service.AnuncioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/anuncios")
public class AnuncioController {

    private final AnuncioService service;

    public AnuncioController(AnuncioService service) {
        this.service = service;
    }

    // =========================
    // CRIAR
    // =========================
    @PostMapping
    public Anuncio criar(@RequestBody Anuncio anuncio) {
        return service.criar(anuncio);
    }

    // =========================
    // LISTAR TODOS
    // =========================
    @GetMapping
    public List<Anuncio> listar() {
        return service.listarTodos();
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    @GetMapping("/{id}")
    public Anuncio buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // =========================
    // ATUALIZAR
    // =========================
    @PutMapping("/{id}")
    public Anuncio atualizar(
            @PathVariable Long id,
            @RequestBody Anuncio anuncio
    ) {
        return service.atualizar(id, anuncio);
    }

    // =========================
    // DELETE
    // =========================
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    // =========================
    // LISTAR POR LOCAL
    // =========================
    @GetMapping("/local/{id}")
    public List<Anuncio> porLocal(@PathVariable Long id) {
        return service.porLocal(id);
    }
}