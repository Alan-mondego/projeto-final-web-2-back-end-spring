package com.condominio.services.impl;

import com.condominio.infra.exception.RegraDeNegocioException;
import com.condominio.models.Morador;
import com.condominio.models.Multa;
import com.condominio.models.repository.MultaRepository;
import com.condominio.services.MoradorService;
import com.condominio.services.MultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

@Service
public class MultaServiceImpl implements MultaService {

    @Autowired
    private MultaRepository multaRepository;

    @Autowired
    private MoradorService moradorService;

    // --- MÉTODO ÚNICO DE APLICAR MULTA (O ANTIGO) ---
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
                .orElseThrow(() -> new RegraDeNegocioException(
                        "MULTA_NAO_ENCONTRADA",
                        "Multa não encontrada.",
                        "id"
                ));
    }

    // --- MÉTODO PAGAR MULTA (MANTIDO O ANTIGO) ---
    @Override
    public Multa pagarMulta(Long id) {
        Multa multa = buscarPorId(id);
        multa.setPaga(true);
        multa.setDataPagamento(LocalDate.now());
        return multaRepository.save(multa);
    }

    @Override
    public byte[] exportarRelatorioMultas() {
        List<Multa> multas = multaRepository.findAll();
        StringBuilder csv = new StringBuilder();

        csv.append("\uFEFF");
        csv.append("ID;Morador;Bloco/Apto;Motivo;Valor;Data Aplicacao;Status;Data Pagamento\n");

        for (Multa m : multas) {
            String status = (m.getDataPagamento() != null) ? "PAGO" : "PENDENTE";
            String dataPag = (m.getDataPagamento() != null) ? m.getDataPagamento().toString() : "-";
            String moradorNome = (m.getMorador() != null) ? m.getMorador().getNome() : "Sem Morador";

            String aptoInfo = "N/A";
            if (m.getMorador() != null && m.getMorador().getApartamento() != null) {
                aptoInfo = m.getMorador().getApartamento().getNumero();
            }

            csv.append(m.getId()).append(";")
                    .append(moradorNome).append(";")
                    .append(aptoInfo).append(";")
                    .append(m.getMotivo()).append(";")
                    .append(m.getValor()).append(";")
                    .append(m.getDataAplicacao()).append(";")
                    .append(status).append(";")
                    .append(dataPag).append("\n");
        }

        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }
}