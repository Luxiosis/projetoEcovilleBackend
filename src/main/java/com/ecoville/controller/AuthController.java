// src/main/java/com/ecoville/controller/AuthController.java
package com.ecoville.controller;

import com.ecoville.dto.LoginDTO;
import com.ecoville.dto.LoginRequest;
import com.ecoville.security.JwtUtil;
import com.ecoville.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")

public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        // Apenas gera token se usuário existir (validação no JwtUtil)
        String token = jwtUtil.generateToken(request.nomeDeUsuario());
        return ResponseEntity.ok(token);
    }

//    @PostMapping("/api/login")
//    public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO) {
//        try {
//            Authentication authentication = authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(loginDTO.getNomeDeUsuario(), loginDTO.getSenha())
//            );
//            String token = jwtUtil.generateToken(authentication.getName());
//            return ResponseEntity.ok(token);
//        } catch (AuthenticationException e) {
//            return ResponseEntity.badRequest().body("Credenciais inválidas");
//        }
//    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        // Para JWT, logout não é necessário, mas retornamos OK
        return ResponseEntity.ok("Logout realizado");
    }

//    @PostMapping("/api/logout")
//    public ResponseEntity<String> logout() {
//        // Para JWT, logout não é necessário, mas retornamos OK
//        return ResponseEntity.ok("Logout realizado");
//    }
}