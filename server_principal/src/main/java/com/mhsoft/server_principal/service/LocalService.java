package com.mhsoft.server_principal.service;

import com.mhsoft.server_principal.model.Local;
import com.mhsoft.server_principal.repository.LocalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// =========================
// LÓGICA DE NEGÓCIO
// =========================
@Service
public class LocalService {

    // Injeção do repository
    private final LocalRepository repository;

    public LocalService(LocalRepository repository) {
        this.repository = repository;
    }

    // =========================
    // CRIAR / SALVAR LOCAL
    // =========================
    public Local salvar(Local local) {

        validar(local); // valida antes de salvar

        return repository.save(local);
    }

    // =========================
    // LISTAR TODOS OS LOCAIS
    // =========================
    public List<Local> listarTodos() {

        return repository.findAll();
    }

    // =========================
    // BUSCAR LOCAL POR ID
    // =========================
    public Local buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Local não encontrado"));
    }

    // =========================
    // ATUALIZAR LOCAL
    // =========================
    public Local atualizar(Long id, Local novoLocal) {

        Local local = buscarPorId(id);

        local.setNome(novoLocal.getNome());
        local.setLatitude(novoLocal.getLatitude());
        local.setLongitude(novoLocal.getLongitude());
        local.setRaio(novoLocal.getRaio());
        local.setTipo(novoLocal.getTipo());

        validar(local);

        return repository.save(local);
    }

    // =========================
    // APAGAR LOCAL
    // =========================
    public void apagar(Long id) {

        repository.deleteById(id);
    }

    // =========================
    // VALIDAÇÕES DO SISTEMA
    // =========================
    private void validar(Local local) {

        // Nome obrigatório
        if (local.getNome() == null || local.getNome().isEmpty()) {
            throw new RuntimeException("Nome obrigatório");
        }

        // Raio obrigatório e positivo
        if (local.getRaio() == null || local.getRaio() <= 0) {
            throw new RuntimeException("Raio inválido");
        }

        // Tipo obrigatório
        if (local.getTipo() == null || local.getTipo().isEmpty()) {
            throw new RuntimeException("Tipo obrigatório");
        }

        // Se for GPS, exige coordenadas
        if ("GPS".equals(local.getTipo())) {

            if (local.getLatitude() == null || local.getLongitude() == null) {
                throw new RuntimeException("Latitude e longitude obrigatórias");
            }
        }
    }
}