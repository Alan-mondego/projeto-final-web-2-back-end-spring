package com.condominio.dto;

import com.condominio.models.Role;

public record LoginResponseDTO(
        String token,
        Long id,
        String nome,
        Role role
) {
}