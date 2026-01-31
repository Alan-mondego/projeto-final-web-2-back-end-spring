package com.condominio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ApartamentoDTO(
        @NotBlank(message = "O número do apartamento é obrigatório")
        String numero,

        @NotNull(message = "O andar do apartamento é obrigatório")
        Integer andar,

        @NotBlank(message = "A letra do bloco é obrigatória")
        String blocoLetra
) {}