package com.condominio.services.impl;

import com.condominio.models.Pagamento;
import com.condominio.models.repository.PagamentoRepository;
import com.condominio.services.RelatorioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RelatorioServiceImpl implements RelatorioService {

    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Override
    public List<Pagamento> listarInadimplentes() {
        LocalDate hoje = LocalDate.now();

        return pagamentoRepository.findAll().stream()
                .filter(p -> !p.getPago() && p.getDataVencimento().isBefore(hoje))
                .collect(Collectors.toList());
    }

    @Override
    public BigDecimal calcularReceitaTotal() {
        return pagamentoRepository.findAll().stream()
                .filter(Pagamento::getPago)
                .map(Pagamento::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal calcularTotalEmAtraso() {
        LocalDate hoje = LocalDate.now();
        return pagamentoRepository.findAll().stream()
                .filter(p -> !p.getPago() && p.getDataVencimento().isBefore(hoje))
                .map(Pagamento::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}