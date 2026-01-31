package com.condominio.services;

import com.condominio.models.Morador;
import java.util.List;

public interface MoradorService {
    Morador salvar(Morador morador);
    List<Morador> listarTodos();
    Morador buscarPorId(Long id);
    Morador atualizar(Long id, Morador moradorAtualizado);
    void deletar(Long id);
    Morador buscarPorCpf(String cpf);
}