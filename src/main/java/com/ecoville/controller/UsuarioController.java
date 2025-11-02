// src/main/java/com/ecoville/controller/UsuarioController.java
package com.ecoville.controller;

import com.ecoville.dto.UsuarioCreateDTO;
import com.ecoville.model.Perfil;
import com.ecoville.model.Usuario;
import com.ecoville.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/api/usuarios")
    public ResponseEntity<Usuario> createUsuario(@RequestBody UsuarioCreateDTO dto) {
        if (dto.getPerfil() != Perfil.RESIDENCIAL) {
            return ResponseEntity.badRequest().build(); // Apenas residenciais via endpoint
        }
        Usuario usuario = usuarioService.createUsuario(dto);
        return ResponseEntity.ok(usuario);
    }
}