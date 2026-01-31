package com.condominio.services;

import com.condominio.models.Pagamento;
import java.util.List;

public interface PagamentoService {
    Pagamento criarCobranca(Pagamento pagamento, Long moradorId);
    List<Pagamento> listarPorMorador(Long moradorId);
    Pagamento buscarPorId(Long id);
    Pagamento registrarPagamento(Long id);
}