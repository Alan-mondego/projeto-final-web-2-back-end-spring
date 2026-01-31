package com.condominio.dto;

import java.time.LocalDate;


public record MoradorDTO(
        String nome,
        String cpf,
        String telefone,
        String email,
        LocalDate dataNascimento,
        Long apartamentoId
) {}