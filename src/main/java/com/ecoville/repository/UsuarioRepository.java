// src/main/java/com/ecoville/repository/UsuarioRepository.java
package com.ecoville.repository;

import com.ecoville.model.Perfil;
import com.ecoville.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByNomeDeUsuario(String nomeDeUsuario);
    List<Usuario> findByPerfil(Perfil perfil);
}