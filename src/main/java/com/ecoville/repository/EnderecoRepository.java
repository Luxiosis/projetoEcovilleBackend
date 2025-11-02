// src/main/java/com/ecoville/repository/EnderecoRepository.java
package com.ecoville.repository;

import com.ecoville.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}