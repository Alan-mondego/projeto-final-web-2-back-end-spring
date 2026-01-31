package com.condominio.models;

import jakarta.persistence.*;

@Entity
@Table(name = "apartamentos")
public class Apartamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String numero;

    @Column(nullable = false)
    private Integer andar;

    @Column(nullable = false)
    private Boolean ocupado = false;

    @ManyToOne
    @JoinColumn(name = "bloco_id", nullable = false)
    private Bloco bloco;

    public Apartamento() {}


    public Apartamento(String numero, Integer andar, Bloco bloco) {
        this.numero = numero;
        this.andar = andar;
        this.bloco = bloco;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public Integer getAndar() { return andar; }
    public void setAndar(Integer andar) { this.andar = andar; }

    public Bloco getBloco() { return bloco; }
    public void setBloco(Bloco bloco) { this.bloco = bloco; }

    public Boolean getOcupado() {
        return ocupado;
    }

    public void setOcupado(Boolean ocupado) {
        this.ocupado = ocupado;
    }
}