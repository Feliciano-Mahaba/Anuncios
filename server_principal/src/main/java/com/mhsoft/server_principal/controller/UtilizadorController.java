package com.mhsoft.server_principal.controller;

import com.mhsoft.server_principal.model.LoginRequest;
import com.mhsoft.server_principal.model.Utilizador;
import com.mhsoft.server_principal.service.UtilizadorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/utilizadores")
public class UtilizadorController {

    private final UtilizadorService service;

    public UtilizadorController(UtilizadorService service) {
        this.service = service;
    }

    //CADASTRO (CREATE)
    @PostMapping
    public Utilizador criarUtilizador(@RequestBody Utilizador utilizador) {
        return service.salvar(utilizador);
    }

    // LOGIN
    @PostMapping("/login")
    public Utilizador login(@RequestBody LoginRequest request) {

        Utilizador utilizador = service.login(
                request.getEmail(),
                request.getSenha()
        );

        if (utilizador == null) {
            throw new RuntimeException("Email ou senha inválidos");
        }

        return utilizador;
    }


    //ADICIONAR SALDO
    @PostMapping("/{id}/saldo")
    public Utilizador adicionarSaldo(
            @PathVariable Long id,
            @RequestParam Double valor
    ) {
        return service.adicionarSaldo(id, valor);
    }

    //VER UTILIZADOR
    @GetMapping("/{id}")
    public Utilizador ver(@PathVariable Long id) {
        return service.ver(id);
    }
}