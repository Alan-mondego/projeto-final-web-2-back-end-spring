package com.condominio.dto;

import java.time.LocalDate;

public record SindicoDTO(
        String nome,
        String cpf,
        String telefone,
        String email,
        String senha,
        LocalDate dataInicio,
        LocalDate dataFim
) {}