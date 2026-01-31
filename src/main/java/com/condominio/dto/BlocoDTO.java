package com.condominio.dto;

import jakarta.validation.constraints.NotBlank;

public record BlocoDTO(
        @NotBlank(message = "A letra do bloco é obrigatória")
        String letra,
        @NotBlank(message = "A descrição do bloco é obrigatória")
        String descricao
) {}