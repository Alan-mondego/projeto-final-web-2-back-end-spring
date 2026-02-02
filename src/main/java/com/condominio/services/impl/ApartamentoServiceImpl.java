package com.condominio.services.impl;

import com.condominio.infra.exception.RegraDeNegocioException; // Importante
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

    @Autowired private ApartamentoRepository apartamentoRepository;
    @Autowired private BlocoRepository blocoRepository;

    @Override
    @Transactional
    public Apartamento salvar(Apartamento apartamento) {

        if (apartamento.getNumero() == null || apartamento.getNumero().trim().isEmpty()) {
            throw new RegraDeNegocioException(
                    "CAMPO_OBRIGATORIO",
                    "Número do apartamento é obrigatório",
                    "numero"
            );
        }

        // 1. Validar se o Bloco existe (Erro 400)
        if (apartamento.getBloco() != null && apartamento.getBloco().getId() != null) {
            Bloco bloco = blocoRepository.findById(apartamento.getBloco().getId())
                    .orElseThrow(() -> new RegraDeNegocioException(
                            "BLOCO_NAO_ENCONTRADO",
                            "O bloco informado não existe no sistema.",
                            "bloco.id"
                    ));
            apartamento.setBloco(bloco);
        } else {
            throw new RegraDeNegocioException(
                    "CAMPO_OBRIGATORIO",
                    "É obrigatório informar o ID do Bloco.",
                    "bloco.id"
            );
        }

        // 2. Validar duplicidade (Numero + Bloco) (Erro 409 - CONFLICT)
        if (apartamentoRepository.existsByNumeroAndBloco(apartamento.getNumero(), apartamento.getBloco())) {
            throw new RegraDeNegocioException(
                    "APARTAMENTO_DUPLICADO",
                    "O Apartamento " + apartamento.getNumero() + " já existe no Bloco " + apartamento.getBloco().getLetra(),
                    "numero"
            );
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