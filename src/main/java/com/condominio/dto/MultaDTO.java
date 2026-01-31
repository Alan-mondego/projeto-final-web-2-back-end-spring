package com.condominio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record MultaDTO(
        @NotBlank(message = "O motivo é obrigatório")
        String motivo,
        @NotNull(message = "O valor é obrigatório")
        BigDecimal valor,
        @NotNull(message = "O ID do morador é obrigatório")
        Long moradorId,
        @NotNull(message = "A data da infração é obrigatória")
        LocalDate dataInfracao,
        Boolean paga
) {}