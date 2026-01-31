package com.condominio.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "avisos")
public class Aviso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private LocalDate dataCriacao = LocalDate.now();
    @Column(nullable = false)
    private boolean lido = false;

    @ManyToOne
    @JoinColumn(name = "morador_id",nullable = false)
    private Morador morador;

    private boolean gerouMulta = false;


    public boolean isGerouMulta() {
        return gerouMulta;
    }

    public void setGerouMulta(boolean gerouMulta) {
        this.gerouMulta = gerouMulta;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }
    public Morador getMorador() { return morador; }
    public void setMorador(Morador morador) { this.morador = morador; }

    public boolean isLido() { return lido; }
    public void setLido(boolean lido) { this.lido = lido; }
}