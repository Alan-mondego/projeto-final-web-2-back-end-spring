package com.condominio.dto;

import com.condominio.models.Morador;

import java.time.format.DateTimeFormatter;

public record MoradorResponseDTO(
        Long id,
        String nome,
        String email,
        String cpf,
        String telefone,
        String dataNascimento,
        String apartamento,
        String bloco
) {

    public MoradorResponseDTO(Morador morador) {
        this(
                morador.getId(),
                morador.getNome(),
                morador.getUsuario() != null
                        ? morador.getUsuario().getEmail()
                        : null,
                morador.getCpf(),
                morador.getTelefone(),

                morador.getDataNascimento() != null
                        ? morador.getDataNascimento()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                        : "Não informada",

                (morador.getApartamento() != null)
                        ? String.valueOf(morador.getApartamento().getNumero())
                        : "N/A",

                (morador.getApartamento() != null && morador.getApartamento().getBloco() != null)
                        ? morador.getApartamento().getBloco().getLetra()
                        : "N/A"
        );
    }
}
