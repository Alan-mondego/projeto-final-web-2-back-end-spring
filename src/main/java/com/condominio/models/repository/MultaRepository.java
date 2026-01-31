package com.condominio.models.repository;

import com.condominio.models.Multa;
import com.condominio.models.Morador; // Importante
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MultaRepository extends JpaRepository<Multa, Long> {

    List<Multa> findByMoradorId(Long moradorId);
}