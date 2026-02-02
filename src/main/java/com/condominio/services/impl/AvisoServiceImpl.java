package com.condominio.services.impl;

import com.condominio.dto.AvisoDTO;
import com.condominio.infra.exception.RegraDeNegocioException;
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
        // Validação manual de ID removida conforme solicitado.
        // O foco aqui é apenas a criação do aviso e a regra da multa.

        Aviso aviso = new Aviso();
        aviso.setTitulo(dto.titulo());
        aviso.setDescricao(dto.descricao());
        aviso.setDataCriacao(LocalDate.now());
        aviso.setGerouMulta(false);

        // Busca o morador para vincular (Service do Morador já trata se não achar)
        Morador morador = moradorService.buscarPorId(dto.moradorId());
        aviso.setMorador(morador);

        Aviso salvo = avisoRepository.save(aviso);

        // --- Regra de Negócio: 3 Avisos geram Multa ---
        long qtdPendentes = avisoRepository.countByMoradorIdAndGerouMultaFalse(morador.getId());

        if (qtdPendentes >= 3) {
            System.out.println("Limite de 3 avisos atingido. Gerando multa automática...");

            // 1. Gera a Multa
            Multa multaAuto = new Multa();
            multaAuto.setMotivo("Multa Automática por acúmulo de 3 advertências.");
            multaAuto.setValor(new BigDecimal("150.00"));
            multaService.aplicarMulta(multaAuto, morador.getId());

            // 2. Marca os avisos antigos como "já geraram multa" para reiniciar contagem
            List<Aviso> avisosParaZerar = avisoRepository.findByMoradorIdAndGerouMultaFalse(morador.getId());
            for (Aviso a : avisosParaZerar) {
                a.setGerouMulta(true);
                avisoRepository.save(a);
            }
        }

        return salvo;
    }

    @Override
    public List<Aviso> listarAtivosDoMorador(Long moradorId) {
        return avisoRepository.findByMoradorIdAndLidoFalse(moradorId);
    }

    @Override
    public List<Aviso> listarHistoricoDoMorador(Long moradorId) {
        return avisoRepository.findByMoradorIdAndLidoTrue(moradorId);
    }

    @Override
    public void marcarComoLido(Long id) {
        Aviso aviso = avisoRepository.findById(id)
                .orElseThrow(() -> new RegraDeNegocioException(
                        "AVISO_NAO_ENCONTRADO",
                        "Aviso não encontrado com o ID: " + id,
                        "id"
                ));

        aviso.setLido(true);
        avisoRepository.save(aviso);
    }

    @Override
    public List<Aviso> listarTodos() {
        return avisoRepository.findAll();
    }

    @Override
    public List<Aviso> buscarPorMorador(Long moradorId) {
        moradorService.buscarPorId(moradorId);

        List<Aviso> pessoais = avisoRepository.findByMoradorId(moradorId);
        List<Aviso> gerais = avisoRepository.findByMoradorIsNull();

        List<Aviso> todos = new ArrayList<>();
        todos.addAll(pessoais);
        todos.addAll(gerais);
        return todos;
    }

    @Override
    public Aviso buscarPorId(Long id) {
        return avisoRepository.findById(id)
                .orElseThrow(() -> new RegraDeNegocioException(
                        "AVISO_NAO_ENCONTRADO",
                        "Aviso não encontrado.",
                        "id"
                ));
    }

    @Override
    public void deletar(Long id) {
        if (!avisoRepository.existsById(id)) {
            throw new RegraDeNegocioException(
                    "AVISO_NAO_ENCONTRADO",
                    "Não é possível deletar. Aviso não encontrado.",
                    "id"
            );
        }
        avisoRepository.deleteById(id);
    }
}