package com.condominio.services.impl;

import com.condominio.models.Pagamento;
import com.condominio.models.Morador;
import com.condominio.models.repository.PagamentoRepository;
import com.condominio.services.MoradorService;
import com.condominio.services.PagamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PagamentoServiceImpl implements PagamentoService {

    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Autowired
    private MoradorService moradorService;

    @Override
    public Pagamento criarCobranca(Pagamento pagamento, Long moradorId) {
        Morador morador = moradorService.buscarPorId(moradorId);
        pagamento.setMorador(morador);
        pagamento.setPago(false);


        return pagamentoRepository.save(pagamento);
    }

    @Override
    public List<Pagamento> listarPorMorador(Long moradorId) {
        Morador morador = moradorService.buscarPorId(moradorId);
        return pagamentoRepository.findByMorador(morador);
    }

    @Override
    public Pagamento buscarPorId(Long id) {
        return pagamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pagamento não encontrado"));
    }

    @Override
    public Pagamento registrarPagamento(Long id) {
        Pagamento pagamento = buscarPorId(id);
        pagamento.setPago(true);
        pagamento.setDataPagamento(LocalDate.now());
        return pagamentoRepository.save(pagamento);
    }
}