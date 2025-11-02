// src/main/java/com/ecoville/dto/ItemColetaDTO.java
package com.ecoville.dto;

import com.ecoville.model.EstadoMaterial;
import com.ecoville.model.TipoMaterial;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemColetaDTO {
    private Long id;
    private TipoMaterial tipo;
    private BigDecimal quantidadeEstimadaKg;
    private BigDecimal quantidadeValidadaKg;
    private EstadoMaterial estado;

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
}