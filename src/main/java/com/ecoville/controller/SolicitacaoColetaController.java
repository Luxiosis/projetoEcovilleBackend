// src/main/java/com/ecoville/controller/SolicitacaoColetaController.java
package com.ecoville.controller;

import com.ecoville.dto.FinalizarColetaDTO;
import com.ecoville.dto.FeedbackDTO;
import com.ecoville.dto.SolicitacaoColetaDTO;
import com.ecoville.model.SolicitacaoColeta;
import com.ecoville.service.SolicitacaoColetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RequestMapping("/api/coletas")
public class SolicitacaoColetaController {

    @Autowired
    private SolicitacaoColetaService service;

    @PostMapping
    public ResponseEntity<SolicitacaoColeta> create(@RequestBody SolicitacaoColetaDTO dto) {
        return ResponseEntity.ok(service.createSolicitacao(dto));
    }

    @GetMapping("/minhas")
    public ResponseEntity<List<SolicitacaoColeta>> getMinhas() {
        return ResponseEntity.ok(service.getMinhasSolicitacoes());
    }

    @GetMapping("/minhas/{id}")
    public ResponseEntity<SolicitacaoColeta> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getByIdMinha(id));
    }

    @PutMapping("/minhas/{id}")
    public ResponseEntity<SolicitacaoColeta> update(@PathVariable Long id, @RequestBody SolicitacaoColetaDTO dto) {
        return ResponseEntity.ok(service.updateSolicitacao(id, dto));
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<List<SolicitacaoColeta>> getDisponiveis() {
        return ResponseEntity.ok(service.getDisponiveis());
    }

    @PatchMapping("/{id}/aceitar")
    public ResponseEntity<SolicitacaoColeta> aceitar(@PathVariable Long id) {
        return ResponseEntity.ok(service.aceitarColeta(id));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<SolicitacaoColeta> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelarColeta(id));
    }

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<SolicitacaoColeta> finalizar(@PathVariable Long id, @RequestBody FinalizarColetaDTO dto) {
        return ResponseEntity.ok(service.finalizarColeta(id, dto));
    }

    @PatchMapping("/{id}/feedback")
    public ResponseEntity<SolicitacaoColeta> adicionarFeedback(@PathVariable Long id, @RequestBody FeedbackDTO dto) {
        return ResponseEntity.ok(service.adicionarFeedback(id, dto));
    }

    @PatchMapping("/{id}/coletar")
    public ResponseEntity<SolicitacaoColeta> coletar(@PathVariable Long id) {
        return ResponseEntity.ok(service.coletar(id));
    }

    @PatchMapping("/{id}/validar")
    public ResponseEntity<SolicitacaoColeta> validar(@PathVariable Long id, @RequestBody FinalizarColetaDTO dto) {
        return ResponseEntity.ok(service.validar(id, dto));
    }
}