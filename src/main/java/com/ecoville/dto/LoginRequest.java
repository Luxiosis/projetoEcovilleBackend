// src/main/java/com/ecoville/dto/LoginRequest.java
package com.ecoville.dto;

public record LoginRequest(
        String nomeDeUsuario,
        String senha
) {}