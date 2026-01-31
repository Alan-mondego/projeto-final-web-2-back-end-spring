package com.condominio.services;

import com.condominio.models.Bloco;
import java.util.List;

public interface BlocoService {
    Bloco salvar(Bloco bloco);
    List<Bloco> listarTodos();
    Bloco buscarPorId(Long id);
}