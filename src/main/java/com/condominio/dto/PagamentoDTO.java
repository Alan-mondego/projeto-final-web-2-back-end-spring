package com.condominio.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PagamentoDTO(
        @NotNull(message = "O valor é obrigatório")
        BigDecimal valor,

        @NotNull(message = "A data de vencimento é obrigatória")
        LocalDate dataVencimento,

        @NotNull(message = "O ID do morador é obrigatório")
        Long moradorId
) {}
