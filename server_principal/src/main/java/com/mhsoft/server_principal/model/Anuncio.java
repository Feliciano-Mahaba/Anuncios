// =========================
// ENTIDADE ANÚNCIO
// =========================

package com.mhsoft.server_principal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity // indica que esta classe vira tabela no banco
@Table(name = "anuncios") // nome da tabela
public class Anuncio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // chave primária

    private String titulo; // título do anúncio

    @Column(length = 2000)
    private String descricao; // descrição longa

    private String imagem; // URL ou base64 da imagem

    private LocalDateTime dataCriacao; // data automática

    private String utilizadorDono; // dono do anúncio

    @ManyToOne
    private Local local; // relacionamento com Local

    // =========================
    // CONSTRUTORES
    // =========================

    public Anuncio() {}

    public Anuncio(Long id, String titulo, String descricao, String imagem,
                   LocalDateTime dataCriacao, String utilizadorDono, Local local) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.imagem = imagem;
        this.dataCriacao = dataCriacao;
        this.utilizadorDono = utilizadorDono;
        this.local = local;
    }

    // =========================
    // GETTERS E SETTERS
    // =========================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }

    public String getUtilizadorDono() { return utilizadorDono; }
    public void setUtilizadorDono(String utilizadorDono) { this.utilizadorDono = utilizadorDono; }

    public Local getLocal() { return local; }
    public void setLocal(Local local) { this.local = local; }
}