// src/main/java/com/ecoville/config/DataInitializer.java
package com.ecoville.config;

import com.ecoville.model.Endereco;
import com.ecoville.model.Perfil;
import com.ecoville.model.Usuario;
import com.ecoville.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.findByPerfil(Perfil.COLETOR).isEmpty()) {
            createColetor("coletor1", "senha1", "-23.5505", "-46.6333");
            createColetor("coletor2", "senha2", "-23.5605", "-46.6433");
            createColetor("coletor3", "senha3", "-23.5705", "-46.6533");
        }
    }

    private void createColetor(String username, String password, String lat, String lon) {
        Usuario coletor = new Usuario();
        coletor.setNomeDeUsuario(username);
        coletor.setSenha(password);
        coletor.setPerfil(Perfil.COLETOR);

        Endereco endereco = new Endereco();
        endereco.setCep("00000000");
        endereco.setLogradouro("Rua Exemplo");
        endereco.setEstado("SP");
        endereco.setCidade("São Paulo");
        endereco.setBairro("Centro");
        endereco.setNumero("123");
        endereco.setLatitude(new BigDecimal(lat));
        endereco.setLongitude(new BigDecimal(lon));

        coletor.setEndereco(endereco);
        usuarioRepository.save(coletor);
    }
}