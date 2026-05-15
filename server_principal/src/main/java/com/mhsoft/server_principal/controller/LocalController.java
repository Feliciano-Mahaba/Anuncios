package com.mhsoft.server_principal.controller;

import com.mhsoft.server_principal.model.Local;
import com.mhsoft.server_principal.service.LocalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// =========================
// CONTROLADOR REST (API)
// =========================
@RestController

// URL base: /locais
@RequestMapping("/locais")

// Permite acesso do Android (CORS)
@CrossOrigin("*")
public class LocalController {

    // Service injetado
    private final LocalService service;

    public LocalController(LocalService service) {
        this.service = service;
    }

    // =========================
    // CRIAR LOCAL
    // =========================
    @PostMapping
    public Local criar(@RequestBody Local local) {

        return service.salvar(local);
    }

    // =========================
    // LISTAR TODOS OS LOCAIS
    // =========================
    @GetMapping
    public List<Local> listarTodos() {

        return service.listarTodos();
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    @GetMapping("/{id}")
    public Local buscar(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    // =========================
    // ATUALIZAR LOCAL
    // =========================
    @PutMapping("/{id}")
    public Local atualizar(
            @PathVariable Long id,
            @RequestBody Local local
    ) {

        return service.atualizar(id, local);
    }

    // =========================
    // APAGAR LOCAL
    // =========================
    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {

        service.apagar(id);
    }
}