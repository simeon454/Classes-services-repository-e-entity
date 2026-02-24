package com.projetojpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Vacinacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private String validade;
    private int periodo;

    public Vacinacao() {
    }

    public Vacinacao(String codigo, String validade, int periodo) {
        this.codigo = codigo;
        this.validade = validade;
        this.periodo = periodo;
    }

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getValidade() {
        return validade;
    }

    public int getPeriodo() {
        return periodo;
    }
}
