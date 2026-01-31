package com.condominio.models.repository;

import com.condominio.models.Aviso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvisoRepository extends JpaRepository<Aviso, Long> {

    List<Aviso> findByMoradorIdAndLidoFalse(Long moradorId);

    List<Aviso> findByMoradorIdAndLidoTrue(Long moradorId);

    List<Aviso> findByMoradorId(Long moradorId);

    List<Aviso> findByMoradorIsNull();

    long countByMoradorId(Long moradorId);

    long countByMoradorIdAndGerouMultaFalse(Long moradorId);


    List<Aviso> findByMoradorIdAndGerouMultaFalse(Long moradorId);
}