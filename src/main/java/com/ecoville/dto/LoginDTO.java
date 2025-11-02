// src/main/java/com/ecoville/dto/LoginDTO.java
package com.ecoville.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private String nomeDeUsuario;
    private String senha;

    public String getNomeDeUsuario() {
        return nomeDeUsuario;
    }

    public void setNomeDeUsuario(String nomeDeUsuario) {
        this.nomeDeUsuario = nomeDeUsuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}