package com.condominio.services.impl;

import com.condominio.models.Multa;
import com.condominio.models.Morador;
import com.condominio.models.repository.MultaRepository;
import com.condominio.services.MoradorService;
import com.condominio.services.MultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class MultaServiceImpl implements MultaService {

    @Autowired
    private MultaRepository multaRepository;

    @Autowired
    private MoradorService moradorService;

    @Override
    @Transactional
    public Multa aplicarMulta(Multa multa, Long moradorId) {
        Morador morador = moradorService.buscarPorId(moradorId);
        multa.setMorador(morador);


        if (multa.getDataAplicacao() == null) {
            multa.setDataAplicacao(LocalDate.now());
        }

        multa.setPaga(false);

        return multaRepository.save(multa);
    }

    @Override
    public List<Multa> buscarPorMorador(Long moradorId) {
        return multaRepository.findByMoradorId(moradorId);
    }

    @Override
    public List<Multa> listarTodas() {
        return multaRepository.findAll();
    }

    @Override
    public Multa buscarPorId(Long id) {
        return multaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Multa não encontrada"));
    }

    @Override
    public Multa pagarMulta(Long id) {
        Multa multa = buscarPorId(id);
        multa.setPaga(true);
        multa.setDataPagamento(LocalDate.now());
        return multaRepository.save(multa);
    }
}