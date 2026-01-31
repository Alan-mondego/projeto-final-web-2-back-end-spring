package com.condominio.services;

import com.condominio.dto.AvisoDTO;
import com.condominio.models.Aviso;
import java.util.List;

public interface AvisoService {
    Aviso cadastrar(AvisoDTO dto);


    List<Aviso> listarAtivosDoMorador(Long moradorId);
    List<Aviso> listarHistoricoDoMorador(Long moradorId);
    void marcarComoLido(Long id);


    List<Aviso> listarTodos();
    List<Aviso> buscarPorMorador(Long moradorId); // Corrigido typo 'moradoId'
    Aviso buscarPorId(Long id);
    void deletar(Long id);
}