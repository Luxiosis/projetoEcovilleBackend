// src/main/java/com/ecoville/service/SolicitacaoColetaService.java
package com.ecoville.service;

import com.ecoville.dto.FinalizarColetaDTO;
import com.ecoville.dto.FeedbackDTO;
import com.ecoville.dto.ItemColetaDTO;
import com.ecoville.dto.SolicitacaoColetaDTO;
import com.ecoville.model.*;
import com.ecoville.repository.SolicitacaoColetaRepository;
import com.ecoville.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SolicitacaoColetaService {

    @Autowired
    private SolicitacaoColetaRepository solicitacaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public SolicitacaoColeta createSolicitacao(SolicitacaoColetaDTO dto) {
        Usuario residencial = getCurrentUser();
        if (residencial.getPerfil() != Perfil.RESIDENCIAL) {
            throw new AccessDeniedException("Apenas residenciais podem criar solicitações");
        }
        SolicitacaoColeta solicitacao = new SolicitacaoColeta();
        solicitacao.setStatus(StatusSolicitacao.AGUARDANDO);
        solicitacao.setDataSolicitacao(LocalDateTime.now());
        solicitacao.setDataAgendada(dto.getDataAgendada());
        solicitacao.setObservacoes(dto.getObservacoes());
        solicitacao.setUsuarioResidencial(residencial);

        dto.getItens().forEach(itemDto -> {
            ItemColeta item = new ItemColeta();
            item.setTipo(itemDto.getTipo());
            item.setQuantidadeEstimadaKg(itemDto.getQuantidadeEstimadaKg());
            item.setSolicitacaoColeta(solicitacao);
            solicitacao.getItens().add(item);
        });

        return solicitacaoRepository.save(solicitacao);
    }

    public List<SolicitacaoColeta> getMinhasSolicitacoes() {
        Usuario user = getCurrentUser();
        if (user.getPerfil() != Perfil.RESIDENCIAL) {
            throw new AccessDeniedException("Apenas residenciais podem ver suas solicitações");
        }
        return solicitacaoRepository.findByUsuarioResidencial(user);
    }

    public SolicitacaoColeta updateSolicitacao(Long id, SolicitacaoColetaDTO dto) {
        Usuario user = getCurrentUser();
        if (user.getPerfil() != Perfil.RESIDENCIAL) {
            throw new AccessDeniedException("Apenas residenciais podem atualizar solicitações");
        }
        SolicitacaoColeta solicitacao = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        if (!solicitacao.getUsuarioResidencial().equals(user) || solicitacao.getStatus() != StatusSolicitacao.AGUARDANDO) {
            throw new AccessDeniedException("Não pode atualizar esta solicitação");
        }
        solicitacao.setDataAgendada(dto.getDataAgendada());
        solicitacao.setObservacoes(dto.getObservacoes());

        // Update items
        solicitacao.getItens().clear();
        dto.getItens().forEach(itemDto -> {
            ItemColeta item = new ItemColeta();
            item.setTipo(itemDto.getTipo());
            item.setQuantidadeEstimadaKg(itemDto.getQuantidadeEstimadaKg());
            item.setSolicitacaoColeta(solicitacao);
            solicitacao.getItens().add(item);
        });

        return solicitacaoRepository.save(solicitacao);
    }

    public List<SolicitacaoColeta> getDisponiveis() {
        Usuario user = getCurrentUser();
        if (user.getPerfil() != Perfil.COLETOR) {
            throw new AccessDeniedException("Apenas coletores podem ver solicitações disponíveis");
        }
        return solicitacaoRepository.findByStatus(StatusSolicitacao.AGUARDANDO);
    }

    public SolicitacaoColeta aceitarColeta(Long id) {
        Usuario coletor = getCurrentUser();
        if (coletor.getPerfil() != Perfil.COLETOR) {
            throw new AccessDeniedException("Apenas coletores podem aceitar coletas");
        }
        SolicitacaoColeta solicitacao = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        if (solicitacao.getStatus() != StatusSolicitacao.AGUARDANDO) {
            throw new RuntimeException("Solicitação não está aguardando");
        }
        solicitacao.setStatus(StatusSolicitacao.ACEITA);
        solicitacao.setColetor(coletor);
        return solicitacaoRepository.save(solicitacao);
    }

    public SolicitacaoColeta cancelarColeta(Long id) {
        Usuario user = getCurrentUser();
        if (user.getPerfil() != Perfil.RESIDENCIAL) {
            throw new AccessDeniedException("Apenas residenciais podem cancelar coletas");
        }
        SolicitacaoColeta solicitacao = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        if (!solicitacao.getUsuarioResidencial().equals(user) || solicitacao.getStatus() != StatusSolicitacao.AGUARDANDO) {
            throw new AccessDeniedException("Não pode cancelar esta solicitação");
        }
        solicitacao.setStatus(StatusSolicitacao.CANCELADA);
        return solicitacaoRepository.save(solicitacao);
    }

    public SolicitacaoColeta getByIdMinha(Long id) {
        Usuario user = getCurrentUser();
        if (user.getPerfil() != Perfil.RESIDENCIAL) {
            throw new AccessDeniedException("Apenas residenciais podem ver detalhes");
        }
        SolicitacaoColeta solicitacao = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        if (!solicitacao.getUsuarioResidencial().equals(user)) {
            throw new AccessDeniedException("Esta solicitação não é sua");
        }
        return solicitacao;
    }

    public SolicitacaoColeta finalizarColeta(Long id, FinalizarColetaDTO dto) {
        Usuario coletor = getCurrentUser();
        if (coletor.getPerfil() != Perfil.COLETOR) {
            throw new AccessDeniedException("Apenas coletores podem finalizar coletas");
        }
        SolicitacaoColeta solicitacao = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        if (!solicitacao.getColetor().equals(coletor) || solicitacao.getStatus() != StatusSolicitacao.ACEITA) {
            throw new AccessDeniedException("Não pode finalizar esta solicitação");
        }
        // Assume after accept, directly to finalizada, skipping COLETADA for simplicity
        solicitacao.setStatus(StatusSolicitacao.FINALIZADA);
        solicitacao.setFeedback(dto.getFeedback());

        List<ItemColeta> itens = solicitacao.getItens();
        for (int i = 0; i < itens.size(); i++) {
            ItemColeta item = itens.get(i);
            ItemColetaDTO itemDto = dto.getItens().get(i);
            item.setQuantidadeValidadaKg(itemDto.getQuantidadeValidadaKg());
            item.setEstado(itemDto.getEstado());
        }

        return solicitacaoRepository.save(solicitacao);
    }

    public SolicitacaoColeta adicionarFeedback(Long id, FeedbackDTO dto) {
        Usuario coletor = getCurrentUser();
        if (coletor.getPerfil() != Perfil.COLETOR) {
            throw new AccessDeniedException("Apenas coletores podem adicionar feedback");
        }
        SolicitacaoColeta solicitacao = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        if (!solicitacao.getColetor().equals(coletor)) {
            throw new AccessDeniedException("Não pode adicionar feedback nesta solicitação");
        }
        solicitacao.setFeedback(dto.getFeedback());
        return solicitacaoRepository.save(solicitacao);
    }

    private Usuario getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return usuarioRepository.findByNomeDeUsuario(username).orElseThrow();
    }

    public SolicitacaoColeta coletar(Long id) {
        Usuario coletor = getCurrentUser();
        if (coletor.getPerfil() != Perfil.COLETOR) throw new AccessDeniedException("Só coletor");
        SolicitacaoColeta s = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não encontrada"));
        if (s.getStatus() != StatusSolicitacao.AGUARDANDO) throw new RuntimeException("Já coletada");
        s.setStatus(StatusSolicitacao.COLETADA);
        s.setColetor(coletor);
        return solicitacaoRepository.save(s);
    }

    public SolicitacaoColeta validar(Long id, FinalizarColetaDTO dto) {
        Usuario coletor = getCurrentUser();
        SolicitacaoColeta s = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não encontrada"));
        if (!s.getColetor().equals(coletor) || s.getStatus() != StatusSolicitacao.COLETADA)
            throw new AccessDeniedException("Não pode validar");
        s.setStatus(StatusSolicitacao.FINALIZADA);
        s.setFeedback(dto.getFeedback());
        for (int i = 0; i < s.getItens().size(); i++) {
            ItemColeta item = s.getItens().get(i);
            ItemColetaDTO d = dto.getItens().get(i);
            item.setQuantidadeValidadaKg(d.getQuantidadeValidadaKg());
            item.setEstado(d.getEstado());
        }
        return solicitacaoRepository.save(s);
    }
}