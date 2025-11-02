// src/main/java/com/ecoville/security/JwtUtil.java
package com.ecoville.security;

import com.ecoville.model.Usuario;
import com.ecoville.repository.UsuarioRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private final UsuarioRepository usuarioRepository;

    public JwtUtil(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    // CHAVE 100% SEGURA PARA HS512
    private SecretKey getSigningKey() {
        byte[] keyBytes = secret.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private String getPerfil(String username) {
        return usuarioRepository.findByNomeDeUsuario(username)
                .map(u -> u.getPerfil().name())
                .orElse("RESIDENCIAL");
    }

    public String generateToken(String username) {
        Usuario usuario = usuarioRepository.findByNomeDeUsuario(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        String perfil = usuario.getPerfil().name(); // RESIDENCIAL ou COLETOR

        return Jwts.builder()
                .setSubject(username)
                .claim("roles", List.of("ROLE_" + perfil))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey())
                .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    private Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}