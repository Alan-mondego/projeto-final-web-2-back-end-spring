package com.condominio.services;

import com.condominio.models.Sindico;
import java.util.List;

public interface SindicoService {
    Sindico salvar(Sindico sindico);
    List<Sindico> listarTodos();
    Sindico buscarPorId(Long id);
    Sindico atualizar(Long id, Sindico sindico);
    void deletar(Long id);
    void aprovarCadastro(Long idUsuario);
}