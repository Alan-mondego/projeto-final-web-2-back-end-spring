package com.condominio.services.impl;

import com.condominio.models.Apartamento;
import com.condominio.models.Bloco;
import com.condominio.models.repository.ApartamentoRepository;
import com.condominio.models.repository.BlocoRepository;
import com.condominio.services.ApartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ApartamentoServiceImpl implements ApartamentoService {

    @Autowired
    private ApartamentoRepository apartamentoRepository;

    @Autowired
    private BlocoRepository blocoRepository;

    @Override
    @Transactional
    public Apartamento salvar(Apartamento apartamento) {

        if (apartamento.getNumero() == null || apartamento.getNumero().trim().isEmpty()) {
            throw new RuntimeException("Número do apartamento é obrigatório");
        }

        if (apartamento.getBloco() != null && apartamento.getBloco().getId() != null) {
            Bloco bloco = blocoRepository.findById(apartamento.getBloco().getId())
                    .orElseThrow(() -> new RuntimeException("Bloco informado não existe no sistema."));
            apartamento.setBloco(bloco);
        } else {
            throw new RuntimeException("É obrigatório informar o ID do Bloco.");
        }

        if (apartamentoRepository.existsByNumeroAndBloco(apartamento.getNumero(), apartamento.getBloco())) {
            throw new RuntimeException("Erro: O Apartamento " + apartamento.getNumero() +
                    " já existe no Bloco " + apartamento.getBloco().getLetra());
        }


        return apartamentoRepository.save(apartamento);
    }


    @Override
    public List<Apartamento> listarDisponiveis() {

        return apartamentoRepository.findByOcupadoFalse();
    }

    @Override
    public Apartamento buscarPorId(Long id) {
        return apartamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartamento não encontrado. ID: " + id));
    }

    @Override
    @Transactional
    public Apartamento atualizar(Long id, Apartamento apeAtualizado) {
        Apartamento apeExistente = buscarPorId(id);

        apeExistente.setNumero(apeAtualizado.getNumero());
        apeExistente.setAndar(apeAtualizado.getAndar());


        if (apeAtualizado.getBloco() != null && apeAtualizado.getBloco().getId() != null) {
            Bloco bloco = blocoRepository.findById(apeAtualizado.getBloco().getId())
                    .orElseThrow(() -> new RuntimeException("Novo Bloco informado não encontrado"));
            apeExistente.setBloco(bloco);
        }

        return apartamentoRepository.save(apeExistente);
    }

    @Override
    public List<Apartamento> buscarPorBloco(String letraBloco) {
        return apartamentoRepository.findByBlocoLetra(letraBloco);
    }
}