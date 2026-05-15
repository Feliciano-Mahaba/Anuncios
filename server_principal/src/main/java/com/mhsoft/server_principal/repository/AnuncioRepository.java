// =========================
// REPOSITÓRIO (ACESSO AO BANCO)
// =========================

package com.mhsoft.server_principal.repository;

import com.mhsoft.server_principal.model.Anuncio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnuncioRepository extends JpaRepository<Anuncio, Long> {

    // buscar anúncios por local
    List<Anuncio> findByLocalId(Long localId);
}