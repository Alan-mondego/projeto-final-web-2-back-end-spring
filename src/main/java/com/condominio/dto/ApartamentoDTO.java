package com.condominio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ApartamentoDTO(
        @NotBlank
        String numero,

        @NotNull
        Integer andar,

        @NotBlank
        String blocoLetra
) {}