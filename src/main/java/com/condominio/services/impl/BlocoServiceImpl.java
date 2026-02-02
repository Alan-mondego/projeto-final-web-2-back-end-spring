package com.condominio.services.impl;

import com.condominio.infra.exception.RegraDeNegocioException; // Importante
import com.condominio.models.Bloco;
import com.condominio.models.repository.BlocoRepository;
import com.condominio.services.BlocoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlocoServiceImpl implements BlocoService {

    @Autowired
    private BlocoRepository blocoRepository;

    @Override
    public Bloco salvar(Bloco bloco) {

        if (blocoRepository.findByLetra(bloco.getLetra()).isPresent()) {
            throw new RegraDeNegocioException(
                    "BLOCO_DUPLICADO",
                    "Já existe um bloco cadastrado com a letra " + bloco.getLetra(),
                    "letra"
            );
        }

        return blocoRepository.save(bloco);
    }

    @Override
    public List<Bloco> listarTodos() {
        return blocoRepository.findAll();
    }

    @Override
    public Bloco buscarPorId(Long id) {
        return blocoRepository.findById(id)
                .orElseThrow(() -> new RegraDeNegocioException(
                        "BLOCO_NAO_ENCONTRADO",
                        "Bloco não encontrado com ID: " + id,
                        "id"
                ));
    }
}