// src/main/java/com/ecoville/service/UsuarioService.java
package com.ecoville.service;

import com.ecoville.dto.UsuarioCreateDTO;
import com.ecoville.model.Endereco;
import com.ecoville.model.Usuario;
import com.ecoville.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario createUsuario(UsuarioCreateDTO dto) {
        if (usuarioRepository.findByNomeDeUsuario(dto.getNomeDeUsuario()).isPresent()) {
            throw new RuntimeException("Nome de usuário já existe");
        }
        Usuario usuario = new Usuario();
        usuario.setNomeDeUsuario(dto.getNomeDeUsuario());
        usuario.setSenha(dto.getSenha()); // Plain text
        usuario.setPerfil(dto.getPerfil());

        Endereco endereco = new Endereco();
        endereco.setCep(dto.getCep());
        endereco.setLogradouro(dto.getLogradouro());
        endereco.setEstado(dto.getEstado());
        endereco.setCidade(dto.getCidade());
        endereco.setBairro(dto.getBairro());
        endereco.setNumero(dto.getNumero());
        endereco.setComplemento(dto.getComplemento());
        endereco.setLatitude(dto.getLatitude());
        endereco.setLongitude(dto.getLongitude());

        usuario.setEndereco(endereco);
        return usuarioRepository.save(usuario);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByNomeDeUsuario(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getNomeDeUsuario())
                .password(usuario.getSenha())
                .roles(usuario.getPerfil().name())
                .build();
    }
}