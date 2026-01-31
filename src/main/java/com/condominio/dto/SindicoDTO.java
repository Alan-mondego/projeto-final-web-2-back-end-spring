package com.condominio.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record SindicoDTO(
        @NotBlank
        String nome,
        @NotBlank
        @CPF(message = "Formato de CPF inválido")
        String cpf,
        @NotBlank
        String telefone,
        @NotBlank
        @Email(message = "Formato de e-mail inválido")
        String email,
        @NotBlank
        String senha,
        @NotNull
        LocalDate dataInicio,
        @NotNull
        LocalDate dataFim
) {}