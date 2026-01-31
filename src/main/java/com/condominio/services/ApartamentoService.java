package com.condominio.services;

import com.condominio.models.Apartamento;
import java.util.List;

public interface ApartamentoService {
    Apartamento salvar(Apartamento apartamento);
    List<Apartamento> listarDisponiveis();
    Apartamento buscarPorId(Long id);
    Apartamento atualizar(Long id, Apartamento apartamento);
    List<Apartamento> buscarPorBloco(String letraBloco);
}