package com.condominio.models.repository;

import com.condominio.models.Morador;
import com.condominio.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MoradorRepository extends JpaRepository<Morador, Long> {

    Optional<Morador> findByUsuario(Usuario usuario);
    Optional<Morador> findByCpf(String cpf);


    boolean existsByApartamentoId(Long apartamentoId);

    Optional<Morador> findByUsuarioId(Long usuarioId);
}