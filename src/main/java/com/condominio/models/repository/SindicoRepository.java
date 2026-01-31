package com.condominio.models.repository;

import com.condominio.models.Sindico;
import com.condominio.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SindicoRepository extends JpaRepository<Sindico, Long> {

    Optional<Sindico> findByUsuario(Usuario usuario);
}