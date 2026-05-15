package com.mhsoft.server_principal.service;

import com.mhsoft.server_principal.model.Utilizador;
import com.mhsoft.server_principal.repository.UtilizadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilizadorService {

    private final UtilizadorRepository repository;

    public UtilizadorService(UtilizadorRepository repository) {
        this.repository = repository;
    }

    public Utilizador login(String email, String senha) {
    return repository.findByEmailAndSenha(email, senha);
}

    // CREATE (cadastro)
    public Utilizador salvar(Utilizador utilizador) {
        return repository.save(utilizador);
    }

    // READ (listar todos)
    public List<Utilizador> listarTodos() {
        return repository.findAll();
    }

    // READ (por id)
    public Utilizador buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilizador não encontrado"));
    }

    // DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // ADICIONAR SALDO
    public Utilizador adicionarSaldo(Long id, Double valor) {

        Utilizador user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilizador não encontrado"));

        user.setSaldo(user.getSaldo() + valor);

        return repository.save(user);
    }

    // VER SALDO
    public Utilizador ver(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilizador não encontrado"));
    }
}