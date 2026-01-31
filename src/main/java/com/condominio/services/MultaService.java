package com.condominio.services;

import com.condominio.models.Multa;
import java.util.List;

public interface MultaService {
    Multa aplicarMulta(Multa multa, Long moradorId);
    Multa buscarPorId(Long id);
    Multa pagarMulta(Long id);
    List<Multa> buscarPorMorador(Long moradorId);
    List<Multa> listarTodas();
    byte[] exportarRelatorioMultas();
}