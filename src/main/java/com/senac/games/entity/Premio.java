package com.senac.games.entity;

import jakarta.persistence.*;

@Entity
@Table(name="premio")
public class Premio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="premio_id")
    private Integer id;
    @Column(name="premio_descricao")
    private String descricao;
    @Column(name="premio_ordem_premiacao")
    private int ordemPremiacao;
    @Column(name="premio_categoria")
    private int categoria;
    @Column(name="premio_status")
    private int status;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        descricao = descricao;
    }



    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        categoria = categoria;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        status = status;
    }

    public int getOrdemPremiacao() {
        return ordemPremiacao;
    }

    public void setOrdemPremiacao(int ordemPremiacao) {
        this.ordemPremiacao = ordemPremiacao;
    }
}
