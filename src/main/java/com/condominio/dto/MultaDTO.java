package com.condominio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MultaDTO(
        String motivo,
        BigDecimal valor,
        Long moradorId,
        LocalDate dataInfracao,
        Boolean paga
) {}