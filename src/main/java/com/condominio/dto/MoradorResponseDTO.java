package com.condominio.dto;

import com.condominio.models.Morador;

public record MoradorResponseDTO(
        Long id,
        String nome,
        String email,
        String cpf,
        String telefone,
        String apartamento,
        String bloco
) {
    public MoradorResponseDTO(Morador morador) {
        this(
                morador.getId(),
                morador.getNome(),
                morador.getUsuario().getEmail(),
                morador.getCpf(),
                morador.getTelefone(),

                (morador.getApartamento() != null)
                        ? String.valueOf(morador.getApartamento().getNumero())
                        : "N/A",

                (morador.getApartamento() != null && morador.getApartamento().getBloco() != null)
                        ? morador.getApartamento().getBloco().getLetra()
                        : "N/A"
        );
    }
}