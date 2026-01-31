package com.condominio.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "blocos")
public class Bloco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 2)
    private String letra;

    @Column(nullable = false)
    private String descricao;
    @JsonIgnore
    @OneToMany(mappedBy = "bloco", cascade = CascadeType.ALL)
    private Set<Apartamento> apartamentos = new HashSet<>();

    public Bloco() {}

    public Bloco(String letra, String descricao) {
        this.letra = letra;
        this.descricao = descricao;
    }



    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getLetra() {
        return letra;
    }
    public void setLetra(String letra) {
        this.letra = letra;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Set<Apartamento> getApartamentos() {
        return apartamentos;
    }
    public void setApartamentos(Set<Apartamento> apartamentos) {
        this.apartamentos = apartamentos;
    }
}