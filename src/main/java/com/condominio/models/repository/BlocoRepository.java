package com.condominio.models.repository;

import com.condominio.models.Bloco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BlocoRepository extends JpaRepository<Bloco, Long> {
    Optional<Bloco> findByLetra(String letra);
}
