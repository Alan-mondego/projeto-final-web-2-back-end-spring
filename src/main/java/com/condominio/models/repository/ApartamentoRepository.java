package com.condominio.models.repository;

import com.condominio.models.Apartamento;
import com.condominio.models.Bloco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApartamentoRepository extends JpaRepository<Apartamento, Long> {


    List<Apartamento> findByBlocoLetra(String letra);
    List<Apartamento> findByOcupadoFalse();
    boolean existsByNumeroAndBloco(String numero, Bloco bloco);
}