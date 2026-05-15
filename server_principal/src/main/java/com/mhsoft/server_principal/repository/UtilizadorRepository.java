package com.mhsoft.server_principal.repository;


import com.mhsoft.server_principal.model.Utilizador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilizadorRepository extends JpaRepository<Utilizador, Long> {
     Utilizador findByEmailAndSenha(String email, String senha);
}