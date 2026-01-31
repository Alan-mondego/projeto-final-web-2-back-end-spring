package com.condominio.services;

import com.condominio.models.Pagamento;
import java.math.BigDecimal;
import java.util.List;

public interface RelatorioService {
    List<Pagamento> listarInadimplentes();
    BigDecimal calcularReceitaTotal();
    BigDecimal calcularTotalEmAtraso();
}