// src/main/java/com/ecoville/repository/SolicitacaoColetaRepository.java
package com.ecoville.repository;

import com.ecoville.model.SolicitacaoColeta;
import com.ecoville.model.StatusSolicitacao;
import com.ecoville.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitacaoColetaRepository extends JpaRepository<SolicitacaoColeta, Long> {
    List<SolicitacaoColeta> findByUsuarioResidencial(Usuario usuario);
    List<SolicitacaoColeta> findByStatus(StatusSolicitacao status);
}