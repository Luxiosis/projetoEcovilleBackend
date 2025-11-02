// src/main/java/com/ecoville/model/SolicitacaoColeta.java
package com.ecoville.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "itens"}) // ← QUEBRA LOOP
public class SolicitacaoColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusSolicitacao status;

    @Column(nullable = false)
    private LocalDateTime dataSolicitacao;

    private LocalDate dataAgendada;

    @Column(length = 500)
    private String observacoes;

    @Column(length = 500)
    private String feedback;

    @ManyToOne
    @JoinColumn(name = "usuario_residencial_id", nullable = false)
    private Usuario usuarioResidencial;

    @ManyToOne
    @JoinColumn(name = "coletor_id")
    private Usuario coletor;

    @OneToMany(mappedBy = "solicitacaoColeta", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ItemColeta> itens = new ArrayList<>();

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

    public Usuario getUsuarioResidencial() {
        return usuarioResidencial;
    }

    public void setUsuarioResidencial(Usuario usuarioResidencial) {
        this.usuarioResidencial = usuarioResidencial;
    }

    public Usuario getColetor() {
        return coletor;
    }

    public void setColetor(Usuario coletor) {
        this.coletor = coletor;
    }

    public List<ItemColeta> getItens() {
        return itens;
    }

    public void setItens(List<ItemColeta> itens) {
        this.itens = itens;
    }
}