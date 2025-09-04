package com.fiap.cp04.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Importacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String descricao; // Produto

    @Column(length = 50, nullable = false)
    private String origem; // País de origem

    @Column(length = 20, nullable = false)
    private String status; // Ex: "PENDENTE", "EM ANDAMENTO", "FINALIZADO"

    private LocalDateTime dataEntrada;

    public Importacao() {
        this.dataEntrada = LocalDateTime.now();
    }

    public Importacao(String descricao, String origem, String status) {
        this.descricao = descricao;
        this.origem = origem;
        this.status = status;
        this.dataEntrada = LocalDateTime.now();
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDateTime dataEntrada) {
        this.dataEntrada = dataEntrada;
    }
}
