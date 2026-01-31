package com.condominio.services;

import com.condominio.dto.AvisoDTO;
import com.condominio.models.Aviso;
import java.util.List;

public interface AvisoService {
    Aviso cadastrar(AvisoDTO dto); // Recebe DTO

    List<Aviso> listarTodos();
    List<Aviso> listarAtivos();

    Aviso buscarPorId(Long id);
    void deletar(Long id);

    List<Aviso> buscarPorMorador(Long moradorId);
}