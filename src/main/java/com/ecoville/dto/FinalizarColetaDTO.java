// src/main/java/com/ecoville/dto/FinalizarColetaDTO.java
package com.ecoville.dto;

import lombok.Data;

import java.util.List;

@Data
public class FinalizarColetaDTO {
    private List<ItemColetaDTO> itens;
    private String feedback;

    public List<ItemColetaDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemColetaDTO> itens) {
        this.itens = itens;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}