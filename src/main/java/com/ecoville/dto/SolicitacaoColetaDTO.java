// src/main/java/com/ecoville/dto/SolicitacaoColetaDTO.java
package com.ecoville.dto;

import com.ecoville.model.StatusSolicitacao;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;  // ← ADICIONA ISSO

@Data
public class SolicitacaoColetaDTO {
    private Long id;
    private StatusSolicitacao status;
    private LocalDateTime dataSolicitacao;
    private LocalDate dataAgendada;
    private String observacoes;
    private String feedback;
    private Long usuarioResidencialId;
    private Long coletorId;
    private List<ItemColetaDTO> itens = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public void setStatus(StatusSolicitacao status) {
        this.status = status;
    }

    public LocalDateTime getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDateTime dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public LocalDate getDataAgendada() {
        return dataAgendada;
    }

    public void setDataAgendada(LocalDate dataAgendada) {
        this.dataAgendada = dataAgendada;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Long getUsuarioResidencialId() {
        return usuarioResidencialId;
    }

    public void setUsuarioResidencialId(Long usuarioResidencialId) {
        this.usuarioResidencialId = usuarioResidencialId;
    }

    public Long getColetorId() {
        return coletorId;
    }

    public void setColetorId(Long coletorId) {
        this.coletorId = coletorId;
    }

    public List<ItemColetaDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemColetaDTO> itens) {
        this.itens = itens;
    }
}