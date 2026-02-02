package com.condominio.dto;

public record ErrorResponseDTO(
        String code,
        String message,
        String field
) {}