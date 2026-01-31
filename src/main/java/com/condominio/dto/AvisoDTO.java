package com.condominio.dto;

public record AvisoDTO(
        String titulo,
        String descricao,
        Long moradorId
) {}