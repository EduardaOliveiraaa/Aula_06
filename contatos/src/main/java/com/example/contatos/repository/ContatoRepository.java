package com.example.contatos.repository;

import com.example.contatos.entity.Contato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContatoRepository extends JpaRepository<Contato, Long> {

    // Query derivada 1: busca por nome ignorando maiúsculas/minúsculas (contém)
    List<Contato> findByNomeContainingIgnoreCase(String nome);

    // Query derivada 2: busca por email exato
    Optional<Contato> findByEmail(String email);
}
