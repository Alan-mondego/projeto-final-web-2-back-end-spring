package com.condominio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PagamentoDTO(
        BigDecimal valor,
        LocalDate dataVencimento,
        Long moradorId
) {}