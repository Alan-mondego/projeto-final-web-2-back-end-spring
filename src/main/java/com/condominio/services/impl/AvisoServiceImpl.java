package com.condominio.services.impl;

import com.condominio.dto.AvisoDTO;
import com.condominio.models.Aviso;
import com.condominio.models.Morador;
import com.condominio.models.Multa;
import com.condominio.models.repository.AvisoRepository;
import com.condominio.services.AvisoService;
import com.condominio.services.MoradorService;
import com.condominio.services.MultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AvisoServiceImpl implements AvisoService {

    @Autowired
    private AvisoRepository avisoRepository;

    @Autowired
    private MoradorService moradorService;

    @Autowired
    private MultaService multaService;

    @Override
    @Transactional
    public Aviso cadastrar(AvisoDTO dto) {
        Aviso aviso = new Aviso();
        aviso.setTitulo(dto.titulo());
        aviso.setDescricao(dto.descricao());
        aviso.setDataCriacao(LocalDate.now());

        if (dto.moradorId() != null) {
            Morador morador = moradorService.buscarPorId(dto.moradorId());
            aviso.setMorador(morador);

            Aviso salvo = avisoRepository.save(aviso);


            long qtdAvisos = avisoRepository.countByMoradorId(morador.getId());
            if (qtdAvisos > 0 && qtdAvisos % 3 == 0) {
                System.out.println("Gerando Multa Automática para: " + morador.getNome());
                Multa multaAuto = new Multa();
                multaAuto.setMotivo("Multa Automática por excesso de advertências (" + qtdAvisos + "ª ocorrência).");
                multaAuto.setValor(new BigDecimal("150.00"));
                multaService.aplicarMulta(multaAuto, morador.getId());
            }
            return salvo;
        }
        return avisoRepository.save(aviso);
    }

    @Override
    public List<Aviso> listarTodos() {
        return avisoRepository.findAll();
    }

    @Override
    public List<Aviso> listarAtivos() {

        return avisoRepository.findAll();
    }

    @Override
    public Aviso buscarPorId(Long id) {
        return avisoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aviso não encontrado"));
    }

    @Override
    public void deletar(Long id) {
        if (!avisoRepository.existsById(id)) {
            throw new RuntimeException("Aviso não encontrado para deletar");
        }
        avisoRepository.deleteById(id);
    }

    @Override
    public List<Aviso> buscarPorMorador(Long moradorId) {
        List<Aviso> pessoais = avisoRepository.findByMoradorId(moradorId);
        List<Aviso> gerais = avisoRepository.findByMoradorIsNull();

        List<Aviso> todos = new ArrayList<>();
        todos.addAll(pessoais);
        todos.addAll(gerais);
        return todos;
    }
}