// src/main/java/com/ecoville/model/ItemColeta.java
package com.ecoville.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // ← ADICIONA

import java.math.BigDecimal;

@Entity
@Data
@JsonIgnoreProperties({"solicitacaoColeta"}) // ← NÃO DEVOLVE A SOLICITAÇÃO INTEIRA
public class ItemColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoMaterial tipo;

    @Column(precision = 5, scale = 2, nullable = false)
    private BigDecimal quantidadeEstimadaKg;

    @Column(precision = 5, scale = 2)
    private BigDecimal quantidadeValidadaKg;

    @Enumerated(EnumType.STRING)
    private EstadoMaterial estado;

    @ManyToOne
    @JoinColumn(name = "solicitacao_id", nullable = false)
    private SolicitacaoColeta solicitacaoColeta;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoMaterial getTipo() {
        return tipo;
    }

    public void setTipo(TipoMaterial tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getQuantidadeEstimadaKg() {
        return quantidadeEstimadaKg;
    }

    public void setQuantidadeEstimadaKg(BigDecimal quantidadeEstimadaKg) {
        this.quantidadeEstimadaKg = quantidadeEstimadaKg;
    }

    public BigDecimal getQuantidadeValidadaKg() {
        return quantidadeValidadaKg;
    }

    public void setQuantidadeValidadaKg(BigDecimal quantidadeValidadaKg) {
        this.quantidadeValidadaKg = quantidadeValidadaKg;
    }

    public EstadoMaterial getEstado() {
        return estado;
    }

    public void setEstado(EstadoMaterial estado) {
        this.estado = estado;
    }

    public SolicitacaoColeta getSolicitacaoColeta() {
        return solicitacaoColeta;
    }

    public void setSolicitacaoColeta(SolicitacaoColeta solicitacaoColeta) {
        this.solicitacaoColeta = solicitacaoColeta;
    }
}